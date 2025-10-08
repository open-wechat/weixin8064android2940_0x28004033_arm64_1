package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rc extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f252305o;

    /* renamed from: p */
    public static final String[] f252306p;

    /* renamed from: q */
    public static final int f252307q;

    /* renamed from: r */
    public static final int f252308r;

    /* renamed from: s */
    public static final int f252309s;

    /* renamed from: t */
    public static final int f252310t;

    /* renamed from: u */
    public static final int f252311u;

    /* renamed from: v */
    public static final int f252312v;

    /* renamed from: w */
    public static final int f252313w;

    /* renamed from: x */
    public static final int f252314x;

    /* renamed from: y */
    public static final int f252315y;

    /* renamed from: z */
    public static final ht4.e0 f252316z;
    public int field_btnState;
    public String field_content;
    public String field_contentColor;
    public int field_msgState;
    public int field_msgType;
    public int field_shareKeyHash;
    public int field_updatePeroid;
    public String field_weAppSourceUserName;

    /* renamed from: d */
    public boolean f252317d = true;

    /* renamed from: e */
    public boolean f252318e = true;

    /* renamed from: f */
    public boolean f252319f = true;

    /* renamed from: g */
    public boolean f252320g = true;

    /* renamed from: h */
    public boolean f252321h = true;

    /* renamed from: i */
    public boolean f252322i = true;

    /* renamed from: m */
    public boolean f252323m = true;

    /* renamed from: n */
    public boolean f252324n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaUpdateableMsg");
        f252305o = i0Var;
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
        f252306p = new String[0];
        f252307q = -1234040018;
        f252308r = 2097344405;
        f252309s = -1294486128;
        f252310t = 951530617;
        f252311u = 805826154;
        f252312v = -1039977034;
        f252313w = 1343750747;
        f252314x = 97443204;
        f252315y = 108705909;
        f252316z = initAutoDBInfo(rc.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "shareKeyHash";
        e0Var.f264828d.put("shareKeyHash", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "shareKeyHash";
        e0Var.f264827c[1] = "btnState";
        e0Var.f264828d.put("btnState", "INTEGER");
        e0Var.f264827c[2] = "msgState";
        e0Var.f264828d.put("msgState", "INTEGER");
        e0Var.f264827c[3] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[4] = "contentColor";
        e0Var.f264828d.put("contentColor", "TEXT");
        e0Var.f264827c[5] = "updatePeroid";
        e0Var.f264828d.put("updatePeroid", "INTEGER");
        e0Var.f264827c[6] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER");
        e0Var.f264827c[7] = "weAppSourceUserName";
        e0Var.f264828d.put("weAppSourceUserName", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " shareKeyHash INTEGER PRIMARY KEY ,  btnState INTEGER,  msgState INTEGER,  content TEXT,  contentColor TEXT,  updatePeroid INTEGER,  msgType INTEGER,  weAppSourceUserName TEXT";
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
            if (f252307q == iHashCode) {
                try {
                    this.field_shareKeyHash = cursor.getInt(i16);
                    this.f252317d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252308r == iHashCode) {
                try {
                    this.field_btnState = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252309s == iHashCode) {
                try {
                    this.field_msgState = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252310t == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252311u == iHashCode) {
                try {
                    this.field_contentColor = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252312v == iHashCode) {
                try {
                    this.field_updatePeroid = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252313w == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252314x == iHashCode) {
                try {
                    this.field_weAppSourceUserName = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaUpdateableMsg", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252315y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252317d) {
            contentValues.put("shareKeyHash", Integer.valueOf(this.field_shareKeyHash));
        }
        if (this.f252318e) {
            contentValues.put("btnState", Integer.valueOf(this.field_btnState));
        }
        if (this.f252319f) {
            contentValues.put("msgState", Integer.valueOf(this.field_msgState));
        }
        if (this.f252320g) {
            contentValues.put("content", this.field_content);
        }
        if (this.f252321h) {
            contentValues.put("contentColor", this.field_contentColor);
        }
        if (this.f252322i) {
            contentValues.put("updatePeroid", Integer.valueOf(this.field_updatePeroid));
        }
        if (this.f252323m) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f252324n) {
            contentValues.put("weAppSourceUserName", this.field_weAppSourceUserName);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaUpdateableMsg", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaUpdateableMsg ( ");
        ht4.e0 e0Var = f252316z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252306p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaUpdateableMsg", "createTableSql %s", str2);
            i0Var.i("WxaUpdateableMsg", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaUpdateableMsg", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaUpdateableMsg", "updateTableSql %s", str3);
            i0Var.i("WxaUpdateableMsg", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaUpdateableMsg", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252316z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_shareKeyHash);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252305o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252305o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("shareKeyHash")) {
            this.field_shareKeyHash = contentValues.getAsInteger("shareKeyHash").intValue();
            if (z16) {
                this.f252317d = true;
            }
        }
        if (contentValues.containsKey("btnState")) {
            this.field_btnState = contentValues.getAsInteger("btnState").intValue();
            if (z16) {
                this.f252318e = true;
            }
        }
        if (contentValues.containsKey("msgState")) {
            this.field_msgState = contentValues.getAsInteger("msgState").intValue();
            if (z16) {
                this.f252319f = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f252320g = true;
            }
        }
        if (contentValues.containsKey("contentColor")) {
            this.field_contentColor = contentValues.getAsString("contentColor");
            if (z16) {
                this.f252321h = true;
            }
        }
        if (contentValues.containsKey("updatePeroid")) {
            this.field_updatePeroid = contentValues.getAsInteger("updatePeroid").intValue();
            if (z16) {
                this.f252322i = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f252323m = true;
            }
        }
        if (contentValues.containsKey("weAppSourceUserName")) {
            this.field_weAppSourceUserName = contentValues.getAsString("weAppSourceUserName");
            if (z16) {
                this.f252324n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
