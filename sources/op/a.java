package op;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;

/* loaded from: classes10.dex */
public class a implements TableBinding {

    /* renamed from: a */
    public static final Binding f321237a;

    /* renamed from: b */
    public static final a f321238b;

    /* renamed from: c */
    public static final Field f321239c;

    /* renamed from: d */
    public static final Field f321240d;

    static {
        Binding binding = new Binding();
        f321237a = binding;
        a aVar = new a();
        f321238b = aVar;
        Field field = new Field("bizId", aVar, 1, false, true);
        f321239c = field;
        ColumnDef columnDef = new ColumnDef(field, ColumnType.Integer);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("shopHistoryNextKey", aVar, 2, false, false);
        f321240d = field2;
        ColumnDef columnDef2 = new ColumnDef(field2, ColumnType.Text);
        columnDef2.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef2);
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f321239c, f321240d};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f321237a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        c cVar = (c) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(cVar.f321254a, i16);
            return;
        }
        if (fieldId != 2) {
            return;
        }
        String str = cVar.f321255b;
        if (str != null) {
            preparedStatement.bindText(str, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return c.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        c cVar = (c) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                cVar.f321254a = preparedStatement.getInt(i16);
            } else if (fieldId == 2 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                cVar.f321255b = preparedStatement.getText(i16);
            }
            i16++;
        }
        return cVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
