package da5;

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
public class f implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209617a;

    /* renamed from: b, reason: collision with root package name */
    public static final f f209618b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209619c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209620d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209621e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f209622f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f209623g;

    /* renamed from: h, reason: collision with root package name */
    public static final Field f209624h;

    /* renamed from: i, reason: collision with root package name */
    public static final Field f209625i;

    /* renamed from: j, reason: collision with root package name */
    public static final Field f209626j;

    /* renamed from: k, reason: collision with root package name */
    public static final Field f209627k;

    /* renamed from: l, reason: collision with root package name */
    public static final Field f209628l;

    /* renamed from: m, reason: collision with root package name */
    public static final Field f209629m;

    /* renamed from: n, reason: collision with root package name */
    public static final Field f209630n;

    /* renamed from: o, reason: collision with root package name */
    public static final Field f209631o;

    /* renamed from: p, reason: collision with root package name */
    public static final Field f209632p;

    /* renamed from: q, reason: collision with root package name */
    public static final Field f209633q;

    /* renamed from: r, reason: collision with root package name */
    public static final Field f209634r;

    /* renamed from: s, reason: collision with root package name */
    public static final Field f209635s;

    /* renamed from: t, reason: collision with root package name */
    public static final Field f209636t;

    /* renamed from: u, reason: collision with root package name */
    public static final Field f209637u;

    /* renamed from: v, reason: collision with root package name */
    public static final Field f209638v;

    /* renamed from: w, reason: collision with root package name */
    public static final Field f209639w;

    /* renamed from: x, reason: collision with root package name */
    public static final Field f209640x;

    /* renamed from: y, reason: collision with root package name */
    public static final Field f209641y;

    /* renamed from: z, reason: collision with root package name */
    public static final Field f209642z;

    static {
        Binding binding = new Binding();
        f209617a = binding;
        f fVar = new f();
        f209618b = fVar;
        Field field = new Field(d4.COL_LOCALID, fVar, 1, false, true);
        f209619c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field(d4.COL_ID, fVar, 2, false, false);
        f209620d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        binding.addIndex("FavItemInfo_id_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field2));
        Field field3 = new Field("type", fVar, 3, false, false);
        f209621e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        binding.addIndex("FavItemInfo_type_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field3));
        Field field4 = new Field("localSeq", fVar, 4, false, false);
        f209622f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field("updateSeq", fVar, 5, false, false);
        f209623g = field5;
        binding.addColumnDef(new ColumnDef(field5, columnType));
        binding.addIndex("FavItemInfo_updateSeq_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field5));
        Field field6 = new Field("flag", fVar, 6, false, false);
        f209624h = field6;
        binding.addColumnDef(new ColumnDef(field6, columnType));
        binding.addIndex("FavItemInfo_flag_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field6));
        Field field7 = new Field("sourceId", fVar, 7, false, false);
        f209625i = field7;
        ColumnType columnType2 = ColumnType.Text;
        binding.addColumnDef(new ColumnDef(field7, columnType2));
        binding.addIndex("FavItemInfo_sourceId_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field7));
        Field field8 = new Field("itemStatus", fVar, 8, false, false);
        f209626j = field8;
        binding.addColumnDef(new ColumnDef(field8, columnType));
        Field field9 = new Field("sourceType", fVar, 9, false, false);
        f209627k = field9;
        binding.addColumnDef(new ColumnDef(field9, columnType));
        Field field10 = new Field("sourceCreateTime", fVar, 10, false, false);
        f209628l = field10;
        binding.addColumnDef(new ColumnDef(field10, columnType));
        Field field11 = new Field(d4.COL_UPDATETIME, fVar, 11, false, false);
        f209629m = field11;
        binding.addColumnDef(new ColumnDef(field11, columnType));
        Field field12 = new Field("fromUser", fVar, 12, false, false);
        f209630n = field12;
        binding.addColumnDef(new ColumnDef(field12, columnType2));
        Field field13 = new Field("toUser", fVar, 13, false, false);
        f209631o = field13;
        binding.addColumnDef(new ColumnDef(field13, columnType2));
        Field field14 = new Field("realChatName", fVar, 14, false, false);
        f209632p = field14;
        binding.addColumnDef(new ColumnDef(field14, columnType2));
        Field field15 = new Field("favProto", fVar, 15, false, false);
        f209633q = field15;
        ColumnType columnType3 = ColumnType.BLOB;
        binding.addColumnDef(new ColumnDef(field15, columnType3));
        Field field16 = new Field("xml", fVar, 16, false, false);
        f209634r = field16;
        binding.addColumnDef(new ColumnDef(field16, columnType2));
        Field field17 = new Field("ext", fVar, 17, false, false);
        f209635s = field17;
        binding.addColumnDef(new ColumnDef(field17, columnType2));
        Field field18 = new Field("edittime", fVar, 18, false, false);
        f209636t = field18;
        binding.addColumnDef(new ColumnDef(field18, columnType));
        Field field19 = new Field("tagProto", fVar, 19, false, false);
        f209637u = field19;
        binding.addColumnDef(new ColumnDef(field19, columnType3));
        Field field20 = new Field("sessionId", fVar, 20, false, false);
        f209638v = field20;
        binding.addColumnDef(new ColumnDef(field20, columnType2));
        Field field21 = new Field("datatotalsize", fVar, 21, false, false);
        f209639w = field21;
        binding.addColumnDef(new ColumnDef(field21, columnType));
        binding.addIndex("FavItemInfo_datatotalsize_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field21));
        Field field22 = new Field("transferCtx", fVar, 22, false, false);
        f209640x = field22;
        binding.addColumnDef(new ColumnDef(field22, columnType2));
        Field field23 = new Field("targetID", fVar, 23, false, false);
        f209641y = field23;
        binding.addColumnDef(new ColumnDef(field23, columnType));
        Field field24 = new Field("subType", fVar, 24, false, false);
        f209642z = field24;
        binding.addColumnDef(new ColumnDef(field24, columnType));
    }

    public static Field[] a() {
        return new Field[]{f209619c, f209620d, f209621e, f209622f, f209623g, f209624h, f209625i, f209626j, f209627k, f209628l, f209629m, f209630n, f209631o, f209632p, f209633q, f209634r, f209635s, f209636t, f209637u, f209638v, f209639w, f209640x, f209641y, f209642z};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209619c, f209620d, f209621e, f209622f, f209623g, f209624h, f209625i, f209626j, f209627k, f209628l, f209629m, f209630n, f209631o, f209632p, f209633q, f209634r, f209635s, f209636t, f209637u, f209638v, f209639w, f209640x, f209641y, f209642z};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        q qVar = (q) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            switch (field.getFieldId()) {
                case 1:
                    qVar.f209706a = preparedStatement.getLong(i16);
                    break;
                case 2:
                    qVar.f209707b = preparedStatement.getInt(i16);
                    break;
                case 3:
                    qVar.f209708c = preparedStatement.getInt(i16);
                    break;
                case 4:
                    qVar.f209709d = preparedStatement.getInt(i16);
                    break;
                case 5:
                    qVar.f209710e = preparedStatement.getInt(i16);
                    break;
                case 6:
                    qVar.f209711f = preparedStatement.getInt(i16);
                    break;
                case 7:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209712g = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    qVar.f209713h = preparedStatement.getInt(i16);
                    break;
                case 9:
                    qVar.f209714i = preparedStatement.getInt(i16);
                    break;
                case 10:
                    qVar.f209715j = preparedStatement.getLong(i16);
                    break;
                case 11:
                    qVar.f209716k = preparedStatement.getLong(i16);
                    break;
                case 12:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209717l = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209718m = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209719n = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209720o = preparedStatement.getBLOB(i16);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209721p = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209722q = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    qVar.f209723r = preparedStatement.getLong(i16);
                    break;
                case 19:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209724s = preparedStatement.getBLOB(i16);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209725t = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    qVar.f209726u = preparedStatement.getLong(i16);
                    break;
                case 22:
                    if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                        qVar.f209727v = preparedStatement.getText(i16);
                        break;
                    } else {
                        break;
                    }
                case 23:
                    qVar.f209728w = preparedStatement.getInt(i16);
                    break;
                case 24:
                    qVar.f209729x = preparedStatement.getInt(i16);
                    break;
            }
            i16++;
        }
        return qVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209617a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        q qVar = (q) obj;
        switch (field.getFieldId()) {
            case 1:
                preparedStatement.bindInteger(qVar.f209706a, i16);
                break;
            case 2:
                preparedStatement.bindInteger(qVar.f209707b, i16);
                break;
            case 3:
                preparedStatement.bindInteger(qVar.f209708c, i16);
                break;
            case 4:
                preparedStatement.bindInteger(qVar.f209709d, i16);
                break;
            case 5:
                preparedStatement.bindInteger(qVar.f209710e, i16);
                break;
            case 6:
                preparedStatement.bindInteger(qVar.f209711f, i16);
                break;
            case 7:
                String str = qVar.f209712g;
                if (str == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str, i16);
                    break;
                }
            case 8:
                preparedStatement.bindInteger(qVar.f209713h, i16);
                break;
            case 9:
                preparedStatement.bindInteger(qVar.f209714i, i16);
                break;
            case 10:
                preparedStatement.bindInteger(qVar.f209715j, i16);
                break;
            case 11:
                preparedStatement.bindInteger(qVar.f209716k, i16);
                break;
            case 12:
                String str2 = qVar.f209717l;
                if (str2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str2, i16);
                    break;
                }
            case 13:
                String str3 = qVar.f209718m;
                if (str3 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str3, i16);
                    break;
                }
            case 14:
                String str4 = qVar.f209719n;
                if (str4 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str4, i16);
                    break;
                }
            case 15:
                byte[] bArr = qVar.f209720o;
                if (bArr == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBLOB(bArr, i16);
                    break;
                }
            case 16:
                String str5 = qVar.f209721p;
                if (str5 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str5, i16);
                    break;
                }
            case 17:
                String str6 = qVar.f209722q;
                if (str6 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str6, i16);
                    break;
                }
            case 18:
                preparedStatement.bindInteger(qVar.f209723r, i16);
                break;
            case 19:
                byte[] bArr2 = qVar.f209724s;
                if (bArr2 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindBLOB(bArr2, i16);
                    break;
                }
            case 20:
                String str7 = qVar.f209725t;
                if (str7 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str7, i16);
                    break;
                }
            case 21:
                preparedStatement.bindInteger(qVar.f209726u, i16);
                break;
            case 22:
                String str8 = qVar.f209727v;
                if (str8 == null) {
                    preparedStatement.bindNull(i16);
                    break;
                } else {
                    preparedStatement.bindText(str8, i16);
                    break;
                }
            case 23:
                preparedStatement.bindInteger(qVar.f209728w, i16);
                break;
            case 24:
                preparedStatement.bindInteger(qVar.f209729x, i16);
                break;
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return q.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
