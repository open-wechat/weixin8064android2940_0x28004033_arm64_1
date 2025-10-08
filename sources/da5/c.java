package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;

/* loaded from: classes10.dex */
public class c implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209595a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f209596b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209597c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209598d;

    static {
        Binding binding = new Binding();
        f209595a = binding;
        c cVar = new c();
        f209596b = cVar;
        Field field = new Field("configId", cVar, 1, false, true);
        f209597c = field;
        ColumnDef columnDef = new ColumnDef(field, ColumnType.Integer);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("value", cVar, 2, false, false);
        f209598d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.Text));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209597c, f209598d};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209595a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        n nVar = (n) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(nVar.f209690a, i16);
            return;
        }
        if (fieldId != 2) {
            return;
        }
        String str = nVar.f209691b;
        if (str != null) {
            preparedStatement.bindText(str, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return n.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        n nVar = (n) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                nVar.f209690a = preparedStatement.getInt(i16);
            } else if (fieldId == 2 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                nVar.f209691b = preparedStatement.getText(i16);
            }
            i16++;
        }
        return nVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
