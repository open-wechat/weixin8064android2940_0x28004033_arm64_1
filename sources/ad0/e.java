package ad0;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import gl.d4;

/* loaded from: classes10.dex */
public class e implements TableBinding {

    /* renamed from: a */
    public static final Binding f2483a;

    /* renamed from: b */
    public static final e f2484b;

    /* renamed from: c */
    public static final Field f2485c;

    /* renamed from: d */
    public static final Field f2486d;

    /* renamed from: e */
    public static final Field f2487e;

    static {
        Binding binding = new Binding();
        f2483a = binding;
        e eVar = new e();
        f2484b = eVar;
        Field field = new Field(d4.COL_ID, eVar, 1, true, true);
        f2485c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey().autoIncrement());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("actionType", eVar, 2, false, false);
        f2486d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        Field field3 = new Field(AppMeasurement.Param.TIMESTAMP, eVar, 3, false, false);
        f2487e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        binding.addIndex("_actionType_timestamp_index", false, new StatementCreateIndex().ifNotExist().indexedBy(field2, field3));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f2485c, f2486d, f2487e};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f2483a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        j jVar = (j) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(jVar.f2506a, i16);
        } else if (fieldId == 2) {
            preparedStatement.bindInteger(jVar.f2507b, i16);
        } else {
            if (fieldId != 3) {
                return;
            }
            preparedStatement.bindInteger(jVar.f2508c, i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return j.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        j jVar = (j) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                jVar.f2506a = preparedStatement.getInt(i16);
            } else if (fieldId == 2) {
                jVar.f2507b = preparedStatement.getInt(i16);
            } else if (fieldId == 3) {
                jVar.f2508c = preparedStatement.getInt(i16);
            }
            i16++;
        }
        return jVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(Object obj) {
        return ((j) obj).f2506a == 0;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(Object obj, long j16) {
        ((j) obj).f2506a = (int) j16;
    }
}
