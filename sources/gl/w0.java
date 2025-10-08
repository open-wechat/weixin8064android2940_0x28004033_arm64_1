package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f253238J;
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

    /* renamed from: y, reason: collision with root package name */
    public static final lt4.i0 f253239y;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f253240z;
    public int field_atAll;
    public int field_atCount;
    public long field_bizChatId;
    public String field_brandUserName;
    public int field_chatType;
    public String field_content;
    public String field_digest;
    public String field_digestUser;
    public String field_editingMsg;
    public long field_flag;
    public int field_isSend;
    public long field_lastMsgID;
    public long field_lastMsgTime;
    public int field_msgCount;
    public String field_msgType;
    public int field_newUnReadCount;
    public int field_status;
    public int field_unReadCount;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253241d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253242e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253243f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253244g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253245h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253246i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253247m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253248n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253249o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f253250p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f253251q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f253252r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f253253s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f253254t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f253255u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f253256v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f253257w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f253258x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizChatConversation");
        f253239y = i0Var;
        String tableName = i0Var.f300486a;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253240z = new String[0];
        A = 193082758;
        B = -64277091;
        C = 932971136;
        D = 1436007616;
        E = 1996652390;
        F = -1067067784;
        G = 951530617;
        H = -1331913276;
        I = -1309115473;
        f253238J = -720175972;
        K = -1731317047;
        L = 1437412018;
        M = -892481550;
        N = -1180128302;
        P = 1343750747;
        Q = -1309392370;
        R = 3145580;
        S = 93103214;
        T = 108705909;
        U = initAutoDBInfo(w0.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "bizChatId";
        e0Var.f264828d.put("bizChatId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "bizChatId";
        e0Var.f264827c[1] = "brandUserName";
        e0Var.f264828d.put("brandUserName", "TEXT");
        e0Var.f264827c[2] = "unReadCount";
        e0Var.f264828d.put("unReadCount", "INTEGER");
        e0Var.f264827c[3] = "newUnReadCount";
        e0Var.f264828d.put("newUnReadCount", "INTEGER");
        e0Var.f264827c[4] = "lastMsgID";
        e0Var.f264828d.put("lastMsgID", "LONG");
        e0Var.f264827c[5] = "lastMsgTime";
        e0Var.f264828d.put("lastMsgTime", "LONG");
        e0Var.f264827c[6] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[7] = "digest";
        e0Var.f264828d.put("digest", "TEXT default '' ");
        e0Var.f264827c[8] = "digestUser";
        e0Var.f264828d.put("digestUser", "TEXT default '' ");
        e0Var.f264827c[9] = "atCount";
        e0Var.f264828d.put("atCount", "INTEGER default '0' ");
        e0Var.f264827c[10] = "editingMsg";
        e0Var.f264828d.put("editingMsg", "TEXT");
        e0Var.f264827c[11] = "chatType";
        e0Var.f264828d.put("chatType", "INTEGER");
        e0Var.f264827c[12] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[13] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER default '0' ");
        e0Var.f264827c[14] = "msgType";
        e0Var.f264828d.put("msgType", "TEXT default '' ");
        e0Var.f264827c[15] = "msgCount";
        e0Var.f264828d.put("msgCount", "INTEGER default '0' ");
        e0Var.f264827c[16] = "flag";
        e0Var.f264828d.put("flag", "LONG default '0' ");
        e0Var.f264827c[17] = "atAll";
        e0Var.f264828d.put("atAll", "INTEGER default '0' ");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " bizChatId LONG PRIMARY KEY ,  brandUserName TEXT,  unReadCount INTEGER,  newUnReadCount INTEGER,  lastMsgID LONG,  lastMsgTime LONG,  content TEXT,  digest TEXT default '' ,  digestUser TEXT default '' ,  atCount INTEGER default '0' ,  editingMsg TEXT,  chatType INTEGER,  status INTEGER default '0' ,  isSend INTEGER default '0' ,  msgType TEXT default '' ,  msgCount INTEGER default '0' ,  flag LONG default '0' ,  atAll INTEGER default '0' ";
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
            if (A == iHashCode) {
                try {
                    this.field_bizChatId = cursor.getLong(i16);
                    this.f253241d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_brandUserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_unReadCount = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_newUnReadCount = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_lastMsgID = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_lastMsgTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_digestUser = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253238J == iHashCode) {
                try {
                    this.field_atCount = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_editingMsg = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_chatType = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_msgType = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_msgCount = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_flag = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_atAll = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatConversation", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253241d) {
            contentValues.put("bizChatId", Long.valueOf(this.field_bizChatId));
        }
        if (this.f253242e) {
            contentValues.put("brandUserName", this.field_brandUserName);
        }
        if (this.f253243f) {
            contentValues.put("unReadCount", Integer.valueOf(this.field_unReadCount));
        }
        if (this.f253244g) {
            contentValues.put("newUnReadCount", Integer.valueOf(this.field_newUnReadCount));
        }
        if (this.f253245h) {
            contentValues.put("lastMsgID", Long.valueOf(this.field_lastMsgID));
        }
        if (this.f253246i) {
            contentValues.put("lastMsgTime", Long.valueOf(this.field_lastMsgTime));
        }
        if (this.f253247m) {
            contentValues.put("content", this.field_content);
        }
        if (this.field_digest == null) {
            this.field_digest = "";
        }
        if (this.f253248n) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.field_digestUser == null) {
            this.field_digestUser = "";
        }
        if (this.f253249o) {
            contentValues.put("digestUser", this.field_digestUser);
        }
        if (this.f253250p) {
            contentValues.put("atCount", Integer.valueOf(this.field_atCount));
        }
        if (this.f253251q) {
            contentValues.put("editingMsg", this.field_editingMsg);
        }
        if (this.f253252r) {
            contentValues.put("chatType", Integer.valueOf(this.field_chatType));
        }
        if (this.f253253s) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f253254t) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.field_msgType == null) {
            this.field_msgType = "";
        }
        if (this.f253255u) {
            contentValues.put("msgType", this.field_msgType);
        }
        if (this.f253256v) {
            contentValues.put("msgCount", Integer.valueOf(this.field_msgCount));
        }
        if (this.f253257w) {
            contentValues.put("flag", Long.valueOf(this.field_flag));
        }
        if (this.f253258x) {
            contentValues.put("atAll", Integer.valueOf(this.field_atAll));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizChatConversation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizChatConversation ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253240z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatConversation", "createTableSql %s", str2);
            i0Var.i("BizChatConversation", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizChatConversation", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatConversation", "updateTableSql %s", str3);
            i0Var.i("BizChatConversation", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatConversation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Long.valueOf(this.field_bizChatId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253239y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253239y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bizChatId")) {
            this.field_bizChatId = contentValues.getAsLong("bizChatId").longValue();
            if (z16) {
                this.f253241d = true;
            }
        }
        if (contentValues.containsKey("brandUserName")) {
            this.field_brandUserName = contentValues.getAsString("brandUserName");
            if (z16) {
                this.f253242e = true;
            }
        }
        if (contentValues.containsKey("unReadCount")) {
            this.field_unReadCount = contentValues.getAsInteger("unReadCount").intValue();
            if (z16) {
                this.f253243f = true;
            }
        }
        if (contentValues.containsKey("newUnReadCount")) {
            this.field_newUnReadCount = contentValues.getAsInteger("newUnReadCount").intValue();
            if (z16) {
                this.f253244g = true;
            }
        }
        if (contentValues.containsKey("lastMsgID")) {
            this.field_lastMsgID = contentValues.getAsLong("lastMsgID").longValue();
            if (z16) {
                this.f253245h = true;
            }
        }
        if (contentValues.containsKey("lastMsgTime")) {
            this.field_lastMsgTime = contentValues.getAsLong("lastMsgTime").longValue();
            if (z16) {
                this.f253246i = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f253247m = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f253248n = true;
            }
        }
        if (contentValues.containsKey("digestUser")) {
            this.field_digestUser = contentValues.getAsString("digestUser");
            if (z16) {
                this.f253249o = true;
            }
        }
        if (contentValues.containsKey("atCount")) {
            this.field_atCount = contentValues.getAsInteger("atCount").intValue();
            if (z16) {
                this.f253250p = true;
            }
        }
        if (contentValues.containsKey("editingMsg")) {
            this.field_editingMsg = contentValues.getAsString("editingMsg");
            if (z16) {
                this.f253251q = true;
            }
        }
        if (contentValues.containsKey("chatType")) {
            this.field_chatType = contentValues.getAsInteger("chatType").intValue();
            if (z16) {
                this.f253252r = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f253253s = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f253254t = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsString("msgType");
            if (z16) {
                this.f253255u = true;
            }
        }
        if (contentValues.containsKey("msgCount")) {
            this.field_msgCount = contentValues.getAsInteger("msgCount").intValue();
            if (z16) {
                this.f253256v = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsLong("flag").longValue();
            if (z16) {
                this.f253257w = true;
            }
        }
        if (contentValues.containsKey("atAll")) {
            this.field_atAll = contentValues.getAsInteger("atAll").intValue();
            if (z16) {
                this.f253258x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
