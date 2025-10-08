package com.tencent.mm.plugin.lite.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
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
public class b extends f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final e0 F;
    public static final kt4.e G;

    /* renamed from: r */
    public static final i0 f135555r;

    /* renamed from: s */
    public static final String[] f135556s;

    /* renamed from: t */
    public static final int f135557t;

    /* renamed from: u */
    public static final int f135558u;

    /* renamed from: v */
    public static final int f135559v;

    /* renamed from: w */
    public static final int f135560w;

    /* renamed from: x */
    public static final int f135561x;

    /* renamed from: y */
    public static final int f135562y;

    /* renamed from: z */
    public static final int f135563z;
    public int field_iLinkVersion;
    public long field_lastUseTime;
    public String field_majorVersion;
    public String field_md5;
    public String field_patchId;
    public String field_pkgPath;
    public String field_pkgType;
    public String field_signatureKey;
    public long field_updateTime;
    public String field_url;
    public String field_version;

    /* renamed from: d */
    public boolean f135564d = true;

    /* renamed from: e */
    public boolean f135565e = true;

    /* renamed from: f */
    public boolean f135566f = true;

    /* renamed from: g */
    public boolean f135567g = true;

    /* renamed from: h */
    public boolean f135568h = true;

    /* renamed from: i */
    public boolean f135569i = true;

    /* renamed from: m */
    public boolean f135570m = true;

    /* renamed from: n */
    public boolean f135571n = true;

    /* renamed from: o */
    public boolean f135572o = true;

    /* renamed from: p */
    public boolean f135573p = true;

    /* renamed from: q */
    public boolean f135574q = true;

    static {
        i0 i0Var = new i0("LiteAppBaselibInfo");
        f135555r = i0Var;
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
        f135556s = new String[0];
        f135557t = -606876449;
        f135558u = -1471139193;
        f135559v = -517880815;
        f135560w = -517738714;
        f135561x = -791595133;
        f135562y = -295931082;
        f135563z = 116079;
        A = 107902;
        B = 1736147326;
        C = 647263061;
        D = 351608024;
        E = 108705909;
        F = initAutoDBInfo(b.class);
        G = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION;
        e0Var.f264828d.put(WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION, "TEXT PRIMARY KEY ");
        e0Var.f264826b = WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION;
        e0Var.f264827c[1] = "signatureKey";
        e0Var.f264828d.put("signatureKey", "TEXT");
        e0Var.f264827c[2] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[3] = "pkgType";
        e0Var.f264828d.put("pkgType", "TEXT");
        e0Var.f264827c[4] = "patchId";
        e0Var.f264828d.put("patchId", "TEXT");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[7] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[8] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[9] = "iLinkVersion";
        e0Var.f264828d.put("iLinkVersion", "INTEGER");
        e0Var.f264827c[10] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " majorVersion TEXT PRIMARY KEY ,  signatureKey TEXT,  pkgPath TEXT,  pkgType TEXT,  patchId TEXT,  updateTime LONG,  url TEXT,  md5 TEXT,  lastUseTime LONG,  iLinkVersion INTEGER,  version TEXT";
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
            if (f135557t == iHashCode) {
                try {
                    this.field_majorVersion = cursor.getString(i16);
                    this.f135564d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f135558u == iHashCode) {
                try {
                    this.field_signatureKey = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f135559v == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f135560w == iHashCode) {
                try {
                    this.field_pkgType = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f135561x == iHashCode) {
                try {
                    this.field_patchId = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f135562y == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f135563z == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_iLinkVersion = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseLiteAppBaselibInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f135564d) {
            contentValues.put(WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION, this.field_majorVersion);
        }
        if (this.f135565e) {
            contentValues.put("signatureKey", this.field_signatureKey);
        }
        if (this.f135566f) {
            contentValues.put("pkgPath", this.field_pkgPath);
        }
        if (this.f135567g) {
            contentValues.put("pkgType", this.field_pkgType);
        }
        if (this.f135568h) {
            contentValues.put("patchId", this.field_patchId);
        }
        if (this.f135569i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f135570m) {
            contentValues.put("url", this.field_url);
        }
        if (this.f135571n) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f135572o) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
        }
        if (this.f135573p) {
            contentValues.put("iLinkVersion", Integer.valueOf(this.field_iLinkVersion));
        }
        if (this.f135574q) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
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
            m2.e("MicroMsg.SDK.BaseLiteAppBaselibInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiteAppBaselibInfo ( ");
        e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f135556s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseLiteAppBaselibInfo", "createTableSql %s", str2);
            i0Var.i("LiteAppBaselibInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "LiteAppBaselibInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseLiteAppBaselibInfo", "updateTableSql %s", str3);
            i0Var.i("LiteAppBaselibInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseLiteAppBaselibInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_majorVersion;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f135555r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f135555r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION)) {
            this.field_majorVersion = contentValues.getAsString(WxaLiteAppBaselibInfo.KEY_MAJOR_VERSION);
            if (z16) {
                this.f135564d = true;
            }
        }
        if (contentValues.containsKey("signatureKey")) {
            this.field_signatureKey = contentValues.getAsString("signatureKey");
            if (z16) {
                this.f135565e = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f135566f = true;
            }
        }
        if (contentValues.containsKey("pkgType")) {
            this.field_pkgType = contentValues.getAsString("pkgType");
            if (z16) {
                this.f135567g = true;
            }
        }
        if (contentValues.containsKey("patchId")) {
            this.field_patchId = contentValues.getAsString("patchId");
            if (z16) {
                this.f135568h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f135569i = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f135570m = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f135571n = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f135572o = true;
            }
        }
        if (contentValues.containsKey("iLinkVersion")) {
            this.field_iLinkVersion = contentValues.getAsInteger("iLinkVersion").intValue();
            if (z16) {
                this.f135573p = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f135574q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
