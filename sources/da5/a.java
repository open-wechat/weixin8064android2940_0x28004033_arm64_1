package da5;

import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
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
    public static final Binding f209570a;

    /* renamed from: b */
    public static final a f209571b;

    /* renamed from: c */
    public static final Field f209572c;

    /* renamed from: d */
    public static final Field f209573d;

    /* renamed from: e */
    public static final Field f209574e;

    /* renamed from: f */
    public static final Field f209575f;

    /* renamed from: g */
    public static final Field f209576g;

    /* renamed from: h */
    public static final Field f209577h;

    /* renamed from: i */
    public static final Field f209578i;

    static {
        Binding binding = new Binding();
        f209570a = binding;
        a aVar = new a();
        f209571b = aVar;
        Field field = new Field("fileId", aVar, 1, false, true);
        f209572c = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("fileType", aVar, 2, false, false);
        f209573d = field2;
        ColumnType columnType2 = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field2, columnType2));
        Field field3 = new Field(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, aVar, 3, false, false);
        f209574e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field field4 = new Field("deleted", aVar, 4, false, false);
        f209575f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType2));
        Field field5 = new Field("sha1", aVar, 5, false, false);
        f209576g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field field6 = new Field("saved", aVar, 6, false, false);
        f209577h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType2));
        Field field7 = new Field("uriId", aVar, 7, false, false);
        f209578i = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType2));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209572c, f209573d, f209574e, f209575f, f209576g, f209577h, f209578i};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209570a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        l lVar = (l) obj;
        switch (field.getFieldId()) {
            case 1:
                String str = lVar.f209669a;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 2:
                preparedStatement.bindInteger(lVar.f209670b, i16);
                break;
            case 3:
                String str2 = lVar.f209671c;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 4:
                Boolean bool = lVar.f209672d;
                if (bool == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBool(bool, i16);
                    break;
                }
            case 5:
                String str3 = lVar.f209673e;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 6:
                Boolean bool2 = lVar.f209674f;
                if (bool2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBool(bool2, i16);
                    break;
                }
            case 7:
                Long l16 = lVar.f209675g;
                if (l16 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindInteger(l16, i16);
                    break;
                }
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return l.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        l lVar = (l) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209669a = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    lVar.f209670b = preparedStatement.getInt(i16);
                    break;
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209671c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209672d = Boolean.valueOf(preparedStatement.getBool(i16));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209673e = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209674f = Boolean.valueOf(preparedStatement.getBool(i16));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        lVar.f209675g = Long.valueOf(preparedStatement.getLong(i16));
                        break;
                    } else {
                        break;
                    }
            }
            i16++;
        }
        return lVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
