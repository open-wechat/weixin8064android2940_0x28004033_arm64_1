package ad0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.TableConstraint;

/* loaded from: classes10.dex */
public class a implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f2457a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f2458b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f2459c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f2460d;

    static {
        Binding binding = new Binding();
        f2457a = binding;
        a aVar = new a();
        f2458b = aVar;
        Field field = new Field("authorUserName", aVar, 1, false, false);
        f2459c = field;
        binding.addColumnDef(new ColumnDef(field, ColumnType.Text));
        Field field2 = new Field("updateTimeMs", aVar, 2, false, false);
        f2460d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.Integer));
        binding.addTableConstraint(new TableConstraint().primaryKey().indexedBy(field, field2));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f2459c, f2460d};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f2457a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        f fVar = (f) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            String str = fVar.f2488a;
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
        Long l16 = fVar.f2489b;
        if (l16 != null) {
            preparedStatement.bindInteger(l16, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return f.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        f fVar = (f) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId != 1) {
                if (fieldId == 2 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                    fVar.f2489b = Long.valueOf(preparedStatement.getLong(i16));
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                fVar.f2488a = preparedStatement.getText(i16);
            }
            i16++;
        }
        return fVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
