package cw4;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.i0;

/* loaded from: classes8.dex */
public class a extends f0 {
    public static final int A1;
    public static final e0 B1;
    public static final e C1;

    /* renamed from: J */
    public static final i0 f206620J;
    public static final String[] K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f206621l1;

    /* renamed from: p0 */
    public static final int f206622p0;

    /* renamed from: p1 */
    public static final int f206623p1;

    /* renamed from: q1 */
    public static final int f206624q1;

    /* renamed from: r1 */
    public static final int f206625r1;

    /* renamed from: s1 */
    public static final int f206626s1;

    /* renamed from: t1 */
    public static final int f206627t1;

    /* renamed from: u1 */
    public static final int f206628u1;

    /* renamed from: v1 */
    public static final int f206629v1;

    /* renamed from: w1 */
    public static final int f206630w1;

    /* renamed from: x0 */
    public static final int f206631x0;

    /* renamed from: x1 */
    public static final int f206632x1;

    /* renamed from: y0 */
    public static final int f206633y0;

    /* renamed from: y1 */
    public static final int f206634y1;

    /* renamed from: z1 */
    public static final int f206635z1;
    public int field_category;
    public long field_createTime;
    public byte[] field_encryptAad;
    public int field_encryptAlgo;
    public long field_encryptFileSize;
    public byte[] field_encryptIv;
    public byte[] field_encryptKey;
    public String field_encryptMd5;
    public byte[] field_encryptTag;
    public long field_expireTime;
    public long field_extId;
    public byte[] field_extInfo;
    public String field_fileKey;
    public String field_key;
    public String field_md5;
    public String field_name;
    public String field_path;
    public String field_postPath;
    public String field_projectId;
    public String field_signatureKey;
    public long field_size;
    public String field_specifiedExtInfo;
    public int field_storageType;
    public int field_type;
    public String field_uinMd5;
    public long field_updateTime;
    public String field_url;
    public int field_version;
    public String field_virtualPath;

    /* renamed from: d */
    public boolean f206636d = true;

    /* renamed from: e */
    public boolean f206637e = true;

    /* renamed from: f */
    public boolean f206638f = true;

    /* renamed from: g */
    public boolean f206639g = true;

    /* renamed from: h */
    public boolean f206640h = true;

    /* renamed from: i */
    public boolean f206641i = true;

    /* renamed from: m */
    public boolean f206642m = true;

    /* renamed from: n */
    public boolean f206643n = true;

    /* renamed from: o */
    public boolean f206644o = true;

    /* renamed from: p */
    public boolean f206645p = true;

    /* renamed from: q */
    public boolean f206646q = true;

    /* renamed from: r */
    public boolean f206647r = true;

    /* renamed from: s */
    public boolean f206648s = true;

    /* renamed from: t */
    public boolean f206649t = true;

    /* renamed from: u */
    public boolean f206650u = true;

    /* renamed from: v */
    public boolean f206651v = true;

    /* renamed from: w */
    public boolean f206652w = true;

    /* renamed from: x */
    public boolean f206653x = true;

    /* renamed from: y */
    public boolean f206654y = true;

