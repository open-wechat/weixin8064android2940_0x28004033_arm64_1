package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;

/* loaded from: classes10.dex */
public class j implements TableBinding {

    /* renamed from: a */
    public static final Binding f209660a;

    /* renamed from: b */
    public static final j f209661b;

    /* renamed from: c */
    public static final Field f209662c;

    /* renamed from: d */
    public static final Field f209663d;

    /* renamed from: e */
    public static final Field f209664e;

    static {
        Binding binding = new Binding();
        f209660a = binding;
        j jVar = new j();
        f209661b = jVar;
        Field field = new Field("payId", jVar, 1, false, true);
        f209662c = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("msgId", jVar, 2, false, false);
        f209663d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.Integer));
        Field field3 = new Field("talker", jVar, 3, false, false);
        f209664e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209662c, f209663d, f209664e};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209660a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        u uVar = (u) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            String str = uVar.f209741a;
            if (str != null) {
                preparedStatement.bindText(str, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId == 2) {
            Long l16 = uVar.f209742b;
            if (l16 != null) {
                preparedStatement.bindInteger(l16, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId != 3) {
            return;
        }
        String str2 = uVar.f209743c;
        if (str2 != null) {
            preparedStatement.bindText(str2, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return u.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        u uVar = (u) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId != 1) {
                if (fieldId != 2) {
                    if (fieldId == 3 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        uVar.f209743c = preparedStatement.getText(i16);
                    }
                } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                    uVar.f209742b = Long.valueOf(preparedStatement.getLong(i16));
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                uVar.f209741a = preparedStatement.getText(i16);
            }
            i16++;
        }
        return uVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
