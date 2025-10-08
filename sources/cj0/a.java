package cj0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;

/* loaded from: classes10.dex */
public class a implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f23946a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f23947b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f23948c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f23949d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f23950e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f23951f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f23952g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f23953h;

    /* renamed from: i, reason: collision with root package name */
    public static final Field f23954i;

    /* renamed from: j, reason: collision with root package name */
    public static final Field f23955j;

    /* renamed from: k, reason: collision with root package name */
    public static final Field f23956k;

    /* renamed from: l, reason: collision with root package name */
    public static final Field f23957l;

    /* renamed from: m, reason: collision with root package name */
    public static final Field f23958m;

    static {
        Binding binding = new Binding();
        f23946a = binding;
        a aVar = new a();
        f23947b = aVar;
        Field field = new Field("msgId", aVar, 1, true, true);
        f23948c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey().autoIncrement());
        binding.addColumnDef(columnDef);
        Field field2 = new Field("sessionId", aVar, 2, false, false);
        f23949d = field2;
        ColumnType columnType2 = ColumnType.Text;
        binding.addColumnDef(new ColumnDef(field2, columnType2));
        Field field3 = new Field("toUserName", aVar, 3, false, false);
        f23950e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType2));
        binding.addIndex("FinderLiveShopMsg_toUserName_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field3));
        Field field4 = new Field("fromUserName", aVar, 4, false, false);
        f23951f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType2));
        binding.addIndex("FinderLiveShopMsg_fromUserName_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field4));
        Field field5 = new Field("liveId", aVar, 5, false, false);
        f23952g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        binding.addIndex("FinderLiveShopMsg_liveId_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field5));
        Field field6 = new Field("appMsg", aVar, 6, false, false);
        f23953h = field6;
        binding.addColumnDef(new ColumnDef(field6, ColumnType.BLOB));
        Field field7 = new Field("business_seq", aVar, 7, false, false);
        f23954i = field7;
        binding.addColumnDef(new ColumnDef(field7, columnType));
        Field field8 = new Field("read", aVar, 8, false, false);
        f23955j = field8;
        binding.addColumnDef(new ColumnDef(field8, columnType));
        Field field9 = new Field("insertTime", aVar, 9, false, false);
        f23956k = field9;
        binding.addColumnDef(new ColumnDef(field9, columnType));
        Field field10 = new Field("sendStatus", aVar, 10, false, false);
        f23957l = field10;
        binding.addColumnDef(new ColumnDef(field10, columnType));
        Field field11 = new Field("clientMsgId", aVar, 11, false, false);
        f23958m = field11;
        binding.addColumnDef(new ColumnDef(field11, columnType2));
        binding.addIndex("FinderLiveShopMsg_clientMsgId_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field11));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f23948c, f23949d, f23950e, f23951f, f23952g, f23953h, f23954i, f23955j, f23956k, f23957l, f23958m};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f23946a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        c cVar = (c) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(cVar.f23968a, i16);
                break;
            case 2:
                String str = cVar.f23969b;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 3:
                String str2 = cVar.f23970c;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 4:
                String str3 = cVar.f23971d;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 5:
                Long l16 = cVar.f23972e;
                if (l16 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindInteger(l16, i16);
                    break;
                }
            case 6:
                byte[] bArr = cVar.f23973f;
                if (bArr == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBLOB(bArr, i16);
                    break;
                }
            case 7:
                preparedStatement.bindInteger(cVar.f23974g, i16);
                break;
            case 8:
                Boolean bool = cVar.f23975h;
                if (bool == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBool(bool, i16);
                    break;
                }
            case 9:
                preparedStatement.bindInteger(cVar.f23976i, i16);
                break;
            case 10:
                preparedStatement.bindInteger(cVar.f23977j, i16);
                break;
            case 11:
                String str4 = cVar.f23978k;
                if (str4 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str4, i16);
                    break;
                }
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
            switch (field.getFieldId()) {
                case 1:
                    cVar.f23968a = preparedStatement.getInt(i16);
                    break;
                case 2:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23969b = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23970c = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23971d = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23972e = Long.valueOf(preparedStatement.getLong(i16));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23973f = preparedStatement.getBLOB(i16);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    cVar.f23974g = preparedStatement.getLong(i16);
                    break;
                case 8:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23975h = Boolean.valueOf(preparedStatement.getBool(i16));
                        break;
                    } else {
                        break;
                    }
                case 9:
                    cVar.f23976i = preparedStatement.getInt(i16);
                    break;
                case 10:
                    cVar.f23977j = preparedStatement.getInt(i16);
                    break;
                case 11:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        cVar.f23978k = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
            }
            i16++;
        }
        return cVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public boolean isAutoIncrement(Object obj) {
        return ((c) obj).f23968a == 0;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void setLastInsertRowId(Object obj, long j16) {
        ((c) obj).f23968a = (int) j16;
    }
}
