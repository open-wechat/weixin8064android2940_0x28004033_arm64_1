package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class t5 extends ht4.f0 {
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
    public static final ht4.e0 f252630J;
    public static final kt4.e K;

    /* renamed from: t, reason: collision with root package name */
    public static final lt4.i0 f252631t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f252632u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252633v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252634w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f252635x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252636y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252637z;
    public String field_content;
    public long field_createTime;
    public int field_flag;
    public String field_fromUserName;
    public int field_msgSeq;
    public String field_msgSource;
    public long field_newMsgId;
    public long field_originSvrId;
    public int field_reserved1;
    public long field_reserved2;
    public String field_reserved3;
    public String field_reserved4;
    public String field_toUserName;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252638d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252639e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252640f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252641g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252642h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252643i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252644m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252645n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252646o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f252647p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f252648q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f252649r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f252650s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GetSysCmdMsgInfo");
        f252631t = i0Var;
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
        f252632u = new String[0];
        f252633v = 1718931556;
        f252634w = 1360674492;
        f252635x = 1603284672;
        f252636y = -286735215;
        f252637z = 1369213417;
        A = 951530617;
        B = -1478387972;
        C = -1065033442;
        D = 3145580;
        E = 2022955529;
        F = 2022955530;
        G = 2022955531;
        H = 2022955532;
        I = 108705909;
        f252630J = initAutoDBInfo(t5.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "originSvrId";
        e0Var.f264828d.put("originSvrId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "originSvrId";
        e0Var.f264827c[1] = "newMsgId";
        e0Var.f264828d.put("newMsgId", "LONG");
        e0Var.f264827c[2] = "fromUserName";
        e0Var.f264828d.put("fromUserName", "TEXT default '' ");
        e0Var.f264827c[3] = "toUserName";
        e0Var.f264828d.put("toUserName", "TEXT default '' ");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[5] = "content";
        e0Var.f264828d.put("content", "TEXT default '' ");
        e0Var.f264827c[6] = "msgSource";
        e0Var.f264828d.put("msgSource", "TEXT default '' ");
        e0Var.f264827c[7] = "msgSeq";
        e0Var.f264828d.put("msgSeq", "INTEGER");
        e0Var.f264827c[8] = "flag";
        e0Var.f264828d.put("flag", "INTEGER");
        e0Var.f264827c[9] = "reserved1";
        e0Var.f264828d.put("reserved1", "INTEGER");
        e0Var.f264827c[10] = "reserved2";
        e0Var.f264828d.put("reserved2", "LONG");
        e0Var.f264827c[11] = "reserved3";
        e0Var.f264828d.put("reserved3", "TEXT default '' ");
        e0Var.f264827c[12] = "reserved4";
        e0Var.f264828d.put("reserved4", "TEXT default '' ");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " originSvrId LONG PRIMARY KEY ,  newMsgId LONG,  fromUserName TEXT default '' ,  toUserName TEXT default '' ,  createTime LONG default '0' ,  content TEXT default '' ,  msgSource TEXT default '' ,  msgSeq INTEGER,  flag INTEGER,  reserved1 INTEGER,  reserved2 LONG,  reserved3 TEXT default '' ,  reserved4 TEXT default '' ";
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
            if (f252633v == iHashCode) {
                try {
                    this.field_originSvrId = cursor.getLong(i16);
                    this.f252638d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252634w == iHashCode) {
                try {
                    this.field_newMsgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252635x == iHashCode) {
                try {
                    this.field_fromUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252636y == iHashCode) {
                try {
                    this.field_toUserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252637z == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_msgSource = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_msgSeq = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_reserved1 = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_reserved2 = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_reserved3 = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_reserved4 = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetSysCmdMsgInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252638d) {
            contentValues.put("originSvrId", Long.valueOf(this.field_originSvrId));
        }
        if (this.f252639e) {
            contentValues.put("newMsgId", Long.valueOf(this.field_newMsgId));
        }
        if (this.field_fromUserName == null) {
            this.field_fromUserName = "";
        }
        if (this.f252640f) {
            contentValues.put("fromUserName", this.field_fromUserName);
        }
        if (this.field_toUserName == null) {
            this.field_toUserName = "";
        }
        if (this.f252641g) {
            contentValues.put("toUserName", this.field_toUserName);
        }
        if (this.f252642h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f252643i) {
            contentValues.put("content", this.field_content);
        }
        if (this.field_msgSource == null) {
            this.field_msgSource = "";
        }
        if (this.f252644m) {
            contentValues.put("msgSource", this.field_msgSource);
        }
        if (this.f252645n) {
            contentValues.put("msgSeq", Integer.valueOf(this.field_msgSeq));
        }
        if (this.f252646o) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.f252647p) {
            contentValues.put("reserved1", Integer.valueOf(this.field_reserved1));
        }
        if (this.f252648q) {
            contentValues.put("reserved2", Long.valueOf(this.field_reserved2));
        }
        if (this.field_reserved3 == null) {
            this.field_reserved3 = "";
        }
        if (this.f252649r) {
            contentValues.put("reserved3", this.field_reserved3);
        }
        if (this.field_reserved4 == null) {
            this.field_reserved4 = "";
        }
        if (this.f252650s) {
            contentValues.put("reserved4", this.field_reserved4);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGetSysCmdMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GetSysCmdMsgInfo ( ");
        ht4.e0 e0Var = f252630J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252632u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetSysCmdMsgInfo", "createTableSql %s", str2);
            i0Var.i("GetSysCmdMsgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GetSysCmdMsgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetSysCmdMsgInfo", "updateTableSql %s", str3);
            i0Var.i("GetSysCmdMsgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetSysCmdMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252630J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_originSvrId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252631t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252631t.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "originSvrId", Long.valueOf(this.field_originSvrId));
            oy0.f.b(jSONObject, "newMsgId", Long.valueOf(this.field_newMsgId));
            oy0.f.b(jSONObject, "fromUserName", this.field_fromUserName);
            oy0.f.b(jSONObject, "toUserName", this.field_toUserName);
            oy0.f.b(jSONObject, "createTime", Long.valueOf(this.field_createTime));
            oy0.f.b(jSONObject, "content", this.field_content);
            oy0.f.b(jSONObject, "msgSource", this.field_msgSource);
            oy0.f.b(jSONObject, "msgSeq", Integer.valueOf(this.field_msgSeq));
            oy0.f.b(jSONObject, "flag", Integer.valueOf(this.field_flag));
            oy0.f.b(jSONObject, "reserved1", Integer.valueOf(this.field_reserved1));
            oy0.f.b(jSONObject, "reserved2", Long.valueOf(this.field_reserved2));
            oy0.f.b(jSONObject, "reserved3", this.field_reserved3);
            oy0.f.b(jSONObject, "reserved4", this.field_reserved4);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("originSvrId")) {
            this.field_originSvrId = contentValues.getAsLong("originSvrId").longValue();
            if (z16) {
                this.f252638d = true;
            }
        }
        if (contentValues.containsKey("newMsgId")) {
            this.field_newMsgId = contentValues.getAsLong("newMsgId").longValue();
            if (z16) {
                this.f252639e = true;
            }
        }
        if (contentValues.containsKey("fromUserName")) {
            this.field_fromUserName = contentValues.getAsString("fromUserName");
            if (z16) {
                this.f252640f = true;
            }
        }
        if (contentValues.containsKey("toUserName")) {
            this.field_toUserName = contentValues.getAsString("toUserName");
            if (z16) {
                this.f252641g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f252642h = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f252643i = true;
            }
        }
        if (contentValues.containsKey("msgSource")) {
            this.field_msgSource = contentValues.getAsString("msgSource");
            if (z16) {
                this.f252644m = true;
            }
        }
        if (contentValues.containsKey("msgSeq")) {
            this.field_msgSeq = contentValues.getAsInteger("msgSeq").intValue();
            if (z16) {
                this.f252645n = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f252646o = true;
            }
        }
        if (contentValues.containsKey("reserved1")) {
            this.field_reserved1 = contentValues.getAsInteger("reserved1").intValue();
            if (z16) {
                this.f252647p = true;
            }
        }
        if (contentValues.containsKey("reserved2")) {
            this.field_reserved2 = contentValues.getAsLong("reserved2").longValue();
            if (z16) {
                this.f252648q = true;
            }
        }
        if (contentValues.containsKey("reserved3")) {
            this.field_reserved3 = contentValues.getAsString("reserved3");
            if (z16) {
                this.f252649r = true;
            }
        }
        if (contentValues.containsKey("reserved4")) {
            this.field_reserved4 = contentValues.getAsString("reserved4");
            if (z16) {
                this.f252650s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
