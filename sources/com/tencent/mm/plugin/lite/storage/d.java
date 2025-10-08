package com.tencent.mm.plugin.lite.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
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

/* loaded from: classes13.dex */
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
    public static final e0 f135595J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final i0 f135596t;

    /* renamed from: u */
    public static final String[] f135597u;

    /* renamed from: v */
    public static final int f135598v;

    /* renamed from: w */
    public static final int f135599w;

    /* renamed from: x */
    public static final int f135600x;

    /* renamed from: y */
    public static final int f135601y;

    /* renamed from: z */
    public static final int f135602z;
    public String field_appId;
    public String field_groupId;
    public int field_iLinkVersion;
    public long field_lastUseTime;
    public String field_md5;
    public String field_openOption;
    public String field_patchId;
    public String field_pkgPath;
    public String field_pkgType;
    public String field_signatureKey;
    public long field_updateTime;
    public String field_url;
    public String field_version;

    /* renamed from: d */
    public boolean f135603d = true;

    /* renamed from: e */
    public boolean f135604e = true;

    /* renamed from: f */
    public boolean f135605f = true;

    /* renamed from: g */
    public boolean f135606g = true;

    /* renamed from: h */
    public boolean f135607h = true;

    /* renamed from: i */
    public boolean f135608i = true;

    /* renamed from: m */
    public boolean f135609m = true;

    /* renamed from: n */
    public boolean f135610n = true;

    /* renamed from: o */
    public boolean f135611o = true;

    /* renamed from: p */
    public boolean f135612p = true;

    /* renamed from: q */
    public boolean f135613q = true;

    /* renamed from: r */
    public boolean f135614r = true;

    /* renamed from: s */
    public boolean f135615s = true;

    static {
        i0 i0Var = new i0("LiteAppInfo");
        f135596t = i0Var;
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
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f135597u = new String[0];
        f135598v = 93028124;
        f135599w = 293428218;
        f135600x = -1471139193;
        f135601y = -517880815;
        f135602z = -517738714;
        A = -791595133;
        B = -295931082;
        C = 351608024;
        D = 116079;
        E = 107902;
        F = 1736147326;
        G = 647263061;
        H = 230439775;
        I = 108705909;
        f135595J = initAutoDBInfo(d.class);
        K = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "groupId";
        e0Var.f264828d.put("groupId", "TEXT");
        e0Var.f264827c[2] = "signatureKey";
        e0Var.f264828d.put("signatureKey", "TEXT");
        e0Var.f264827c[3] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[4] = "pkgType";
        e0Var.f264828d.put("pkgType", "TEXT");
        e0Var.f264827c[5] = "patchId";
        e0Var.f264828d.put("patchId", "TEXT");
        e0Var.f264827c[6] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[7] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[8] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[9] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[10] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[11] = "iLinkVersion";
        e0Var.f264828d.put("iLinkVersion", "INTEGER");
        e0Var.f264827c[12] = "openOption";
        e0Var.f264828d.put("openOption", "TEXT");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  groupId TEXT,  signatureKey TEXT,  pkgPath TEXT,  pkgType TEXT,  patchId TEXT,  updateTime LONG,  version TEXT,  url TEXT,  md5 TEXT,  lastUseTime LONG,  iLinkVersion INTEGER,  openOption TEXT";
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
            if (f135598v == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f135603d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f135599w == iHashCode) {
                try {
                    this.field_groupId = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f135600x == iHashCode) {
                try {
                    this.field_signatureKey = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f135601y == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f135602z == iHashCode) {
                try {
                    this.field_pkgType = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_patchId = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_iLinkVersion = cursor.getInt(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_openOption = cursor.getString(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseLiteAppInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f135603d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f135604e) {
            contentValues.put("groupId", this.field_groupId);
        }
        if (this.f135605f) {
            contentValues.put("signatureKey", this.field_signatureKey);
        }
        if (this.f135606g) {
            contentValues.put("pkgPath", this.field_pkgPath);
        }
        if (this.f135607h) {
            contentValues.put("pkgType", this.field_pkgType);
        }
        if (this.f135608i) {
            contentValues.put("patchId", this.field_patchId);
        }
        if (this.f135609m) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f135610n) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
        }
        if (this.f135611o) {
            contentValues.put("url", this.field_url);
        }
        if (this.f135612p) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f135613q) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
        }
        if (this.f135614r) {
            contentValues.put("iLinkVersion", Integer.valueOf(this.field_iLinkVersion));
        }
        if (this.f135615s) {
            contentValues.put("openOption", this.field_openOption);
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
            m2.e("MicroMsg.SDK.BaseLiteAppInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiteAppInfo ( ");
        e0 e0Var = f135595J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f135597u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseLiteAppInfo", "createTableSql %s", str2);
            i0Var.i("LiteAppInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "LiteAppInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseLiteAppInfo", "updateTableSql %s", str3);
            i0Var.i("LiteAppInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseLiteAppInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f135595J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f135596t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f135596t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f135603d = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsString("groupId");
            if (z16) {
                this.f135604e = true;
            }
        }
        if (contentValues.containsKey("signatureKey")) {
            this.field_signatureKey = contentValues.getAsString("signatureKey");
            if (z16) {
                this.f135605f = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f135606g = true;
            }
        }
        if (contentValues.containsKey("pkgType")) {
            this.field_pkgType = contentValues.getAsString("pkgType");
            if (z16) {
                this.f135607h = true;
            }
        }
        if (contentValues.containsKey("patchId")) {
            this.field_patchId = contentValues.getAsString("patchId");
            if (z16) {
                this.f135608i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f135609m = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f135610n = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f135611o = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f135612p = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f135613q = true;
            }
        }
        if (contentValues.containsKey("iLinkVersion")) {
            this.field_iLinkVersion = contentValues.getAsInteger("iLinkVersion").intValue();
            if (z16) {
                this.f135614r = true;
            }
        }
        if (contentValues.containsKey("openOption")) {
            this.field_openOption = contentValues.getAsString("openOption");
            if (z16) {
                this.f135615s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
