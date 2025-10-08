package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l7 extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f250783o;

    /* renamed from: p */
    public static final String[] f250784p;

    /* renamed from: q */
    public static final int f250785q;

    /* renamed from: r */
    public static final int f250786r;

    /* renamed from: s */
    public static final int f250787s;

    /* renamed from: t */
    public static final int f250788t;

    /* renamed from: u */
    public static final int f250789u;

    /* renamed from: v */
    public static final int f250790v;

    /* renamed from: w */
    public static final int f250791w;

    /* renamed from: x */
    public static final int f250792x;

    /* renamed from: y */
    public static final int f250793y;

    /* renamed from: z */
    public static final ht4.e0 f250794z;
    public String field_appid;
    public int field_expire_duration;
    public boolean field_hasLiteConf;
    public String field_path;
    public int field_refresh_duration;
    public long field_updateTime;
    public String field_url;
    public String field_wepkg_id;

    /* renamed from: d */
    public boolean f250795d = true;

    /* renamed from: e */
    public boolean f250796e = true;

    /* renamed from: f */
    public boolean f250797f = true;

    /* renamed from: g */
    public boolean f250798g = true;

    /* renamed from: h */
    public boolean f250799h = true;

    /* renamed from: i */
    public boolean f250800i = true;

    /* renamed from: m */
    public boolean f250801m = true;

    /* renamed from: n */
    public boolean f250802n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LocalLiteAppConf");
        f250783o = i0Var;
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
        f250784p = new String[0];
        f250785q = 116079;
        f250786r = 93029116;
        f250787s = 3433509;
        f250788t = 305255604;
        f250789u = -745606536;
        f250790v = -306964292;
        f250791w = -295931082;
        f250792x = -60585556;
        f250793y = 108705909;
        f250794z = initAutoDBInfo(l7.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "url";
        e0Var.f264828d.put("url", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "url";
        e0Var.f264827c[1] = "appid";
        e0Var.f264828d.put("appid", "TEXT");
        e0Var.f264827c[2] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[3] = "expire_duration";
        e0Var.f264828d.put("expire_duration", "INTEGER");
        e0Var.f264827c[4] = "refresh_duration";
        e0Var.f264828d.put("refresh_duration", "INTEGER");
        e0Var.f264827c[5] = "wepkg_id";
        e0Var.f264828d.put("wepkg_id", "TEXT");
        e0Var.f264827c[6] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[7] = "hasLiteConf";
        e0Var.f264828d.put("hasLiteConf", "INTEGER default 'false' ");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " url TEXT PRIMARY KEY ,  appid TEXT,  path TEXT,  expire_duration INTEGER,  refresh_duration INTEGER,  wepkg_id TEXT,  updateTime LONG,  hasLiteConf INTEGER default 'false' ";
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
            boolean z16 = true;
            if (f250785q == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                    this.f250795d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250786r == iHashCode) {
                try {
                    this.field_appid = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250787s == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250788t == iHashCode) {
                try {
                    this.field_expire_duration = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250789u == iHashCode) {
                try {
                    this.field_refresh_duration = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250790v == iHashCode) {
                try {
                    this.field_wepkg_id = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250791w == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250792x == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasLiteConf = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalLiteAppConf", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250793y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250795d) {
            contentValues.put("url", this.field_url);
        }
        if (this.f250796e) {
            contentValues.put("appid", this.field_appid);
        }
        if (this.f250797f) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f250798g) {
            contentValues.put("expire_duration", Integer.valueOf(this.field_expire_duration));
        }
        if (this.f250799h) {
            contentValues.put("refresh_duration", Integer.valueOf(this.field_refresh_duration));
        }
        if (this.f250800i) {
            contentValues.put("wepkg_id", this.field_wepkg_id);
        }
        if (this.f250801m) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f250802n) {
            if (this.field_hasLiteConf) {
                contentValues.put("hasLiteConf", (Integer) 1);
            } else {
                contentValues.put("hasLiteConf", (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLocalLiteAppConf", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LocalLiteAppConf ( ");
        ht4.e0 e0Var = f250794z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250784p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalLiteAppConf", "createTableSql %s", str2);
            i0Var.i("LocalLiteAppConf", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LocalLiteAppConf", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalLiteAppConf", "updateTableSql %s", str3);
            i0Var.i("LocalLiteAppConf", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalLiteAppConf", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250794z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_url;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250783o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250783o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f250795d = true;
            }
        }
        if (contentValues.containsKey("appid")) {
            this.field_appid = contentValues.getAsString("appid");
            if (z16) {
                this.f250796e = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f250797f = true;
            }
        }
        if (contentValues.containsKey("expire_duration")) {
            this.field_expire_duration = contentValues.getAsInteger("expire_duration").intValue();
            if (z16) {
                this.f250798g = true;
            }
        }
        if (contentValues.containsKey("refresh_duration")) {
            this.field_refresh_duration = contentValues.getAsInteger("refresh_duration").intValue();
            if (z16) {
                this.f250799h = true;
            }
        }
        if (contentValues.containsKey("wepkg_id")) {
            this.field_wepkg_id = contentValues.getAsString("wepkg_id");
            if (z16) {
                this.f250800i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250801m = true;
            }
        }
        if (contentValues.containsKey("hasLiteConf")) {
            this.field_hasLiteConf = contentValues.getAsInteger("hasLiteConf").intValue() != 0;
            if (z16) {
                this.f250802n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
