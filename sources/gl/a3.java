package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class a3 extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final lt4.a C;
    public static final lt4.a D;
    public static final lt4.a E;
    public static final String[] F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f248140J;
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

    /* renamed from: p0, reason: collision with root package name */
    public static final ht4.e0 f248141p0;

    /* renamed from: x0, reason: collision with root package name */
    public static final kt4.e f248142x0;

    /* renamed from: y, reason: collision with root package name */
    public static final lt4.i0 f248143y;

    /* renamed from: z, reason: collision with root package name */
    public static final lt4.a f248144z;
    public int field_addScene;
    public String field_contentFromUsername;
    public String field_contentFullPhoneNumMD5;
    public String field_contentNickname;
    public String field_contentPhoneNumMD5;
    public String field_contentVerifyContent;
    public String field_displayName;
    public String field_encryptTalker;
    public String field_fmsgContent;
    public int field_fmsgIsHasShowSelfQRCode;
    public int field_fmsgIsSend;
    public long field_fmsgSysRowId;
    public int field_fmsgType;
    public int field_isNew;
    public long field_lastModifiedTime;
    public int field_recvFmsgType;
    public int field_state;
    public String field_talker;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248145d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248146e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248147f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248148g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248149h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248150i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248151m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248152n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248153o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f248154p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f248155q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f248156r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f248157s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f248158t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f248159u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f248160v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f248161w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f248162x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("fmessage_conversation");
        f248143y = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248144z = new lt4.a("talker", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("lastModifiedTime", "long", tableName, "");
        B = new lt4.a("isNew", "int", tableName, "");
        C = new lt4.a("addScene", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new lt4.a("fmsgIsSend", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        E = new lt4.a("fmsgIsHasShowSelfQRCode", "int", tableName, "");
        F = new String[]{"CREATE INDEX IF NOT EXISTS fmconversation_isnew_Index ON fmessage_conversation(isNew)"};
        G = -881080743;
        H = -650394338;
        I = 1714148973;
        f248140J = 109757585;
        K = -1540361492;
        L = 100473878;
        M = -1247417237;
        N = 1383537731;
        P = -331551475;
        Q = -1278221515;
        R = 1487608478;
        S = -1292739781;
        T = -1595845191;
        U = -1800620025;
        V = -742030067;
        W = 1750003582;
        X = 690307527;
        Y = -14629716;
        Z = 108705909;
        f248141p0 = initAutoDBInfo(a3.class);
        f248142x0 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '0'  PRIMARY KEY ");
        e0Var.f264826b = "talker";
        e0Var.f264827c[1] = "encryptTalker";
        e0Var.f264828d.put("encryptTalker", "TEXT default '' ");
        e0Var.f264827c[2] = "displayName";
        e0Var.f264828d.put("displayName", "TEXT default '' ");
        e0Var.f264827c[3] = "state";
        e0Var.f264828d.put("state", "INTEGER default '0' ");
        e0Var.f264827c[4] = "lastModifiedTime";
        e0Var.f264828d.put("lastModifiedTime", "LONG default '0' ");
        e0Var.f264827c[5] = "isNew";
        e0Var.f264828d.put("isNew", "INTEGER default '0' ");
        e0Var.f264827c[6] = "addScene";
        e0Var.f264828d.put("addScene", "INTEGER default '0' ");
        e0Var.f264827c[7] = "fmsgSysRowId";
        e0Var.f264828d.put("fmsgSysRowId", "LONG default '0' ");
        e0Var.f264827c[8] = "fmsgIsSend";
        e0Var.f264828d.put("fmsgIsSend", "INTEGER default '0' ");
        e0Var.f264827c[9] = "fmsgType";
        e0Var.f264828d.put("fmsgType", "INTEGER default '0' ");
        e0Var.f264827c[10] = "fmsgContent";
        e0Var.f264828d.put("fmsgContent", "TEXT default '' ");
        e0Var.f264827c[11] = "recvFmsgType";
        e0Var.f264828d.put("recvFmsgType", "INTEGER default '0' ");
        e0Var.f264827c[12] = "contentFromUsername";
        e0Var.f264828d.put("contentFromUsername", "TEXT default '' ");
        e0Var.f264827c[13] = "contentNickname";
        e0Var.f264828d.put("contentNickname", "TEXT default '' ");
        e0Var.f264827c[14] = "contentPhoneNumMD5";
        e0Var.f264828d.put("contentPhoneNumMD5", "TEXT default '' ");
        e0Var.f264827c[15] = "contentFullPhoneNumMD5";
        e0Var.f264828d.put("contentFullPhoneNumMD5", "TEXT default '' ");
        e0Var.f264827c[16] = "contentVerifyContent";
        e0Var.f264828d.put("contentVerifyContent", "TEXT default '' ");
        e0Var.f264827c[17] = "fmsgIsHasShowSelfQRCode";
        e0Var.f264828d.put("fmsgIsHasShowSelfQRCode", "INTEGER default '0' ");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " talker TEXT default '0'  PRIMARY KEY ,  encryptTalker TEXT default '' ,  displayName TEXT default '' ,  state INTEGER default '0' ,  lastModifiedTime LONG default '0' ,  isNew INTEGER default '0' ,  addScene INTEGER default '0' ,  fmsgSysRowId LONG default '0' ,  fmsgIsSend INTEGER default '0' ,  fmsgType INTEGER default '0' ,  fmsgContent TEXT default '' ,  recvFmsgType INTEGER default '0' ,  contentFromUsername TEXT default '' ,  contentNickname TEXT default '' ,  contentPhoneNumMD5 TEXT default '' ,  contentFullPhoneNumMD5 TEXT default '' ,  contentVerifyContent TEXT default '' ,  fmsgIsHasShowSelfQRCode INTEGER default '0' ";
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
            if (G == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                    this.f248145d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_encryptTalker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_displayName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248140J == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_lastModifiedTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_isNew = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_addScene = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_fmsgSysRowId = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_fmsgIsSend = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_fmsgType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_fmsgContent = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_recvFmsgType = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_contentFromUsername = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_contentNickname = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_contentPhoneNumMD5 = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_contentFullPhoneNumMD5 = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_contentVerifyContent = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_fmsgIsHasShowSelfQRCode = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageConversation", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_talker == null) {
            this.field_talker = "0";
        }
        if (this.f248145d) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_encryptTalker == null) {
            this.field_encryptTalker = "";
        }
        if (this.f248146e) {
            contentValues.put("encryptTalker", this.field_encryptTalker);
        }
        if (this.field_displayName == null) {
            this.field_displayName = "";
        }
        if (this.f248147f) {
            contentValues.put("displayName", this.field_displayName);
        }
        if (this.f248148g) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f248149h) {
            contentValues.put("lastModifiedTime", Long.valueOf(this.field_lastModifiedTime));
        }
        if (this.f248150i) {
            contentValues.put("isNew", Integer.valueOf(this.field_isNew));
        }
        if (this.f248151m) {
            contentValues.put("addScene", Integer.valueOf(this.field_addScene));
        }
        if (this.f248152n) {
            contentValues.put("fmsgSysRowId", Long.valueOf(this.field_fmsgSysRowId));
        }
        if (this.f248153o) {
            contentValues.put("fmsgIsSend", Integer.valueOf(this.field_fmsgIsSend));
        }
        if (this.f248154p) {
            contentValues.put("fmsgType", Integer.valueOf(this.field_fmsgType));
        }
        if (this.field_fmsgContent == null) {
            this.field_fmsgContent = "";
        }
        if (this.f248155q) {
            contentValues.put("fmsgContent", this.field_fmsgContent);
        }
        if (this.f248156r) {
            contentValues.put("recvFmsgType", Integer.valueOf(this.field_recvFmsgType));
        }
        if (this.field_contentFromUsername == null) {
            this.field_contentFromUsername = "";
        }
        if (this.f248157s) {
            contentValues.put("contentFromUsername", this.field_contentFromUsername);
        }
        if (this.field_contentNickname == null) {
            this.field_contentNickname = "";
        }
        if (this.f248158t) {
            contentValues.put("contentNickname", this.field_contentNickname);
        }
        if (this.field_contentPhoneNumMD5 == null) {
            this.field_contentPhoneNumMD5 = "";
        }
        if (this.f248159u) {
            contentValues.put("contentPhoneNumMD5", this.field_contentPhoneNumMD5);
        }
        if (this.field_contentFullPhoneNumMD5 == null) {
            this.field_contentFullPhoneNumMD5 = "";
        }
        if (this.f248160v) {
            contentValues.put("contentFullPhoneNumMD5", this.field_contentFullPhoneNumMD5);
        }
        if (this.field_contentVerifyContent == null) {
            this.field_contentVerifyContent = "";
        }
        if (this.f248161w) {
            contentValues.put("contentVerifyContent", this.field_contentVerifyContent);
        }
        if (this.f248162x) {
            contentValues.put("fmsgIsHasShowSelfQRCode", Integer.valueOf(this.field_fmsgIsHasShowSelfQRCode));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFMessageConversation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS fmessage_conversation ( ");
        ht4.e0 e0Var = f248141p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : F) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageConversation", "createTableSql %s", str2);
            i0Var.i("fmessage_conversation", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "fmessage_conversation", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageConversation", "updateTableSql %s", str3);
            i0Var.i("fmessage_conversation", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageConversation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248141p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248142x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_talker;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248143y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248143y.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "talker", this.field_talker);
            oy0.f.b(jSONObject, "encryptTalker", this.field_encryptTalker);
            oy0.f.b(jSONObject, "displayName", this.field_displayName);
            oy0.f.b(jSONObject, "state", Integer.valueOf(this.field_state));
            oy0.f.b(jSONObject, "lastModifiedTime", Long.valueOf(this.field_lastModifiedTime));
            oy0.f.b(jSONObject, "isNew", Integer.valueOf(this.field_isNew));
            oy0.f.b(jSONObject, "addScene", Integer.valueOf(this.field_addScene));
            oy0.f.b(jSONObject, "fmsgSysRowId", Long.valueOf(this.field_fmsgSysRowId));
            oy0.f.b(jSONObject, "fmsgIsSend", Integer.valueOf(this.field_fmsgIsSend));
            oy0.f.b(jSONObject, "fmsgType", Integer.valueOf(this.field_fmsgType));
            oy0.f.b(jSONObject, "fmsgContent", this.field_fmsgContent);
            oy0.f.b(jSONObject, "recvFmsgType", Integer.valueOf(this.field_recvFmsgType));
            oy0.f.b(jSONObject, "contentFromUsername", this.field_contentFromUsername);
            oy0.f.b(jSONObject, "contentNickname", this.field_contentNickname);
            oy0.f.b(jSONObject, "contentPhoneNumMD5", this.field_contentPhoneNumMD5);
            oy0.f.b(jSONObject, "contentFullPhoneNumMD5", this.field_contentFullPhoneNumMD5);
            oy0.f.b(jSONObject, "contentVerifyContent", this.field_contentVerifyContent);
            oy0.f.b(jSONObject, "fmsgIsHasShowSelfQRCode", Integer.valueOf(this.field_fmsgIsHasShowSelfQRCode));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f248145d = true;
            }
        }
        if (contentValues.containsKey("encryptTalker")) {
            this.field_encryptTalker = contentValues.getAsString("encryptTalker");
            if (z16) {
                this.f248146e = true;
            }
        }
        if (contentValues.containsKey("displayName")) {
            this.field_displayName = contentValues.getAsString("displayName");
            if (z16) {
                this.f248147f = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f248148g = true;
            }
        }
        if (contentValues.containsKey("lastModifiedTime")) {
            this.field_lastModifiedTime = contentValues.getAsLong("lastModifiedTime").longValue();
            if (z16) {
                this.f248149h = true;
            }
        }
        if (contentValues.containsKey("isNew")) {
            this.field_isNew = contentValues.getAsInteger("isNew").intValue();
            if (z16) {
                this.f248150i = true;
            }
        }
        if (contentValues.containsKey("addScene")) {
            this.field_addScene = contentValues.getAsInteger("addScene").intValue();
            if (z16) {
                this.f248151m = true;
            }
        }
        if (contentValues.containsKey("fmsgSysRowId")) {
            this.field_fmsgSysRowId = contentValues.getAsLong("fmsgSysRowId").longValue();
            if (z16) {
                this.f248152n = true;
            }
        }
        if (contentValues.containsKey("fmsgIsSend")) {
            this.field_fmsgIsSend = contentValues.getAsInteger("fmsgIsSend").intValue();
            if (z16) {
                this.f248153o = true;
            }
        }
        if (contentValues.containsKey("fmsgType")) {
            this.field_fmsgType = contentValues.getAsInteger("fmsgType").intValue();
            if (z16) {
                this.f248154p = true;
            }
        }
        if (contentValues.containsKey("fmsgContent")) {
            this.field_fmsgContent = contentValues.getAsString("fmsgContent");
            if (z16) {
                this.f248155q = true;
            }
        }
        if (contentValues.containsKey("recvFmsgType")) {
            this.field_recvFmsgType = contentValues.getAsInteger("recvFmsgType").intValue();
            if (z16) {
                this.f248156r = true;
            }
        }
        if (contentValues.containsKey("contentFromUsername")) {
            this.field_contentFromUsername = contentValues.getAsString("contentFromUsername");
            if (z16) {
                this.f248157s = true;
            }
        }
        if (contentValues.containsKey("contentNickname")) {
            this.field_contentNickname = contentValues.getAsString("contentNickname");
            if (z16) {
                this.f248158t = true;
            }
        }
        if (contentValues.containsKey("contentPhoneNumMD5")) {
            this.field_contentPhoneNumMD5 = contentValues.getAsString("contentPhoneNumMD5");
            if (z16) {
                this.f248159u = true;
            }
        }
        if (contentValues.containsKey("contentFullPhoneNumMD5")) {
            this.field_contentFullPhoneNumMD5 = contentValues.getAsString("contentFullPhoneNumMD5");
            if (z16) {
                this.f248160v = true;
            }
        }
        if (contentValues.containsKey("contentVerifyContent")) {
            this.field_contentVerifyContent = contentValues.getAsString("contentVerifyContent");
            if (z16) {
                this.f248161w = true;
            }
        }
        if (contentValues.containsKey("fmsgIsHasShowSelfQRCode")) {
            this.field_fmsgIsHasShowSelfQRCode = contentValues.getAsInteger("fmsgIsHasShowSelfQRCode").intValue();
            if (z16) {
                this.f248162x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
