package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ub extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p */
    public static final lt4.i0 f252954p;

    /* renamed from: q */
    public static final String[] f252955q;

    /* renamed from: r */
    public static final int f252956r;

    /* renamed from: s */
    public static final int f252957s;

    /* renamed from: t */
    public static final int f252958t;

    /* renamed from: u */
    public static final int f252959u;

    /* renamed from: v */
    public static final int f252960v;

    /* renamed from: w */
    public static final int f252961w;

    /* renamed from: x */
    public static final int f252962x;

    /* renamed from: y */
    public static final int f252963y;

    /* renamed from: z */
    public static final int f252964z;
    public int field_is_show;
    public int field_jump_type;
    public String field_logo_url;
    public String field_pref_desc;
    public String field_pref_key;
    public String field_pref_title;
    public String field_pref_url;
    public String field_tinyapp_path;
    public String field_tinyapp_username;

    /* renamed from: d */
    public boolean f252965d = true;

    /* renamed from: e */
    public boolean f252966e = true;

    /* renamed from: f */
    public boolean f252967f = true;

    /* renamed from: g */
    public boolean f252968g = true;

    /* renamed from: h */
    public boolean f252969h = true;

    /* renamed from: i */
    public boolean f252970i = true;

    /* renamed from: m */
    public boolean f252971m = true;

    /* renamed from: n */
    public boolean f252972n = true;

    /* renamed from: o */
    public boolean f252973o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletPrefInfo");
        f252954p = i0Var;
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
        f252955q = new String[0];
        f252956r = -1288853949;
        f252957s = -1629634244;
        f252958t = -1288843949;
        f252959u = 2082222322;
        f252960v = -1299975379;
        f252961w = 2027875547;
        f252962x = 685162667;
        f252963y = -1101010892;
        f252964z = -540204413;
        A = 108705909;
        B = initAutoDBInfo(ub.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "pref_key";
        e0Var.f264828d.put("pref_key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pref_key";
        e0Var.f264827c[1] = "pref_title";
        e0Var.f264828d.put("pref_title", "TEXT");
        e0Var.f264827c[2] = "pref_url";
        e0Var.f264828d.put("pref_url", "TEXT");
        e0Var.f264827c[3] = "is_show";
        e0Var.f264828d.put("is_show", "INTEGER default '1' ");
        e0Var.f264827c[4] = "pref_desc";
        e0Var.f264828d.put("pref_desc", "TEXT");
        e0Var.f264827c[5] = "logo_url";
        e0Var.f264828d.put("logo_url", "TEXT");
        e0Var.f264827c[6] = "jump_type";
        e0Var.f264828d.put("jump_type", "INTEGER");
        e0Var.f264827c[7] = "tinyapp_username";
        e0Var.f264828d.put("tinyapp_username", "TEXT");
        e0Var.f264827c[8] = "tinyapp_path";
        e0Var.f264828d.put("tinyapp_path", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " pref_key TEXT PRIMARY KEY ,  pref_title TEXT,  pref_url TEXT,  is_show INTEGER default '1' ,  pref_desc TEXT,  logo_url TEXT,  jump_type INTEGER,  tinyapp_username TEXT,  tinyapp_path TEXT";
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
            if (f252956r == iHashCode) {
                try {
                    this.field_pref_key = cursor.getString(i16);
                    this.f252965d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252957s == iHashCode) {
                try {
                    this.field_pref_title = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252958t == iHashCode) {
                try {
                    this.field_pref_url = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252959u == iHashCode) {
                try {
                    this.field_is_show = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252960v == iHashCode) {
                try {
                    this.field_pref_desc = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252961w == iHashCode) {
                try {
                    this.field_logo_url = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252962x == iHashCode) {
                try {
                    this.field_jump_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252963y == iHashCode) {
                try {
                    this.field_tinyapp_username = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252964z == iHashCode) {
                try {
                    this.field_tinyapp_path = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletPrefInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252965d) {
            contentValues.put("pref_key", this.field_pref_key);
        }
        if (this.f252966e) {
            contentValues.put("pref_title", this.field_pref_title);
        }
        if (this.f252967f) {
            contentValues.put("pref_url", this.field_pref_url);
        }
        if (this.f252968g) {
            contentValues.put("is_show", Integer.valueOf(this.field_is_show));
        }
        if (this.f252969h) {
            contentValues.put("pref_desc", this.field_pref_desc);
        }
        if (this.f252970i) {
            contentValues.put("logo_url", this.field_logo_url);
        }
        if (this.f252971m) {
            contentValues.put("jump_type", Integer.valueOf(this.field_jump_type));
        }
        if (this.f252972n) {
            contentValues.put("tinyapp_username", this.field_tinyapp_username);
        }
        if (this.f252973o) {
            contentValues.put("tinyapp_path", this.field_tinyapp_path);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletPrefInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletPrefInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252955q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletPrefInfo", "createTableSql %s", str2);
            i0Var.i("WalletPrefInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletPrefInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletPrefInfo", "updateTableSql %s", str3);
            i0Var.i("WalletPrefInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletPrefInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pref_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252954p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252954p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pref_key")) {
            this.field_pref_key = contentValues.getAsString("pref_key");
            if (z16) {
                this.f252965d = true;
            }
        }
        if (contentValues.containsKey("pref_title")) {
            this.field_pref_title = contentValues.getAsString("pref_title");
            if (z16) {
                this.f252966e = true;
            }
        }
        if (contentValues.containsKey("pref_url")) {
            this.field_pref_url = contentValues.getAsString("pref_url");
            if (z16) {
                this.f252967f = true;
            }
        }
        if (contentValues.containsKey("is_show")) {
            this.field_is_show = contentValues.getAsInteger("is_show").intValue();
            if (z16) {
                this.f252968g = true;
            }
        }
        if (contentValues.containsKey("pref_desc")) {
            this.field_pref_desc = contentValues.getAsString("pref_desc");
            if (z16) {
                this.f252969h = true;
            }
        }
        if (contentValues.containsKey("logo_url")) {
            this.field_logo_url = contentValues.getAsString("logo_url");
            if (z16) {
                this.f252970i = true;
            }
        }
        if (contentValues.containsKey("jump_type")) {
            this.field_jump_type = contentValues.getAsInteger("jump_type").intValue();
            if (z16) {
                this.f252971m = true;
            }
        }
        if (contentValues.containsKey("tinyapp_username")) {
            this.field_tinyapp_username = contentValues.getAsString("tinyapp_username");
            if (z16) {
                this.f252972n = true;
            }
        }
        if (contentValues.containsKey("tinyapp_path")) {
            this.field_tinyapp_path = contentValues.getAsString("tinyapp_path");
            if (z16) {
                this.f252973o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
