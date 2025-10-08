package com.tencent.mm.plugin.lite.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes9.dex */
public class c extends f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final i0 f135575o;

    /* renamed from: p */
    public static final String[] f135576p;

    /* renamed from: q */
    public static final int f135577q;

    /* renamed from: r */
    public static final int f135578r;

    /* renamed from: s */
    public static final int f135579s;

    /* renamed from: t */
    public static final int f135580t;

    /* renamed from: u */
    public static final int f135581u;

    /* renamed from: v */
    public static final int f135582v;

    /* renamed from: w */
    public static final int f135583w;

    /* renamed from: x */
    public static final int f135584x;

    /* renamed from: y */
    public static final int f135585y;

    /* renamed from: z */
    public static final e0 f135586z;
    public String field_appId;
    public String field_configJson;
    public String field_dynamicConfigPath;
    public int field_iLinkVersion;
    public String field_md5;
    public String field_packageConfigPath;
    public String field_signatureKey;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f135587d = true;

    /* renamed from: e */
    public boolean f135588e = true;

    /* renamed from: f */
    public boolean f135589f = true;

    /* renamed from: g */
    public boolean f135590g = true;

    /* renamed from: h */
    public boolean f135591h = true;

    /* renamed from: i */
    public boolean f135592i = true;

    /* renamed from: m */
    public boolean f135593m = true;

    /* renamed from: n */
    public boolean f135594n = true;

    static {
        i0 i0Var = new i0(LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO);
        f135575o = i0Var;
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
        f135576p = new String[0];
        f135577q = 93028124;
        f135578r = -1471139193;
        f135579s = -925050003;
        f135580t = -295931082;
        f135581u = 107902;
        f135582v = 1142236198;
        f135583w = 647263061;
        f135584x = 831222602;
        f135585y = 108705909;
        f135586z = initAutoDBInfo(c.class);
        A = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "signatureKey";
        e0Var.f264828d.put("signatureKey", "TEXT");
        e0Var.f264827c[2] = "packageConfigPath";
        e0Var.f264828d.put("packageConfigPath", "TEXT");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[4] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[5] = "dynamicConfigPath";
        e0Var.f264828d.put("dynamicConfigPath", "TEXT");
        e0Var.f264827c[6] = "iLinkVersion";
        e0Var.f264828d.put("iLinkVersion", "INTEGER");
        e0Var.f264827c[7] = "configJson";
        e0Var.f264828d.put("configJson", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  signatureKey TEXT,  packageConfigPath TEXT,  updateTime LONG,  md5 TEXT,  dynamicConfigPath TEXT,  iLinkVersion INTEGER,  configJson TEXT";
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
            if (f135577q == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f135587d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f135578r == iHashCode) {
                try {
                    this.field_signatureKey = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f135579s == iHashCode) {
                try {
                    this.field_packageConfigPath = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f135580t == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f135581u == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f135582v == iHashCode) {
                try {
                    this.field_dynamicConfigPath = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f135583w == iHashCode) {
                try {
                    this.field_iLinkVersion = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (f135584x == iHashCode) {
                try {
                    this.field_configJson = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseLiteAppConfigInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (f135585y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f135587d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f135588e) {
            contentValues.put("signatureKey", this.field_signatureKey);
        }
        if (this.f135589f) {
            contentValues.put("packageConfigPath", this.field_packageConfigPath);
        }
        if (this.f135590g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f135591h) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f135592i) {
            contentValues.put("dynamicConfigPath", this.field_dynamicConfigPath);
        }
        if (this.f135593m) {
            contentValues.put("iLinkVersion", Integer.valueOf(this.field_iLinkVersion));
        }
        if (this.f135594n) {
            contentValues.put("configJson", this.field_configJson);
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
            m2.e("MicroMsg.SDK.BaseLiteAppConfigInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiteAppConfigInfo ( ");
        e0 e0Var = f135586z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f135576p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseLiteAppConfigInfo", "createTableSql %s", str2);
            i0Var.i(LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, i0Var)) {
            m2.j("MicroMsg.SDK.BaseLiteAppConfigInfo", "updateTableSql %s", str3);
            i0Var.i(LiteAppConfigMgr.KEY_LITE_APP_CONFIG_INFO, str3);
        }
        m2.j("MicroMsg.SDK.BaseLiteAppConfigInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f135586z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f135575o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f135575o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f135587d = true;
            }
        }
        if (contentValues.containsKey("signatureKey")) {
            this.field_signatureKey = contentValues.getAsString("signatureKey");
            if (z16) {
                this.f135588e = true;
            }
        }
        if (contentValues.containsKey("packageConfigPath")) {
            this.field_packageConfigPath = contentValues.getAsString("packageConfigPath");
            if (z16) {
                this.f135589f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f135590g = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f135591h = true;
            }
        }
        if (contentValues.containsKey("dynamicConfigPath")) {
            this.field_dynamicConfigPath = contentValues.getAsString("dynamicConfigPath");
            if (z16) {
                this.f135592i = true;
            }
        }
        if (contentValues.containsKey("iLinkVersion")) {
            this.field_iLinkVersion = contentValues.getAsInteger("iLinkVersion").intValue();
            if (z16) {
                this.f135593m = true;
            }
        }
        if (contentValues.containsKey("configJson")) {
            this.field_configJson = contentValues.getAsString("configJson");
            if (z16) {
                this.f135594n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
