package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class b3 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: p */
    public static final lt4.i0 f248429p;

    /* renamed from: q */
    public static final lt4.a f248430q;

    /* renamed from: r */
    public static final lt4.a f248431r;

    /* renamed from: s */
    public static final lt4.a f248432s;

    /* renamed from: t */
    public static final lt4.a f248433t;

    /* renamed from: u */
    public static final String[] f248434u;

    /* renamed from: v */
    public static final int f248435v;

    /* renamed from: w */
    public static final int f248436w;

    /* renamed from: x */
    public static final int f248437x;

    /* renamed from: y */
    public static final int f248438y;

    /* renamed from: z */
    public static final int f248439z;
    public String field_chatroomName;
    public long field_createTime;
    public String field_encryptTalker;
    public int field_isContactDeleted;
    public int field_isSend;
    public String field_msgContent;
    public long field_svrId;
    public String field_talker;
    public int field_type;

    /* renamed from: d */
    public boolean f248440d = true;

    /* renamed from: e */
    public boolean f248441e = true;

    /* renamed from: f */
    public boolean f248442f = true;

    /* renamed from: g */
    public boolean f248443g = true;

    /* renamed from: h */
    public boolean f248444h = true;

    /* renamed from: i */
    public boolean f248445i = true;

    /* renamed from: m */
    public boolean f248446m = true;

    /* renamed from: n */
    public boolean f248447n = true;

    /* renamed from: o */
    public boolean f248448o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("fmessage_msginfo");
        f248429p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248430q = new lt4.a("talker", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248431r = new lt4.a("type", "int", tableName, "");
        f248432s = new lt4.a("createTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248433t = new lt4.a("isContactDeleted", "int", tableName, "");
        f248434u = new String[0];
        f248435v = 93053368;
        f248436w = -1180128302;
        f248437x = -881080743;
        f248438y = -650394338;
        f248439z = 109832170;
        A = 3575610;
        B = 1369213417;
        C = 723141982;
        D = -399751261;
        E = 108705909;
        F = initAutoDBInfo(b3.class);
        G = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "msgContent";
        e0Var.f264828d.put("msgContent", "TEXT default '' ");
        e0Var.f264827c[1] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER default '0' ");
        e0Var.f264827c[2] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[3] = "encryptTalker";
        e0Var.f264828d.put("encryptTalker", "TEXT default '' ");
        e0Var.f264827c[4] = "svrId";
        e0Var.f264828d.put("svrId", "LONG default '0' ");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[6] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[7] = "chatroomName";
        e0Var.f264828d.put("chatroomName", "TEXT default '' ");
        e0Var.f264827c[8] = "isContactDeleted";
        e0Var.f264828d.put("isContactDeleted", "INTEGER default '0' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " msgContent TEXT default '' ,  isSend INTEGER default '0' ,  talker TEXT default '' ,  encryptTalker TEXT default '' ,  svrId LONG default '0' ,  type INTEGER default '0' ,  createTime LONG default '0' ,  chatroomName TEXT default '' ,  isContactDeleted INTEGER default '0' ";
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
            if (f248435v == iHashCode) {
                try {
                    this.field_msgContent = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248436w == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248437x == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248438y == iHashCode) {
                try {
                    this.field_encryptTalker = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248439z == iHashCode) {
                try {
                    this.field_svrId = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_chatroomName = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_isContactDeleted = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFMessageMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_msgContent == null) {
            this.field_msgContent = "";
        }
        if (this.f248440d) {
            contentValues.put("msgContent", this.field_msgContent);
        }
        if (this.f248441e) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f248442f) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_encryptTalker == null) {
            this.field_encryptTalker = "";
        }
        if (this.f248443g) {
            contentValues.put("encryptTalker", this.field_encryptTalker);
        }
        if (this.f248444h) {
            contentValues.put("svrId", Long.valueOf(this.field_svrId));
        }
        if (this.f248445i) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248446m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.field_chatroomName == null) {
            this.field_chatroomName = "";
        }
        if (this.f248447n) {
            contentValues.put("chatroomName", this.field_chatroomName);
        }
        if (this.f248448o) {
            contentValues.put("isContactDeleted", Integer.valueOf(this.field_isContactDeleted));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFMessageMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS fmessage_msginfo ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248434u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageMsgInfo", "createTableSql %s", str2);
            i0Var.i("fmessage_msginfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "fmessage_msginfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageMsgInfo", "updateTableSql %s", str3);
            i0Var.i("fmessage_msginfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFMessageMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248429p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248429p.f300486a;
    }

    @Override // ht4.f0
    /* renamed from: y0 */
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "msgContent", this.field_msgContent);
            oy0.f.b(jSONObject, "isSend", Integer.valueOf(this.field_isSend));
            oy0.f.b(jSONObject, "talker", this.field_talker);
            oy0.f.b(jSONObject, "encryptTalker", this.field_encryptTalker);
            oy0.f.b(jSONObject, "svrId", Long.valueOf(this.field_svrId));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "createTime", Long.valueOf(this.field_createTime));
            oy0.f.b(jSONObject, "chatroomName", this.field_chatroomName);
            oy0.f.b(jSONObject, "isContactDeleted", Integer.valueOf(this.field_isContactDeleted));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgContent")) {
            this.field_msgContent = contentValues.getAsString("msgContent");
            if (z16) {
                this.f248440d = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f248441e = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f248442f = true;
            }
        }
        if (contentValues.containsKey("encryptTalker")) {
            this.field_encryptTalker = contentValues.getAsString("encryptTalker");
            if (z16) {
                this.f248443g = true;
            }
        }
        if (contentValues.containsKey("svrId")) {
            this.field_svrId = contentValues.getAsLong("svrId").longValue();
            if (z16) {
                this.f248444h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248445i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248446m = true;
            }
        }
        if (contentValues.containsKey("chatroomName")) {
            this.field_chatroomName = contentValues.getAsString("chatroomName");
            if (z16) {
                this.f248447n = true;
            }
        }
        if (contentValues.containsKey("isContactDeleted")) {
            this.field_isContactDeleted = contentValues.getAsInteger("isContactDeleted").intValue();
            if (z16) {
                this.f248448o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
