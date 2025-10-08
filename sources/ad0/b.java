package ad0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.TableConstraint;

/* loaded from: classes10.dex */
public class b implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f2461a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f2462b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f2463c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f2464d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f2465e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f2466f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f2467g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f2468h;

    static {
        Binding binding = new Binding();
        f2461a = binding;
        b bVar = new b();
        f2462b = bVar;
        Field field = new Field("taskId", bVar, 1, false, false);
        f2463c = field;
        ColumnType columnType = ColumnType.Text;
        binding.addColumnDef(new ColumnDef(field, columnType));
        Field field2 = new Field("createTimeMs", bVar, 2, false, false);
        f2464d = field2;
        ColumnType columnType2 = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field2, columnType2));
        Field field3 = new Field("draftTitle", bVar, 3, false, false);
        f2465e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field field4 = new Field("coverPath", bVar, 4, false, false);
        f2466f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field("videoTemplateInfo", bVar, 5, false, false);
        f2467g = field5;
        binding.addColumnDef(new ColumnDef(field5, ColumnType.BLOB));
        Field field6 = new Field("hasPost", bVar, 6, false, false);
        f2468h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType2));
        binding.addTableConstraint(new TableConstraint().primaryKey().indexedBy(field));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f2463c, f2464d, f2465e, f2466f, f2467g, f2468h};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f2461a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        g gVar = (g) obj;
        switch (field.getFieldId()) {
            case 1:
                String str = gVar.f2490a;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 2:
                Long l16 = gVar.f2491b;
                if (l16 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindInteger(l16, i16);
                    break;
                }
            case 3:
                String str2 = gVar.f2492c;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 4:
                String str3 = gVar.f2493d;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 5:
                byte[] bArr = gVar.f2494e;
                if (bArr == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBLOB(bArr, i16);
                    break;
                }
            case 6:
                Boolean bool = gVar.f2495f;
                if (bool == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBool(bool, i16);
                    break;
                }
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return g.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        g gVar = (g) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2490a = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2491b = Long.valueOf(preparedStatement.getLong(i16));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2492c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2493d = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2494e = preparedStatement.getBLOB(i16);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        gVar.f2495f = Boolean.valueOf(preparedStatement.getBool(i16));
                        break;
                    } else {
                        break;
                    }
            }
            i16++;
        }
        return gVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
