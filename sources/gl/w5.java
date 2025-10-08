package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: p */
    public static final lt4.i0 f253308p;

    /* renamed from: q */
    public static final lt4.a f253309q;

    /* renamed from: r */
    public static final lt4.a f253310r;

    /* renamed from: s */
    public static final lt4.a f253311s;

    /* renamed from: t */
    public static final lt4.a f253312t;

    /* renamed from: u */
    public static final String[] f253313u;

    /* renamed from: v */
    public static final int f253314v;

    /* renamed from: w */
    public static final int f253315w;

    /* renamed from: x */
    public static final int f253316x;

    /* renamed from: y */
    public static final int f253317y;

    /* renamed from: z */
    public static final int f253318z;
    public int field_active;
    public String field_content;
    public String field_creator;
    public long field_firstMsgId;
    public String field_key;
    public long field_lastActiveTime;
    public long field_msgSvrId;
    public int field_num;
    public String field_username;

    /* renamed from: d */
    public boolean f253319d = true;

    /* renamed from: e */
    public boolean f253320e = true;

    /* renamed from: f */
    public boolean f253321f = true;

    /* renamed from: g */
    public boolean f253322g = true;

    /* renamed from: h */
    public boolean f253323h = true;

    /* renamed from: i */
    public boolean f253324i = true;

    /* renamed from: m */
    public boolean f253325m = true;

    /* renamed from: n */
    public boolean f253326n = true;

    /* renamed from: o */
    public boolean f253327o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GroupSolitatire");
        f253308p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253309q = new lt4.a(d4.COL_USERNAME, "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253310r = new lt4.a("creator", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253311s = new lt4.a("active", "int", tableName, "");
        f253312t = new lt4.a("lastActiveTime", "long", tableName, "");
        f253313u = new String[0];
        f253314v = -265713450;
        f253315w = 106079;
        f253316x = 951530617;
        f253317y = 1028554796;
        f253318z = 109446;
        A = -177455188;
        B = -1294411543;
        C = -1422950650;
        D = -2041905623;
        E = 108705909;
        F = initAutoDBInfo(w5.class);
        G = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[1] = "key";
        e0Var.f264828d.put("key", "TEXT");
        e0Var.f264827c[2] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[3] = "creator";
        e0Var.f264828d.put("creator", "TEXT");
        e0Var.f264827c[4] = "num";
        e0Var.f264828d.put("num", "INTEGER");
        e0Var.f264827c[5] = "firstMsgId";
        e0Var.f264828d.put("firstMsgId", "LONG");
        e0Var.f264827c[6] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[7] = "active";
        e0Var.f264828d.put("active", "INTEGER default '-1' ");
        e0Var.f264827c[8] = "lastActiveTime";
        e0Var.f264828d.put("lastActiveTime", "LONG");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " username TEXT,  key TEXT,  content TEXT,  creator TEXT,  num INTEGER,  firstMsgId LONG,  msgSvrId LONG,  active INTEGER default '-1' ,  lastActiveTime LONG";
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
            if (f253314v == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253315w == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253316x == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253317y == iHashCode) {
                try {
                    this.field_creator = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253318z == iHashCode) {
                try {
                    this.field_num = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_firstMsgId = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_active = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_lastActiveTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupSolitatire", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f253319d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253320e) {
            contentValues.put("key", this.field_key);
        }
        if (this.f253321f) {
            contentValues.put("content", this.field_content);
        }
        if (this.f253322g) {
            contentValues.put("creator", this.field_creator);
        }
        if (this.f253323h) {
            contentValues.put("num", Integer.valueOf(this.field_num));
        }
        if (this.f253324i) {
            contentValues.put("firstMsgId", Long.valueOf(this.field_firstMsgId));
        }
        if (this.f253325m) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f253326n) {
            contentValues.put("active", Integer.valueOf(this.field_active));
        }
        if (this.f253327o) {
            contentValues.put("lastActiveTime", Long.valueOf(this.field_lastActiveTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGroupSolitatire", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GroupSolitatire ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253313u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupSolitatire", "createTableSql %s", str2);
            i0Var.i("GroupSolitatire", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GroupSolitatire", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupSolitatire", "updateTableSql %s", str3);
            i0Var.i("GroupSolitatire", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupSolitatire", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return f253308p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253308p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253319d = true;
            }
        }
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f253320e = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f253321f = true;
            }
        }
        if (contentValues.containsKey("creator")) {
            this.field_creator = contentValues.getAsString("creator");
            if (z16) {
                this.f253322g = true;
            }
        }
        if (contentValues.containsKey("num")) {
            this.field_num = contentValues.getAsInteger("num").intValue();
            if (z16) {
                this.f253323h = true;
            }
        }
        if (contentValues.containsKey("firstMsgId")) {
            this.field_firstMsgId = contentValues.getAsLong("firstMsgId").longValue();
            if (z16) {
                this.f253324i = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f253325m = true;
            }
        }
        if (contentValues.containsKey("active")) {
            this.field_active = contentValues.getAsInteger("active").intValue();
            if (z16) {
                this.f253326n = true;
            }
        }
        if (contentValues.containsKey("lastActiveTime")) {
            this.field_lastActiveTime = contentValues.getAsLong("lastActiveTime").longValue();
            if (z16) {
                this.f253327o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
