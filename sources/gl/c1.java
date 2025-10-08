package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c1 extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final String[] C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f248633J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final ht4.e0 U;
    public static final kt4.e V;

    /* renamed from: v */
    public static final lt4.i0 f248634v;

    /* renamed from: w */
    public static final lt4.a f248635w;

    /* renamed from: x */
    public static final lt4.a f248636x;

    /* renamed from: y */
    public static final lt4.a f248637y;

    /* renamed from: z */
    public static final lt4.a f248638z;
    public String field_digest;
    public String field_digestType;
    public String field_digestUser;
    public String field_editingMsg;
    public int field_isSend;
    public long field_lastMsgID;
    public long field_placedFlag;
    public int field_readStatus;
    public String field_selfBiz;
    public String field_sessionId;
    public int field_status;
    public String field_talker;
    public int field_type;
    public int field_unReadCount;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f248639d = true;

    /* renamed from: e */
    public boolean f248640e = true;

    /* renamed from: f */
    public boolean f248641f = true;

    /* renamed from: g */
    public boolean f248642g = true;

    /* renamed from: h */
    public boolean f248643h = true;

    /* renamed from: i */
    public boolean f248644i = true;

    /* renamed from: m */
    public boolean f248645m = true;

    /* renamed from: n */
    public boolean f248646n = true;

    /* renamed from: o */
    public boolean f248647o = true;

    /* renamed from: p */
    public boolean f248648p = true;

    /* renamed from: q */
    public boolean f248649q = true;

    /* renamed from: r */
    public boolean f248650r = true;

    /* renamed from: s */
    public boolean f248651s = true;

    /* renamed from: t */
    public boolean f248652t = true;

    /* renamed from: u */
    public boolean f248653u = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizFansConversation");
        f248634v = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248635w = new lt4.a("sessionId", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248636x = new lt4.a("selfBiz", "string", tableName, "");
        f248637y = new lt4.a("unReadCount", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248638z = new lt4.a(d4.COL_UPDATETIME, "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("placedFlag", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        B = new lt4.a("type", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        C = new String[]{"CREATE INDEX IF NOT EXISTS BizFansConversation_sessionId_index ON BizFansConversation(sessionId)", "CREATE INDEX IF NOT EXISTS BizFansConversation_talker_index ON BizFansConversation(talker)", "CREATE INDEX IF NOT EXISTS BizFansConversation_selfBiz_index ON BizFansConversation(selfBiz)", "CREATE INDEX IF NOT EXISTS BizFansConversation_username_status ON BizFansConversation(status)", "CREATE INDEX IF NOT EXISTS BizFansConversation_updateTime_index ON BizFansConversation(updateTime)", "CREATE INDEX IF NOT EXISTS BizFansConversation_type_index ON BizFansConversation(type)", "CREATE INDEX IF NOT EXISTS BizFansConversation_readStatus_index ON BizFansConversation(readStatus)"};
        D = 607796817;
        E = -881080743;
        F = 1978098215;
        G = 932971136;
        H = -892481550;
        I = -295931082;
        f248633J = -1331913276;
        K = -1309115473;
        L = -1309139170;
        M = 1996652390;
        N = -1180128302;
        P = -262711991;
        Q = -1731317047;
        R = 3575610;
        S = -500691672;
        T = 108705909;
        U = initAutoDBInfo(c1.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = "selfBiz";
        e0Var.f264828d.put("selfBiz", "TEXT default '' ");
        e0Var.f264827c[3] = "unReadCount";
        e0Var.f264828d.put("unReadCount", "INTEGER default '0' ");
        e0Var.f264827c[4] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[6] = "digest";
        e0Var.f264828d.put("digest", "TEXT default '' ");
        e0Var.f264827c[7] = "digestUser";
        e0Var.f264828d.put("digestUser", "TEXT default '' ");
        e0Var.f264827c[8] = "digestType";
        e0Var.f264828d.put("digestType", "TEXT default '' ");
        e0Var.f264827c[9] = "lastMsgID";
        e0Var.f264828d.put("lastMsgID", "LONG");
        e0Var.f264827c[10] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER");
        e0Var.f264827c[11] = "placedFlag";
        e0Var.f264828d.put("placedFlag", "LONG default '0' ");
        e0Var.f264827c[12] = "editingMsg";
        e0Var.f264828d.put("editingMsg", "TEXT");
        e0Var.f264827c[13] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[14] = "readStatus";
        e0Var.f264828d.put("readStatus", "INTEGER");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  selfBiz TEXT default '' ,  unReadCount INTEGER default '0' ,  status INTEGER default '0' ,  updateTime LONG default '0' ,  digest TEXT default '' ,  digestUser TEXT default '' ,  digestType TEXT default '' ,  lastMsgID LONG,  isSend INTEGER,  placedFlag LONG default '0' ,  editingMsg TEXT,  type INTEGER,  readStatus INTEGER";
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
            if (D == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f248639d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_selfBiz = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_unReadCount = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248633J == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_digestUser = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_digestType = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_lastMsgID = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_placedFlag = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_editingMsg = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_readStatus = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansConversation", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f248639d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f248640e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_selfBiz == null) {
            this.field_selfBiz = "";
        }
        if (this.f248641f) {
            contentValues.put("selfBiz", this.field_selfBiz);
        }
        if (this.f248642g) {
            contentValues.put("unReadCount", Integer.valueOf(this.field_unReadCount));
        }
        if (this.f248643h) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f248644i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.field_digest == null) {
            this.field_digest = "";
        }
        if (this.f248645m) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.field_digestUser == null) {
            this.field_digestUser = "";
        }
        if (this.f248646n) {
            contentValues.put("digestUser", this.field_digestUser);
        }
        if (this.field_digestType == null) {
            this.field_digestType = "";
        }
        if (this.f248647o) {
            contentValues.put("digestType", this.field_digestType);
        }
        if (this.f248648p) {
            contentValues.put("lastMsgID", Long.valueOf(this.field_lastMsgID));
        }
        if (this.f248649q) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.f248650r) {
            contentValues.put("placedFlag", Long.valueOf(this.field_placedFlag));
        }
        if (this.f248651s) {
            contentValues.put("editingMsg", this.field_editingMsg);
        }
        if (this.f248652t) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248653u) {
            contentValues.put("readStatus", Integer.valueOf(this.field_readStatus));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizFansConversation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizFansConversation ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : C) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansConversation", "createTableSql %s", str2);
            i0Var.i("BizFansConversation", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizFansConversation", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansConversation", "updateTableSql %s", str3);
            i0Var.i("BizFansConversation", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansConversation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return V;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248634v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248634v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f248639d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f248640e = true;
            }
        }
        if (contentValues.containsKey("selfBiz")) {
            this.field_selfBiz = contentValues.getAsString("selfBiz");
            if (z16) {
                this.f248641f = true;
            }
        }
        if (contentValues.containsKey("unReadCount")) {
            this.field_unReadCount = contentValues.getAsInteger("unReadCount").intValue();
            if (z16) {
                this.f248642g = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f248643h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f248644i = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f248645m = true;
            }
        }
        if (contentValues.containsKey("digestUser")) {
            this.field_digestUser = contentValues.getAsString("digestUser");
            if (z16) {
                this.f248646n = true;
            }
        }
        if (contentValues.containsKey("digestType")) {
            this.field_digestType = contentValues.getAsString("digestType");
            if (z16) {
                this.f248647o = true;
            }
        }
        if (contentValues.containsKey("lastMsgID")) {
            this.field_lastMsgID = contentValues.getAsLong("lastMsgID").longValue();
            if (z16) {
                this.f248648p = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f248649q = true;
            }
        }
        if (contentValues.containsKey("placedFlag")) {
            this.field_placedFlag = contentValues.getAsLong("placedFlag").longValue();
            if (z16) {
                this.f248650r = true;
            }
        }
        if (contentValues.containsKey("editingMsg")) {
            this.field_editingMsg = contentValues.getAsString("editingMsg");
            if (z16) {
                this.f248651s = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248652t = true;
            }
        }
        if (contentValues.containsKey("readStatus")) {
            this.field_readStatus = contentValues.getAsInteger("readStatus").intValue();
            if (z16) {
                this.f248653u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