    /* renamed from: z */
    public boolean f206655z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    static {
        i0 i0Var = new i0("UDRResource");
        f206620J = i0Var;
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
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        K = new String[0];
        L = 106079;
        M = -894832108;
        N = 3373707;
        P = 351608024;
        Q = 116079;
        R = 107902;
        S = 3530753;
        T = 3433509;
        U = 756883685;
        V = 50511102;
        W = 3575610;
        X = 1369213417;
        Y = -295931082;
        Z = 96964380;
        f206622p0 = -1471139193;
        f206631x0 = -855019709;
        f206633y0 = -834724724;
        f206621l1 = -1306498449;
        f206623p1 = -753205601;
        f206624q1 = -991790640;
        f206625r1 = -525561771;
        f206626s1 = -845032764;
        f206627t1 = 351839832;
        f206628u1 = 1910738210;
        f206629v1 = -1512659751;
        f206630w1 = -1512661574;
        f206632x1 = 1613772402;
        f206634y1 = -1512653067;
        f206635z1 = -1512671329;
        A1 = 108705909;
        B1 = initAutoDBInfo(a.class);
        C1 = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[29];
        String[] strArr = new String[30];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "projectId";
        e0Var.f264828d.put("projectId", "TEXT");
        e0Var.f264827c[2] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT");
        e0Var.f264827c[3] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[4] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[5] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[6] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[7] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[8] = "postPath";
        e0Var.f264828d.put("postPath", "TEXT");
        e0Var.f264827c[9] = "category";
        e0Var.f264828d.put("category", "INTEGER");
        e0Var.f264827c[10] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[11] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[12] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[13] = "extId";
        e0Var.f264828d.put("extId", "LONG");
        e0Var.f264827c[14] = "signatureKey";
        e0Var.f264828d.put("signatureKey", "TEXT");
        e0Var.f264827c[15] = "fileKey";
        e0Var.f264828d.put("fileKey", "TEXT");
        e0Var.f264827c[16] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG");
        e0Var.f264827c[17] = "extInfo";
        e0Var.f264828d.put("extInfo", "BLOB");
        e0Var.f264827c[18] = "specifiedExtInfo";
        e0Var.f264828d.put("specifiedExtInfo", "TEXT");
        e0Var.f264827c[19] = "virtualPath";
        e0Var.f264828d.put("virtualPath", "TEXT");
        e0Var.f264827c[20] = "storageType";
        e0Var.f264828d.put("storageType", "INTEGER");
        e0Var.f264827c[21] = "uinMd5";
        e0Var.f264828d.put("uinMd5", "TEXT");
        e0Var.f264827c[22] = "encryptAlgo";
        e0Var.f264828d.put("encryptAlgo", "INTEGER");
        e0Var.f264827c[23] = "encryptFileSize";
        e0Var.f264828d.put("encryptFileSize", "LONG");
        e0Var.f264827c[24] = "encryptMd5";
        e0Var.f264828d.put("encryptMd5", "TEXT");
        e0Var.f264827c[25] = "encryptKey";
        e0Var.f264828d.put("encryptKey", "BLOB");
        e0Var.f264827c[26] = "encryptIv";
        e0Var.f264828d.put("encryptIv", "BLOB");
        e0Var.f264827c[27] = "encryptTag";
        e0Var.f264828d.put("encryptTag", "BLOB");
        e0Var.f264827c[28] = "encryptAad";
        e0Var.f264828d.put("encryptAad", "BLOB");
        e0Var.f264827c[29] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  projectId TEXT,  name TEXT,  version INTEGER,  url TEXT,  md5 TEXT,  size LONG,  path TEXT,  postPath TEXT,  category INTEGER,  type INTEGER,  createTime LONG,  updateTime LONG,  extId LONG,  signatureKey TEXT,  fileKey TEXT,  expireTime LONG,  extInfo BLOB,  specifiedExtInfo TEXT,  virtualPath TEXT,  storageType INTEGER,  uinMd5 TEXT,  encryptAlgo INTEGER,  encryptFileSize LONG,  encryptMd5 TEXT,  encryptKey BLOB,  encryptIv BLOB,  encryptTag BLOB,  encryptAad BLOB";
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
            if (L == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f206636d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_projectId = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_name = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_postPath = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_category = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_extId = cursor.getLong(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (f206622p0 == iHashCode) {
                try {
                    this.field_signatureKey = cursor.getString(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (f206631x0 == iHashCode) {
                try {
                    this.field_fileKey = cursor.getString(i16);
                } catch (Throwable th21) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = z.f182616a;
                }
            } else if (f206633y0 == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th22) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = z.f182616a;
                }
            } else if (f206621l1 == iHashCode) {
                try {
                    this.field_extInfo = cursor.getBlob(i16);
                } catch (Throwable th23) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = z.f182616a;
                }
            } else if (f206623p1 == iHashCode) {
                try {
                    this.field_specifiedExtInfo = cursor.getString(i16);
                } catch (Throwable th24) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = z.f182616a;
                }
            } else if (f206624q1 == iHashCode) {
                try {
                    this.field_virtualPath = cursor.getString(i16);
                } catch (Throwable th25) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = z.f182616a;
                }
            } else if (f206625r1 == iHashCode) {
                try {
                    this.field_storageType = cursor.getInt(i16);
                } catch (Throwable th26) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = z.f182616a;
                }
            } else if (f206626s1 == iHashCode) {
                try {
                    this.field_uinMd5 = cursor.getString(i16);
                } catch (Throwable th27) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = z.f182616a;
                }
            } else if (f206627t1 == iHashCode) {
                try {
                    this.field_encryptAlgo = cursor.getInt(i16);
                } catch (Throwable th28) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = z.f182616a;
                }
            } else if (f206628u1 == iHashCode) {
                try {
                    this.field_encryptFileSize = cursor.getLong(i16);
                } catch (Throwable th29) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = z.f182616a;
                }
            } else if (f206629v1 == iHashCode) {
                try {
                    this.field_encryptMd5 = cursor.getString(i16);
                } catch (Throwable th30) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = z.f182616a;
                }
            } else if (f206630w1 == iHashCode) {
                try {
                    this.field_encryptKey = cursor.getBlob(i16);
                } catch (Throwable th31) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = z.f182616a;
                }
            } else if (f206632x1 == iHashCode) {
                try {
                    this.field_encryptIv = cursor.getBlob(i16);
                } catch (Throwable th32) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = z.f182616a;
                }
            } else if (f206634y1 == iHashCode) {
                try {
                    this.field_encryptTag = cursor.getBlob(i16);
                } catch (Throwable th33) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = z.f182616a;
                }
            } else if (f206635z1 == iHashCode) {
                try {
                    this.field_encryptAad = cursor.getBlob(i16);
                } catch (Throwable th34) {
                    m2.n("MicroMsg.SDK.BaseUDRResource", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = z.f182616a;
                }
            } else if (A1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f206636d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f206637e) {
            contentValues.put("projectId", this.field_projectId);
        }
        if (this.f206638f) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
        }
        if (this.f206639g) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f206640h) {
            contentValues.put("url", this.field_url);
        }
        if (this.f206641i) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f206642m) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f206643n) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f206644o) {
            contentValues.put("postPath", this.field_postPath);
        }
        if (this.f206645p) {
            contentValues.put("category", Integer.valueOf(this.field_category));
        }
        if (this.f206646q) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f206647r) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f206648s) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f206649t) {
            contentValues.put("extId", Long.valueOf(this.field_extId));
        }
        if (this.f206650u) {
            contentValues.put("signatureKey", this.field_signatureKey);
        }
        if (this.f206651v) {
            contentValues.put("fileKey", this.field_fileKey);
        }
        if (this.f206652w) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f206653x) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.f206654y) {
            contentValues.put("specifiedExtInfo", this.field_specifiedExtInfo);
        }
        if (this.f206655z) {
            contentValues.put("virtualPath", this.field_virtualPath);
        }
        if (this.A) {
            contentValues.put("storageType", Integer.valueOf(this.field_storageType));
        }
        if (this.B) {
            contentValues.put("uinMd5", this.field_uinMd5);
        }
        if (this.C) {
            contentValues.put("encryptAlgo", Integer.valueOf(this.field_encryptAlgo));
        }
        if (this.D) {
            contentValues.put("encryptFileSize", Long.valueOf(this.field_encryptFileSize));
        }
        if (this.E) {
            contentValues.put("encryptMd5", this.field_encryptMd5);
        }
        if (this.F) {
            contentValues.put("encryptKey", this.field_encryptKey);
        }
        if (this.G) {
            contentValues.put("encryptIv", this.field_encryptIv);
        }
        if (this.H) {
            contentValues.put("encryptTag", this.field_encryptTag);
        }
        if (this.I) {
            contentValues.put("encryptAad", this.field_encryptAad);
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
            m2.e("MicroMsg.SDK.BaseUDRResource", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS UDRResource ( ");
        e0 e0Var = B1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : K) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseUDRResource", "createTableSql %s", str2);
            i0Var.i("UDRResource", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "UDRResource", i0Var)) {
            m2.j("MicroMsg.SDK.BaseUDRResource", "updateTableSql %s", str3);
            i0Var.i("UDRResource", str3);
        }
        m2.j("MicroMsg.SDK.BaseUDRResource", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return B1;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return C1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f206620J;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f206620J.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f206636d = true;
            }
        }
        if (contentValues.containsKey("projectId")) {
            this.field_projectId = contentValues.getAsString("projectId");
            if (z16) {
                this.f206637e = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            this.field_name = contentValues.getAsString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (z16) {
                this.f206638f = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f206639g = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f206640h = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f206641i = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f206642m = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f206643n = true;
            }
        }
        if (contentValues.containsKey("postPath")) {
            this.field_postPath = contentValues.getAsString("postPath");
            if (z16) {
                this.f206644o = true;
            }
        }
        if (contentValues.containsKey("category")) {
            this.field_category = contentValues.getAsInteger("category").intValue();
            if (z16) {
                this.f206645p = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f206646q = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f206647r = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f206648s = true;
            }
        }
        if (contentValues.containsKey("extId")) {
            this.field_extId = contentValues.getAsLong("extId").longValue();
            if (z16) {
                this.f206649t = true;
            }
        }
        if (contentValues.containsKey("signatureKey")) {
            this.field_signatureKey = contentValues.getAsString("signatureKey");
            if (z16) {
                this.f206650u = true;
            }
        }
        if (contentValues.containsKey("fileKey")) {
            this.field_fileKey = contentValues.getAsString("fileKey");
            if (z16) {
                this.f206651v = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f206652w = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsByteArray("extInfo");
            if (z16) {
                this.f206653x = true;
            }
        }
        if (contentValues.containsKey("specifiedExtInfo")) {
            this.field_specifiedExtInfo = contentValues.getAsString("specifiedExtInfo");
            if (z16) {
                this.f206654y = true;
            }
        }
        if (contentValues.containsKey("virtualPath")) {
            this.field_virtualPath = contentValues.getAsString("virtualPath");
            if (z16) {
                this.f206655z = true;
            }
        }
        if (contentValues.containsKey("storageType")) {
            this.field_storageType = contentValues.getAsInteger("storageType").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("uinMd5")) {
            this.field_uinMd5 = contentValues.getAsString("uinMd5");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("encryptAlgo")) {
            this.field_encryptAlgo = contentValues.getAsInteger("encryptAlgo").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("encryptFileSize")) {
            this.field_encryptFileSize = contentValues.getAsLong("encryptFileSize").longValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("encryptMd5")) {
            this.field_encryptMd5 = contentValues.getAsString("encryptMd5");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("encryptKey")) {
            this.field_encryptKey = contentValues.getAsByteArray("encryptKey");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("encryptIv")) {
            this.field_encryptIv = contentValues.getAsByteArray("encryptIv");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("encryptTag")) {
            this.field_encryptTag = contentValues.getAsByteArray("encryptTag");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("encryptAad")) {
            this.field_encryptAad = contentValues.getAsByteArray("encryptAad");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
