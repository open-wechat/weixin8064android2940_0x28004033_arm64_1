package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.jm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class j3 extends ht4.f0 {
    public static final lt4.i0 E;
    public static final lt4.a F;
    public static final String[] G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f250279J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f250280l1;

    /* renamed from: p0 */
    public static final int f250281p0;

    /* renamed from: p1 */
    public static final int f250282p1;

    /* renamed from: q1 */
    public static final int f250283q1;

    /* renamed from: r1 */
    public static final int f250284r1;

    /* renamed from: s1 */
    public static final ht4.e0 f250285s1;

    /* renamed from: t1 */
    public static final kt4.e f250286t1;

    /* renamed from: x0 */
    public static final int f250287x0;

    /* renamed from: y0 */
    public static final int f250288y0;
    public long field_datatotalsize;
    public long field_edittime;
    public String field_ext;
    public tl0 field_favProto;
    public int field_flag;
    public String field_fromUser;
    public int field_id;
    public int field_itemStatus;
    public long field_localId;
    public int field_localSeq;
    public String field_realChatName;
    public String field_sessionId;
    public long field_sourceCreateTime;
    public String field_sourceId;
    public int field_sourceType;
    public int field_subType;
    public jm0 field_tagProto;
    public int field_targetID;
    public String field_toUser;
    public String field_transferCtx;
    public int field_type;
    public int field_updateSeq;
    public long field_updateTime;
    public String field_xml;

    /* renamed from: d */
    public boolean f250289d = true;

    /* renamed from: e */
    public boolean f250290e = true;

    /* renamed from: f */
    public boolean f250291f = true;

    /* renamed from: g */
    public boolean f250292g = true;

    /* renamed from: h */
    public boolean f250293h = true;

    /* renamed from: i */
    public boolean f250294i = true;

    /* renamed from: m */
    public boolean f250295m = true;

    /* renamed from: n */
    public boolean f250296n = true;

    /* renamed from: o */
    public boolean f250297o = true;

    /* renamed from: p */
    public boolean f250298p = true;

    /* renamed from: q */
    public boolean f250299q = true;

    /* renamed from: r */
    public boolean f250300r = true;

    /* renamed from: s */
    public boolean f250301s = true;

    /* renamed from: t */
    public boolean f250302t = true;

    /* renamed from: u */
    public boolean f250303u = true;

    /* renamed from: v */
    public boolean f250304v = true;

    /* renamed from: w */
    public boolean f250305w = true;

    /* renamed from: x */
    public boolean f250306x = true;

    /* renamed from: y */
    public boolean f250307y = true;

    /* renamed from: z */
    public boolean f250308z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FavItemInfo");
        E = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        F = new lt4.a("itemStatus", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        G = new String[]{"CREATE INDEX IF NOT EXISTS FavItemInfo_id_Index ON FavItemInfo(id)", "CREATE INDEX IF NOT EXISTS FavItemInfo_type_Index ON FavItemInfo(type)", "CREATE INDEX IF NOT EXISTS FavItemInfo_updateSeq_Index ON FavItemInfo(updateSeq)", "CREATE INDEX IF NOT EXISTS FavItemInfo_flag_Index ON FavItemInfo(flag)", "CREATE INDEX IF NOT EXISTS FavItemInfo_sourceId_Index ON FavItemInfo(sourceId)", "CREATE INDEX IF NOT EXISTS FavItemInfo_datatotalsize_Index ON FavItemInfo(datatotalsize)"};
        H = 338409958;
        I = 3355;
        f250279J = 3575610;
        K = 1900783860;
        L = -1949209898;
        M = 3145580;
        N = 1746327190;
        P = 1999789285;
        Q = -1111431691;
        R = 1002154084;
        S = -295931082;
        T = -1244622187;
        U = -868828954;
        V = -1584572991;
        W = 1022166925;
        X = 118807;
        Y = 100897;
        Z = 1602989015;
        f250281p0 = -777729426;
        f250287x0 = 607796817;
        f250288y0 = -90666789;
        f250280l1 = -2008824260;
        f250282p1 = -441951636;
        f250283q1 = -1868521062;
        f250284r1 = 108705909;
        f250285s1 = initAutoDBInfo(j3.class);
        f250286t1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[24];
        String[] strArr = new String[25];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "INTEGER");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "localSeq";
        e0Var.f264828d.put("localSeq", "INTEGER");
        e0Var.f264827c[4] = "updateSeq";
        e0Var.f264828d.put("updateSeq", "INTEGER");
        e0Var.f264827c[5] = "flag";
        e0Var.f264828d.put("flag", "INTEGER");
        e0Var.f264827c[6] = "sourceId";
        e0Var.f264828d.put("sourceId", "TEXT");
        e0Var.f264827c[7] = "itemStatus";
        e0Var.f264828d.put("itemStatus", "INTEGER");
        e0Var.f264827c[8] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER");
        e0Var.f264827c[9] = "sourceCreateTime";
        e0Var.f264828d.put("sourceCreateTime", "LONG");
        e0Var.f264827c[10] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[11] = "fromUser";
        e0Var.f264828d.put("fromUser", "TEXT");
        e0Var.f264827c[12] = "toUser";
        e0Var.f264828d.put("toUser", "TEXT");
        e0Var.f264827c[13] = "realChatName";
        e0Var.f264828d.put("realChatName", "TEXT");
        e0Var.f264827c[14] = "favProto";
        e0Var.f264828d.put("favProto", "BLOB");
        e0Var.f264827c[15] = "xml";
        e0Var.f264828d.put("xml", "TEXT");
        e0Var.f264827c[16] = "ext";
        e0Var.f264828d.put("ext", "TEXT");
        e0Var.f264827c[17] = "edittime";
        e0Var.f264828d.put("edittime", "LONG");
        e0Var.f264827c[18] = "tagProto";
        e0Var.f264828d.put("tagProto", "BLOB");
        e0Var.f264827c[19] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT");
        e0Var.f264827c[20] = "datatotalsize";
        e0Var.f264828d.put("datatotalsize", "LONG");
        e0Var.f264827c[21] = "transferCtx";
        e0Var.f264828d.put("transferCtx", "TEXT default '' ");
        e0Var.f264827c[22] = "targetID";
        e0Var.f264828d.put("targetID", "INTEGER");
        e0Var.f264827c[23] = "subType";
        e0Var.f264828d.put("subType", "INTEGER");
        e0Var.f264827c[24] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  id INTEGER,  type INTEGER,  localSeq INTEGER,  updateSeq INTEGER,  flag INTEGER,  sourceId TEXT,  itemStatus INTEGER,  sourceType INTEGER,  sourceCreateTime LONG,  updateTime LONG,  fromUser TEXT,  toUser TEXT,  realChatName TEXT,  favProto BLOB,  xml TEXT,  ext TEXT,  edittime LONG,  tagProto BLOB,  sessionId TEXT,  datatotalsize LONG,  transferCtx TEXT default '' ,  targetID INTEGER,  subType INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        if (columnNames == null) {
            return;
        }
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            int iHashCode = columnNames[i16].hashCode();
            if (H == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.f250289d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_id = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250279J == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_localSeq = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_updateSeq = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_sourceId = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_itemStatus = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_sourceCreateTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_fromUser = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_toUser = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_realChatName = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_favProto = (tl0) new tl0().parseFrom(blob);
                    }
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_xml = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_ext = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_edittime = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250281p0 == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_tagProto = (jm0) new jm0().parseFrom(blob2);
                    }
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250287x0 == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250288y0 == iHashCode) {
                try {
                    this.field_datatotalsize = cursor.getLong(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250280l1 == iHashCode) {
                try {
                    this.field_transferCtx = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250282p1 == iHashCode) {
                try {
                    this.field_targetID = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250283q1 == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavItemInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250284r1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250289d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f250290e) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.field_id));
        }
        if (this.f250291f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250292g) {
            contentValues.put("localSeq", Integer.valueOf(this.field_localSeq));
        }
        if (this.f250293h) {
            contentValues.put("updateSeq", Integer.valueOf(this.field_updateSeq));
        }
        if (this.f250294i) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.f250295m) {
            contentValues.put("sourceId", this.field_sourceId);
        }
        if (this.f250296n) {
            contentValues.put("itemStatus", Integer.valueOf(this.field_itemStatus));
        }
        if (this.f250297o) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.f250298p) {
            contentValues.put("sourceCreateTime", Long.valueOf(this.field_sourceCreateTime));
        }
        if (this.f250299q) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f250300r) {
            contentValues.put("fromUser", this.field_fromUser);
        }
        if (this.f250301s) {
            contentValues.put("toUser", this.field_toUser);
        }
        if (this.f250302t) {
            contentValues.put("realChatName", this.field_realChatName);
        }
        if (this.f250303u) {
            tl0 tl0Var = this.field_favProto;
            if (tl0Var != null) {
                try {
                    contentValues.put("favProto", tl0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavItemInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("favProto", (byte[]) null);
            }
        }
        if (this.f250304v) {
            contentValues.put("xml", this.field_xml);
        }
        if (this.f250305w) {
            contentValues.put("ext", this.field_ext);
        }
        if (this.f250306x) {
            contentValues.put("edittime", Long.valueOf(this.field_edittime));
        }
        if (this.f250307y) {
            jm0 jm0Var = this.field_tagProto;
            if (jm0Var != null) {
                try {
                    contentValues.put("tagProto", jm0Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavItemInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("tagProto", (byte[]) null);
            }
        }
        if (this.f250308z) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.A) {
            contentValues.put("datatotalsize", Long.valueOf(this.field_datatotalsize));
        }
        if (this.field_transferCtx == null) {
            this.field_transferCtx = "";
        }
        if (this.B) {
            contentValues.put("transferCtx", this.field_transferCtx);
        }
        if (this.C) {
            contentValues.put("targetID", Integer.valueOf(this.field_targetID));
        }
        if (this.D) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavItemInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavItemInfo ( ");
        ht4.e0 e0Var = f250285s1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : G) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavItemInfo", "createTableSql %s", str2);
            i0Var.i("FavItemInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavItemInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavItemInfo", "updateTableSql %s", str3);
            i0Var.i("FavItemInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavItemInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250285s1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250286t1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return E;
    }

    @Override // ht4.f0
    public String getTableName() {
        return E.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_LOCALID, Long.valueOf(this.field_localId));
            oy0.f.b(jSONObject, d4.COL_ID, Integer.valueOf(this.field_id));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "localSeq", Integer.valueOf(this.field_localSeq));
            oy0.f.b(jSONObject, "updateSeq", Integer.valueOf(this.field_updateSeq));
            oy0.f.b(jSONObject, "flag", Integer.valueOf(this.field_flag));
            oy0.f.b(jSONObject, "sourceId", this.field_sourceId);
            oy0.f.b(jSONObject, "itemStatus", Integer.valueOf(this.field_itemStatus));
            oy0.f.b(jSONObject, "sourceType", Integer.valueOf(this.field_sourceType));
            oy0.f.b(jSONObject, "sourceCreateTime", Long.valueOf(this.field_sourceCreateTime));
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
            oy0.f.b(jSONObject, "fromUser", this.field_fromUser);
            oy0.f.b(jSONObject, "toUser", this.field_toUser);
            oy0.f.b(jSONObject, "realChatName", this.field_realChatName);
            oy0.f.b(jSONObject, "favProto", this.field_favProto);
            oy0.f.b(jSONObject, "xml", this.field_xml);
            oy0.f.b(jSONObject, "ext", this.field_ext);
            oy0.f.b(jSONObject, "edittime", Long.valueOf(this.field_edittime));
            oy0.f.b(jSONObject, "tagProto", this.field_tagProto);
            oy0.f.b(jSONObject, "sessionId", this.field_sessionId);
            oy0.f.b(jSONObject, "datatotalsize", Long.valueOf(this.field_datatotalsize));
            oy0.f.b(jSONObject, "transferCtx", this.field_transferCtx);
            oy0.f.b(jSONObject, "targetID", Integer.valueOf(this.field_targetID));
            oy0.f.b(jSONObject, "subType", Integer.valueOf(this.field_subType));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f250289d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsInteger(d4.COL_ID).intValue();
            if (z16) {
                this.f250290e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250291f = true;
            }
        }
        if (contentValues.containsKey("localSeq")) {
            this.field_localSeq = contentValues.getAsInteger("localSeq").intValue();
            if (z16) {
                this.f250292g = true;
            }
        }
        if (contentValues.containsKey("updateSeq")) {
            this.field_updateSeq = contentValues.getAsInteger("updateSeq").intValue();
            if (z16) {
                this.f250293h = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f250294i = true;
            }
        }
        if (contentValues.containsKey("sourceId")) {
            this.field_sourceId = contentValues.getAsString("sourceId");
            if (z16) {
                this.f250295m = true;
            }
        }
        if (contentValues.containsKey("itemStatus")) {
            this.field_itemStatus = contentValues.getAsInteger("itemStatus").intValue();
            if (z16) {
                this.f250296n = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.f250297o = true;
            }
        }
        if (contentValues.containsKey("sourceCreateTime")) {
            this.field_sourceCreateTime = contentValues.getAsLong("sourceCreateTime").longValue();
            if (z16) {
                this.f250298p = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250299q = true;
            }
        }
        if (contentValues.containsKey("fromUser")) {
            this.field_fromUser = contentValues.getAsString("fromUser");
            if (z16) {
                this.f250300r = true;
            }
        }
        if (contentValues.containsKey("toUser")) {
            this.field_toUser = contentValues.getAsString("toUser");
            if (z16) {
                this.f250301s = true;
            }
        }
        if (contentValues.containsKey("realChatName")) {
            this.field_realChatName = contentValues.getAsString("realChatName");
            if (z16) {
                this.f250302t = true;
            }
        }
        if (contentValues.containsKey("favProto")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("favProto");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_favProto = (tl0) new tl0().parseFrom(asByteArray);
                    if (z16) {
                        this.f250303u = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavItemInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("xml")) {
            this.field_xml = contentValues.getAsString("xml");
            if (z16) {
                this.f250304v = true;
            }
        }
        if (contentValues.containsKey("ext")) {
            this.field_ext = contentValues.getAsString("ext");
            if (z16) {
                this.f250305w = true;
            }
        }
        if (contentValues.containsKey("edittime")) {
            this.field_edittime = contentValues.getAsLong("edittime").longValue();
            if (z16) {
                this.f250306x = true;
            }
        }
        if (contentValues.containsKey("tagProto")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("tagProto");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_tagProto = (jm0) new jm0().parseFrom(asByteArray2);
                    if (z16) {
                        this.f250307y = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavItemInfo", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f250308z = true;
            }
        }
        if (contentValues.containsKey("datatotalsize")) {
            this.field_datatotalsize = contentValues.getAsLong("datatotalsize").longValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("transferCtx")) {
            this.field_transferCtx = contentValues.getAsString("transferCtx");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("targetID")) {
            this.field_targetID = contentValues.getAsInteger("targetID").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
