package da5;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;

/* loaded from: classes10.dex */
public class b implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209579a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f209580b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209581c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209582d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209583e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f209584f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f209585g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f209586h;

    /* renamed from: i, reason: collision with root package name */
    public static final Field f209587i;

    /* renamed from: j, reason: collision with root package name */
    public static final Field f209588j;

    /* renamed from: k, reason: collision with root package name */
    public static final Field f209589k;

    /* renamed from: l, reason: collision with root package name */
    public static final Field f209590l;

    /* renamed from: m, reason: collision with root package name */
    public static final Field f209591m;

    /* renamed from: n, reason: collision with root package name */
    public static final Field f209592n;

    /* renamed from: o, reason: collision with root package name */
    public static final Field f209593o;

    /* renamed from: p, reason: collision with root package name */
    public static final Field f209594p;

    static {
        Binding binding = new Binding();
        f209579a = binding;
        b bVar = new b();
        f209580b = bVar;
        Field field = new Field("dataId", bVar, 1, false, true);
        f209581c = field;
        ColumnType columnType = ColumnType.Text;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("favLocalId", bVar, 2, false, false);
        f209582d = field2;
        ColumnType columnType2 = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field2, columnType2));
        binding.addIndex("FavCdnTransferInfo_LocalId", true, new StatementCreateIndex().ifNotExist().indexedBy(field2));
        Field field3 = new Field("type", bVar, 3, false, false);
        f209583e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType2));
        Field field4 = new Field("cdnUrl", bVar, 4, false, false);
        f209584f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field("cdnKey", bVar, 5, false, false);
        f209585g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        Field field6 = new Field("totalLen", bVar, 6, false, false);
        f209586h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType2));
        Field field7 = new Field("offset", bVar, 7, false, false);
        f209587i = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType2));
        Field field8 = new Field("status", bVar, 8, false, false);
        f209588j = field8;
        binding.addColumnDef(new ColumnDef(field8, columnType2));
        Field field9 = new Field(ConstantsKinda.INTENT_LITEAPP_PATH, bVar, 9, false, false);
        f209589k = field9;
        binding.addColumnDef(new ColumnDef(field9, columnType));
        Field field10 = new Field("dataType", bVar, 10, false, false);
        f209590l = field10;
        binding.addColumnDef(new ColumnDef(field10, columnType2));
        Field field11 = new Field("modifyTime", bVar, 11, false, false);
        f209591m = field11;
        ColumnDef columnDef2 = new ColumnDef(field11, columnType2);
        columnDef2.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef2);
        binding.addIndex("FavCDNInfo_modifyTime_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field11));
        Field field12 = new Field("extFlag", bVar, 12, false, false);
        f209592n = field12;
        ColumnDef columnDef3 = new ColumnDef(field12, columnType2);
        columnDef3.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef3);
        Field field13 = new Field("attrFlag", bVar, 13, false, false);
        f209593o = field13;
        ColumnDef columnDef4 = new ColumnDef(field13, columnType2);
        columnDef4.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef4);
        Field field14 = new Field("retryTime", bVar, 14, false, false);
        f209594p = field14;
        ColumnDef columnDef5 = new ColumnDef(field14, columnType2);
        columnDef5.constraint(new ColumnConstraint().defaultTo(0));
        binding.addColumnDef(columnDef5);
    }

    public static Field[] a() {
        return new Field[]{f209581c, f209582d, f209583e, f209584f, f209585g, f209586h, f209587i, f209588j, f209589k, f209590l, f209591m, f209592n, f209593o, f209594p};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209581c, f209582d, f209583e, f209584f, f209585g, f209586h, f209587i, f209588j, f209589k, f209590l, f209591m, f209592n, f209593o, f209594p};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209579a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        m mVar = (m) obj;
        switch (field.getFieldId()) {
            case 1:
                String str = mVar.f209676a;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 2:
                preparedStatement.bindInteger(mVar.f209677b, i16);
                break;
            case 3:
                preparedStatement.bindInteger(mVar.f209678c, i16);
                break;
            case 4:
                String str2 = mVar.f209679d;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 5:
                String str3 = mVar.f209680e;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 6:
                preparedStatement.bindInteger(mVar.f209681f, i16);
                break;
            case 7:
                preparedStatement.bindInteger(mVar.f209682g, i16);
                break;
            case 8:
                preparedStatement.bindInteger(mVar.f209683h, i16);
                break;
            case 9:
                String str4 = mVar.f209684i;
                if (str4 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str4, i16);
                    break;
                }
            case 10:
                preparedStatement.bindInteger(mVar.f209685j, i16);
                break;
            case 11:
                preparedStatement.bindInteger(mVar.f209686k, i16);
                break;
            case 12:
                preparedStatement.bindInteger(mVar.f209687l, i16);
                break;
            case 13:
                preparedStatement.bindInteger(mVar.f209688m, i16);
                break;
            case 14:
                preparedStatement.bindInteger(mVar.f209689n, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return m.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        m mVar = (m) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        mVar.f209676a = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    mVar.f209677b = preparedStatement.getLong(i16);
                    break;
                case 3:
                    mVar.f209678c = preparedStatement.getInt(i16);
                    break;
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        mVar.f209679d = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        mVar.f209680e = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    mVar.f209681f = preparedStatement.getInt(i16);
                    break;
                case 7:
                    mVar.f209682g = preparedStatement.getInt(i16);
                    break;
                case 8:
                    mVar.f209683h = preparedStatement.getInt(i16);
                    break;
                case 9:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        mVar.f209684i = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    mVar.f209685j = preparedStatement.getInt(i16);
                    break;
                case 11:
                    mVar.f209686k = preparedStatement.getLong(i16);
                    break;
                case 12:
                    mVar.f209687l = preparedStatement.getInt(i16);
                    break;
                case 13:
                    mVar.f209688m = preparedStatement.getLong(i16);
                    break;
                case 14:
                    mVar.f209689n = preparedStatement.getInt(i16);
                    break;
            }
            i16++;
        }
        return mVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
