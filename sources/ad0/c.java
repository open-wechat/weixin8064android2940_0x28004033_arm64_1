package ad0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;

/* loaded from: classes10.dex */
public class c implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f2469a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f2470b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f2471c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f2472d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f2473e;

    static {
        Binding binding = new Binding();
        f2469a = binding;
        c cVar = new c();
        f2470b = cVar;
        Field field = new Field("tid", cVar, 1, false, true);
        f2471c = field;
        ColumnDef columnDef = new ColumnDef(field, ColumnType.Text);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("finderObj", cVar, 2, false, false);
        f2472d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.BLOB));
        Field field3 = new Field("cacheTime", cVar, 3, false, false);
        f2473e = field3;
        binding.addColumnDef(new ColumnDef(field3, ColumnType.Integer));
        binding.addIndex("_cacheTime_index", false, new StatementCreateIndex().ifNotExist().indexedBy(field3));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f2471c, f2472d, f2473e};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f2469a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        h hVar = (h) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            String str = hVar.f2496a;
            if (str != null) {
                preparedStatement.bindText(str, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId != 2) {
            if (fieldId != 3) {
                return;
            }
            preparedStatement.bindInteger(hVar.f2498c, i16);
        } else {
            byte[] bArr = hVar.f2497b;
            if (bArr != null) {
                preparedStatement.bindBLOB(bArr, i16);
            } else {
                preparedStatement.bindNull(i16);
            }
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return h.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        h hVar = (h) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId != 1) {
                if (fieldId != 2) {
                    if (fieldId == 3) {
                        hVar.f2498c = preparedStatement.getInt(i16);
                    }
                } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                    hVar.f2497b = preparedStatement.getBLOB(i16);
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                hVar.f2496a = preparedStatement.getText(i16);
            }
            i16++;
        }
        return hVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
