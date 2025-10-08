package op;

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
public class b implements TableBinding {

    /* renamed from: a */
    public static final Binding f321241a;

    /* renamed from: b */
    public static final b f321242b;

    /* renamed from: c */
    public static final Field f321243c;

    /* renamed from: d */
    public static final Field f321244d;

    /* renamed from: e */
    public static final Field f321245e;

    /* renamed from: f */
    public static final Field f321246f;

    /* renamed from: g */
    public static final Field f321247g;

    /* renamed from: h */
    public static final Field f321248h;

    /* renamed from: i */
    public static final Field f321249i;

    /* renamed from: j */
    public static final Field f321250j;

    /* renamed from: k */
    public static final Field f321251k;

    /* renamed from: l */
    public static final Field f321252l;

    /* renamed from: m */
    public static final Field f321253m;

    static {
        Binding binding = new Binding();
        f321241a = binding;
        b bVar = new b();
        f321242b = bVar;
        Field field = new Field(d4.COL_LOCALID, bVar, 1, true, true);
        f321243c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey().autoIncrement());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("shopAppId", bVar, 2, false, false);
        f321244d = field2;
        ColumnType columnType2 = ColumnType.Text;
        ColumnDef columnDef2 = new ColumnDef(field2, columnType2);
        columnDef2.constraint(new ColumnConstraint().unique());
        columnDef2.constraint(new ColumnConstraint().notNull());
        binding.addColumnDef(columnDef2);
        binding.addIndex("_shopAppId_index", false, new StatementCreateIndex().ifNotExist().indexedBy(field2));
        Field field3 = new Field("shopName", bVar, 3, false, false);
        f321245e = field3;
        ColumnDef columnDef3 = new ColumnDef(field3, columnType2);
        columnDef3.constraint(new ColumnConstraint().notNull());
        binding.addColumnDef(columnDef3);
        Field field4 = new Field("shopLogoUrl", bVar, 4, false, false);
        f321246f = field4;
        ColumnDef columnDef4 = new ColumnDef(field4, columnType2);
        columnDef4.constraint(new ColumnConstraint().notNull());
        binding.addColumnDef(columnDef4);
        Field field5 = new Field("shopRIconLightUrl", bVar, 5, false, false);
        f321247g = field5;
        ColumnDef columnDef5 = new ColumnDef(field5, columnType2);
        columnDef5.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef5);
        Field field6 = new Field("shopRIconDarkUrl", bVar, 6, false, false);
        f321248h = field6;
        ColumnDef columnDef6 = new ColumnDef(field6, columnType2);
        columnDef6.constraint(new ColumnConstraint().defaultTo(""));
        binding.addColumnDef(columnDef6);
        Field field7 = new Field("shopStatusValue", bVar, 7, false, false);
        f321249i = field7;
        ColumnDef columnDef7 = new ColumnDef(field7, columnType);
        columnDef7.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef7);
        Field field8 = new Field("shopTagTypeValue", bVar, 8, false, false);
        f321250j = field8;
        ColumnDef columnDef8 = new ColumnDef(field8, columnType);
        columnDef8.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef8);
        Field field9 = new Field("shopTagModifyTime", bVar, 9, false, false);
        f321251k = field9;
        ColumnDef columnDef9 = new ColumnDef(field9, columnType);
        columnDef9.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef9);
        Field field10 = new Field("jumpInfoData", bVar, 10, false, false);
        f321252l = field10;
        binding.addColumnDef(new ColumnDef(field10, ColumnType.BLOB));
        Field field11 = new Field("updateSeq", bVar, 11, false, false);
        f321253m = field11;
        ColumnDef columnDef10 = new ColumnDef(field11, columnType);
        columnDef10.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef10);
        binding.addIndex("_updateSeq_index", false, new StatementCreateIndex().ifNotExist().indexedBy(field11));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f321243c, f321244d, f321245e, f321246f, f321247g, f321248h, f321249i, f321250j, f321251k, f321252l, f321253m};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f321241a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        d dVar = (d) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(dVar.f321256a, i16);
                break;
            case 2:
                String str = dVar.f321257b;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 3:
                String str2 = dVar.f321258c;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 4:
                String str3 = dVar.f321259d;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 5:
                String str4 = dVar.f321260e;
                if (str4 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str4, i16);
                    break;
                }
            case 6:
                String str5 = dVar.f321261f;
                if (str5 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str5, i16);
                    break;
                }
            case 7:
                preparedStatement.bindInteger(dVar.f321262g, i16);
                break;
            case 8:
                preparedStatement.bindInteger(dVar.f321263h, i16);
                break;
            case 9:
                preparedStatement.bindInteger(dVar.f321264i, i16);
                break;
            case 10:
                byte[] bArr = dVar.f321265j;
                if (bArr == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBLOB(bArr, i16);
                    break;
                }
            case 11:
                preparedStatement.bindInteger(dVar.f321266k, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return d.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        d dVar = (d) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    dVar.f321256a = preparedStatement.getLong(i16);
                    break;
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321257b = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321258c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321259d = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321260e = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321261f = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    dVar.f321262g = preparedStatement.getInt(i16);
                    break;
                case 8:
                    dVar.f321263h = preparedStatement.getInt(i16);
                    break;
                case 9:
                    dVar.f321264i = preparedStatement.getLong(i16);
                    break;
                case 10:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        dVar.f321265j = preparedStatement.getBLOB(i16);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    dVar.f321266k = preparedStatement.getLong(i16);
                    break;
            }
            i16++;
        }
        return dVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(Object obj) {
        return ((d) obj).f321256a == 0;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(Object obj, long j16) {
        ((d) obj).f321256a = j16;
    }
}
