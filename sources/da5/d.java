package da5;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import gl.d4;

/* loaded from: classes10.dex */
public class d implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209599a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f209600b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209601c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209602d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209603e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f209604f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f209605g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f209606h;

    /* renamed from: i, reason: collision with root package name */
    public static final Field f209607i;

    /* renamed from: j, reason: collision with root package name */
    public static final Field f209608j;

    /* renamed from: k, reason: collision with root package name */
    public static final Field f209609k;

    static {
        Binding binding = new Binding();
        f209599a = binding;
        d dVar = new d();
        f209600b = dVar;
        Field field = new Field("favId", dVar, 1, false, true);
        f209601c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("delTime", dVar, 2, false, false);
        f209602d = field2;
        ColumnDef columnDef2 = new ColumnDef(field2, columnType);
        columnDef2.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef2);
        Field field3 = new Field("delSource", dVar, 3, false, false);
        f209603e = field3;
        ColumnType columnType2 = ColumnType.Text;
        ColumnDef columnDef3 = new ColumnDef(field3, columnType2);
        columnDef3.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef3);
        Field field4 = new Field("oriXml", dVar, 4, false, false);
        f209604f = field4;
        ColumnDef columnDef4 = new ColumnDef(field4, columnType2);
        columnDef4.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef4);
        Field field5 = new Field("clientVersion", dVar, 5, false, false);
        f209605g = field5;
        ColumnDef columnDef5 = new ColumnDef(field5, columnType2);
        columnDef5.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef5);
        Field field6 = new Field("delType", dVar, 6, false, false);
        f209606h = field6;
        ColumnDef columnDef6 = new ColumnDef(field6, columnType);
        columnDef6.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef6);
        Field field7 = new Field("itemType", dVar, 7, false, false);
        f209607i = field7;
        ColumnDef columnDef7 = new ColumnDef(field7, columnType);
        columnDef7.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef7);
        Field field8 = new Field(d4.COL_UPDATETIME, dVar, 8, false, false);
        f209608j = field8;
        ColumnDef columnDef8 = new ColumnDef(field8, columnType);
        columnDef8.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef8);
        Field field9 = new Field("delFlag", dVar, 9, false, false);
        f209609k = field9;
        ColumnDef columnDef9 = new ColumnDef(field9, columnType);
        columnDef9.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef9);
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209601c, f209602d, f209603e, f209604f, f209605g, f209606h, f209607i, f209608j, f209609k};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209599a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        o oVar = (o) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(oVar.f209692a, i16);
                break;
            case 2:
                preparedStatement.bindInteger(oVar.f209693b, i16);
                break;
            case 3:
                String str = oVar.f209694c;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 4:
                String str2 = oVar.f209695d;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 5:
                String str3 = oVar.f209696e;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 6:
                preparedStatement.bindInteger(oVar.f209697f, i16);
                break;
            case 7:
                preparedStatement.bindInteger(oVar.f209698g, i16);
                break;
            case 8:
                preparedStatement.bindInteger(oVar.f209699h, i16);
                break;
            case 9:
                preparedStatement.bindInteger(oVar.f209700i, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return o.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        o oVar = (o) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    oVar.f209692a = preparedStatement.getInt(i16);
                    break;
                case 2:
                    oVar.f209693b = preparedStatement.getLong(i16);
                    break;
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        oVar.f209694c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        oVar.f209695d = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        oVar.f209696e = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    oVar.f209697f = preparedStatement.getInt(i16);
                    break;
                case 7:
                    oVar.f209698g = preparedStatement.getInt(i16);
                    break;
                case 8:
                    oVar.f209699h = preparedStatement.getLong(i16);
                    break;
                case 9:
                    oVar.f209700i = preparedStatement.getInt(i16);
                    break;
            }
            i16++;
        }
        return oVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
