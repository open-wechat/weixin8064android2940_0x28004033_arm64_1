package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;

/* loaded from: classes10.dex */
public class k implements TableBinding {

    /* renamed from: a */
    public static final Binding f209665a;

    /* renamed from: b */
    public static final k f209666b;

    /* renamed from: c */
    public static final Field f209667c;

    /* renamed from: d */
    public static final Field f209668d;

    static {
        Binding binding = new Binding();
        f209665a = binding;
        k kVar = new k();
        f209666b = kVar;
        Field field = new Field("payMsgId", kVar, 1, false, true);
        f209667c = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("newCoverInfoDetail", kVar, 2, false, false);
        f209668d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209667c, f209668d};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209665a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        v vVar = (v) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            String str = vVar.f209744a;
            if (str != null) {
                preparedStatement.bindText(str, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId != 2) {
            return;
        }
        String str2 = vVar.f209745b;
        if (str2 != null) {
            preparedStatement.bindText(str2, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return v.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        v vVar = (v) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId != 1) {
                if (fieldId == 2 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                    vVar.f209745b = preparedStatement.getText(i16);
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                vVar.f209744a = preparedStatement.getText(i16);
            }
            i16++;
        }
        return vVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
