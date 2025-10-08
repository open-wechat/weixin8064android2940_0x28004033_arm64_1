package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes9.dex */
public class d extends f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f236328J;
    public static final e0 K;
    public static final kt4.e L;

    /* renamed from: t */
    public static final i0 f236329t;

    /* renamed from: u */
    public static final lt4.a f236330u;

    /* renamed from: v */
    public static final String[] f236331v;

    /* renamed from: w */
    public static final int f236332w;

    /* renamed from: x */
    public static final int f236333x;

    /* renamed from: y */
    public static final int f236334y;

    /* renamed from: z */
    public static final int f236335z;
    public int field_Read;
    public int field_canChatting;
    public long field_card_key;
    public int field_createTime;
    public String field_encUsername;
    public String field_hash_username;
    public int field_modify_count;
    public long field_newMsgId;
    public String field_plain;
    public String field_session_id;
    public String field_source_id;
    public String field_status_id;
    public String field_tag;

    /* renamed from: d */
    public boolean f236336d = true;

    /* renamed from: e */
    public boolean f236337e = true;

    /* renamed from: f */
    public boolean f236338f = true;

    /* renamed from: g */
    public boolean f236339g = true;

    /* renamed from: h */
    public boolean f236340h = true;

    /* renamed from: i */
    public boolean f236341i = true;

    /* renamed from: m */
    public boolean f236342m = true;

    /* renamed from: n */
    public boolean f236343n = true;

    /* renamed from: o */
    public boolean f236344o = true;

    /* renamed from: p */
    public boolean f236345p = true;

    /* renamed from: q */
    public boolean f236346q = true;

    /* renamed from: r */
    public boolean f236347r = true;

    /* renamed from: s */
    public boolean f236348s = true;

    static {
        i0 i0Var = new i0("TextStatusGreetingItem");
        f236329t = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236330u = new lt4.a("createTime", "int", tableName, "");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236331v = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusGreetingItem_sessionId_index ON TextStatusGreetingItem(session_id)"};
        f236332w = 1360674492;
        f236333x = 1661853540;
        f236334y = -441759513;
        f236335z = 4455376;
        A = 114586;
        B = -1698410561;
        C = 859999798;
        D = 106748362;
        E = 1369213417;
        F = 2543030;
        G = -2070199160;
        H = 517749066;
        I = -7913296;
        f236328J = 108705909;
        K = initAutoDBInfo(d.class);
        L = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "newMsgId";
        e0Var.f264828d.put("newMsgId", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "newMsgId";
        e0Var.f264827c[1] = "session_id";
        e0Var.f264828d.put("session_id", "TEXT default '' ");
        e0Var.f264827c[2] = "hash_username";
        e0Var.f264828d.put("hash_username", "TEXT default '' ");
        e0Var.f264827c[3] = "encUsername";
        e0Var.f264828d.put("encUsername", "TEXT default '' ");
        e0Var.f264827c[4] = "tag";
        e0Var.f264828d.put("tag", "TEXT default '' ");
        e0Var.f264827c[5] = "source_id";
        e0Var.f264828d.put("source_id", "TEXT default '' ");
        e0Var.f264827c[6] = "canChatting";
        e0Var.f264828d.put("canChatting", "INTEGER default '0' ");
        e0Var.f264827c[7] = "plain";
        e0Var.f264828d.put("plain", "TEXT default '' ");
        e0Var.f264827c[8] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[9] = "Read";
        e0Var.f264828d.put("Read", "INTEGER default '0' ");
        e0Var.f264827c[10] = "status_id";
        e0Var.f264828d.put("status_id", "TEXT default '' ");
        e0Var.f264827c[11] = "modify_count";
        e0Var.f264828d.put("modify_count", "INTEGER default '0' ");
        e0Var.f264827c[12] = "card_key";
        e0Var.f264828d.put("card_key", "LONG default '0' ");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " newMsgId LONG default '0'  PRIMARY KEY ,  session_id TEXT default '' ,  hash_username TEXT default '' ,  encUsername TEXT default '' ,  tag TEXT default '' ,  source_id TEXT default '' ,  canChatting INTEGER default '0' ,  plain TEXT default '' ,  createTime INTEGER,  Read INTEGER default '0' ,  status_id TEXT default '' ,  modify_count INTEGER default '0' ,  card_key LONG default '0' ";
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
            if (f236332w == iHashCode) {
                try {
                    this.field_newMsgId = cursor.getLong(i16);
                    this.f236336d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236333x == iHashCode) {
                try {
                    this.field_session_id = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236334y == iHashCode) {
                try {
                    this.field_hash_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f236335z == iHashCode) {
                try {
                    this.field_encUsername = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_tag = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_source_id = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_canChatting = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_plain = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_Read = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_status_id = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_modify_count = cursor.getInt(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_card_key = cursor.getLong(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatusGreetingItem", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (f236328J == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f236336d) {
            contentValues.put("newMsgId", Long.valueOf(this.field_newMsgId));
        }
        if (this.field_session_id == null) {
            this.field_session_id = "";
        }
        if (this.f236337e) {
            contentValues.put("session_id", this.field_session_id);
        }
        if (this.field_hash_username == null) {
            this.field_hash_username = "";
        }
        if (this.f236338f) {
            contentValues.put("hash_username", this.field_hash_username);
        }
        if (this.field_encUsername == null) {
            this.field_encUsername = "";
        }
        if (this.f236339g) {
            contentValues.put("encUsername", this.field_encUsername);
        }
        if (this.field_tag == null) {
            this.field_tag = "";
        }
        if (this.f236340h) {
            contentValues.put("tag", this.field_tag);
        }
        if (this.field_source_id == null) {
            this.field_source_id = "";
        }
        if (this.f236341i) {
            contentValues.put("source_id", this.field_source_id);
        }
        if (this.f236342m) {
            contentValues.put("canChatting", Integer.valueOf(this.field_canChatting));
        }
        if (this.field_plain == null) {
            this.field_plain = "";
        }
        if (this.f236343n) {
            contentValues.put("plain", this.field_plain);
        }
        if (this.f236344o) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f236345p) {
            contentValues.put("Read", Integer.valueOf(this.field_Read));
        }
        if (this.field_status_id == null) {
            this.field_status_id = "";
        }
        if (this.f236346q) {
            contentValues.put("status_id", this.field_status_id);
        }
        if (this.f236347r) {
            contentValues.put("modify_count", Integer.valueOf(this.field_modify_count));
        }
        if (this.f236348s) {
            contentValues.put("card_key", Long.valueOf(this.field_card_key));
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
            m2.e("MicroMsg.SDK.BaseTextStatusGreetingItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusGreetingItem ( ");
        e0 e0Var = K;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236331v) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusGreetingItem", "createTableSql %s", str2);
            i0Var.i("TextStatusGreetingItem", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusGreetingItem", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusGreetingItem", "updateTableSql %s", str3);
            i0Var.i("TextStatusGreetingItem", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusGreetingItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return K;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return L;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_newMsgId);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236329t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236329t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("newMsgId")) {
            this.field_newMsgId = contentValues.getAsLong("newMsgId").longValue();
            if (z16) {
                this.f236336d = true;
            }
        }
        if (contentValues.containsKey("session_id")) {
            this.field_session_id = contentValues.getAsString("session_id");
            if (z16) {
                this.f236337e = true;
            }
        }
        if (contentValues.containsKey("hash_username")) {
            this.field_hash_username = contentValues.getAsString("hash_username");
            if (z16) {
                this.f236338f = true;
            }
        }
        if (contentValues.containsKey("encUsername")) {
            this.field_encUsername = contentValues.getAsString("encUsername");
            if (z16) {
                this.f236339g = true;
            }
        }
        if (contentValues.containsKey("tag")) {
            this.field_tag = contentValues.getAsString("tag");
            if (z16) {
                this.f236340h = true;
            }
        }
        if (contentValues.containsKey("source_id")) {
            this.field_source_id = contentValues.getAsString("source_id");
            if (z16) {
                this.f236341i = true;
            }
        }
        if (contentValues.containsKey("canChatting")) {
            this.field_canChatting = contentValues.getAsInteger("canChatting").intValue();
            if (z16) {
                this.f236342m = true;
            }
        }
        if (contentValues.containsKey("plain")) {
            this.field_plain = contentValues.getAsString("plain");
            if (z16) {
                this.f236343n = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f236344o = true;
            }
        }
        if (contentValues.containsKey("Read")) {
            this.field_Read = contentValues.getAsInteger("Read").intValue();
            if (z16) {
                this.f236345p = true;
            }
        }
        if (contentValues.containsKey("status_id")) {
            this.field_status_id = contentValues.getAsString("status_id");
            if (z16) {
                this.f236346q = true;
            }
        }
        if (contentValues.containsKey("modify_count")) {
            this.field_modify_count = contentValues.getAsInteger("modify_count").intValue();
            if (z16) {
                this.f236347r = true;
            }
        }
        if (contentValues.containsKey("card_key")) {
            this.field_card_key = contentValues.getAsLong("card_key").longValue();
            if (z16) {
                this.f236348s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
