package ad0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import com.tencent.wcdb.winq.TableConstraint;
import gl.d4;

/* loaded from: classes10.dex */
public class d implements TableBinding {

    /* renamed from: a */
    public static final Binding f2474a;

    /* renamed from: b */
    public static final d f2475b;

    /* renamed from: c */
    public static final Field f2476c;

    /* renamed from: d */
    public static final Field f2477d;

    /* renamed from: e */
    public static final Field f2478e;

    /* renamed from: f */
    public static final Field f2479f;

    /* renamed from: g */
    public static final Field f2480g;

    /* renamed from: h */
    public static final Field f2481h;

    /* renamed from: i */
    public static final Field f2482i;

    static {
        Binding binding = new Binding();
        f2474a = binding;
        d dVar = new d();
        f2475b = dVar;
        Field field = new Field(d4.COL_LOCALID, dVar, 1, false, false);
        f2476c = field;
        ColumnType columnType = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field, columnType));
        Field field2 = new Field("tid", dVar, 2, false, false);
        f2477d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.Text));
        Field field3 = new Field("commentScene", dVar, 3, false, false);
        f2478e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field field4 = new Field("fromType", dVar, 4, false, false);
        f2479f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field("expiredTime", dVar, 5, false, false);
        f2480g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field field6 = new Field("feedSource", dVar, 6, false, false);
        f2481h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType));
        Field field7 = new Field("funcFlag", dVar, 7, false, false);
        f2482i = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
        binding.addIndex("_localId_expiredTime_index", false, new StatementCreateIndex().ifNotExist().indexedBy(field, field5));
        binding.addTableConstraint(new TableConstraint().primaryKey().indexedBy(field2, field3));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f2476c, f2477d, f2478e, f2479f, f2480g, f2481h, f2482i};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f2474a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        i iVar = (i) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(iVar.f2499a, i16);
                break;
            case 2:
                String str = iVar.f2500b;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 3:
                preparedStatement.bindInteger(iVar.f2501c, i16);
                break;
            case 4:
                preparedStatement.bindInteger(iVar.f2502d, i16);
                break;
            case 5:
                preparedStatement.bindInteger(iVar.f2503e, i16);
                break;
            case 6:
                preparedStatement.bindInteger(iVar.f2504f, i16);
                break;
            case 7:
                preparedStatement.bindInteger(iVar.f2505g, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return i.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        i iVar = (i) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    iVar.f2499a = preparedStatement.getLong(i16);
                    break;
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        iVar.f2500b = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    iVar.f2501c = preparedStatement.getInt(i16);
                    break;
                case 4:
                    iVar.f2502d = preparedStatement.getInt(i16);
                    break;
                case 5:
                    iVar.f2503e = preparedStatement.getLong(i16);
                    break;
                case 6:
                    iVar.f2504f = preparedStatement.getInt(i16);
                    break;
                case 7:
                    iVar.f2505g = preparedStatement.getInt(i16);
                    break;
            }
            i16++;
        }
        return iVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
