package oy2;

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
import kt4.e;
import lt4.i0;

/* loaded from: classes8.dex */
public class a extends f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final e0 H1;
    public static final e I1;
    public static final i0 M;
    public static final String[] N;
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

    /* renamed from: l1, reason: collision with root package name */
    public static final int f323107l1;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f323108p0;

    /* renamed from: p1, reason: collision with root package name */
    public static final int f323109p1;

    /* renamed from: q1, reason: collision with root package name */
    public static final int f323110q1;

    /* renamed from: r1, reason: collision with root package name */
    public static final int f323111r1;

    /* renamed from: s1, reason: collision with root package name */
    public static final int f323112s1;

    /* renamed from: t1, reason: collision with root package name */
    public static final int f323113t1;

    /* renamed from: u1, reason: collision with root package name */
    public static final int f323114u1;

    /* renamed from: v1, reason: collision with root package name */
    public static final int f323115v1;

    /* renamed from: w1, reason: collision with root package name */
    public static final int f323116w1;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f323117x0;

    /* renamed from: x1, reason: collision with root package name */
    public static final int f323118x1;

    /* renamed from: y0, reason: collision with root package name */
    public static final int f323119y0;

    /* renamed from: y1, reason: collision with root package name */
    public static final int f323120y1;

    /* renamed from: z1, reason: collision with root package name */
    public static final int f323121z1;
    public int field_baseVersion;
    public long field_createTime;
    public int field_diffAlgo;
    public byte[] field_diffEncryptAad;
    public int field_diffEncryptAlgo;
    public int field_diffEncryptFileSize;
    public byte[] field_diffEncryptIv;
    public byte[] field_diffEncryptKey;
    public String field_diffEncryptMd5;
    public byte[] field_diffEncryptTag;
    public String field_diffEncryptUrl;
    public String field_diffMd5;
    public int field_diffSize;
    public String field_diffUrl;
    public byte[] field_encryptAad;
    public int field_encryptAlgo;
    public int field_encryptFileSize;
    public byte[] field_encryptIv;
    public byte[] field_encryptKey;
    public String field_encryptMd5;
    public byte[] field_encryptTag;
    public String field_encryptUrl;
    public String field_md5;
    public String field_projectId;
    public long field_resourceExpireTime;
    public String field_resourceName;
    public int field_resourceRet;
    public int field_resourceSize;
    public int field_resourceStoreType;
    public int field_resourceType;
    public int field_resourceVersion;
    public String field_url;

    /* renamed from: d, reason: collision with root package name */
    public boolean f323123d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f323124e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f323125f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f323126g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f323127h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f323128i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f323129m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f323130n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f323131o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f323132p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f323133q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f323134r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f323135s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f323136t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f323137u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f323138v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f323139w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f323140x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f323141y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f323142z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public boolean f323122J = true;
    public boolean K = true;
    public boolean L = true;

    static {
        i0 i0Var = new i0("ILinkResourceInfo");
        M = i0Var;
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
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        N = new String[0];
        P = -894832108;
        Q = -384566343;
        R = 986572010;
        S = -384409297;
        T = 107902;
        U = 116079;
        V = 1369213417;
        W = -1641901881;
        X = -97603592;
        Y = -97069658;
        Z = 1659430713;
        f323108p0 = 1659438890;
        f323117x0 = 1234524595;
        f323119y0 = -384364440;
        f323107l1 = 341410618;
        f323109p1 = 2007019341;
        f323110q1 = 1326185747;
        f323111r1 = 816254557;
        f323112s1 = -1896871234;
        f323113t1 = -1896863057;
        f323114u1 = -1896873057;
        f323115v1 = -753926163;
        f323116w1 = -1896864550;
        f323118x1 = -1896882812;
        f323120y1 = 351839832;
        f323121z1 = 1910738210;
        A1 = -1512659751;
        B1 = -1512651574;
        C1 = -1512661574;
        D1 = 1613772402;
        E1 = -1512653067;
        F1 = -1512671329;
        G1 = 108705909;
        H1 = initAutoDBInfo(a.class);
        I1 = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[32];
        String[] strArr = new String[33];
        e0Var.f264827c = strArr;
        strArr[0] = "projectId";
        e0Var.f264828d.put("projectId", "TEXT");
        e0Var.f264827c[1] = "resourceName";
        e0Var.f264828d.put("resourceName", "TEXT");
        e0Var.f264827c[2] = "resourceVersion";
        e0Var.f264828d.put("resourceVersion", "INTEGER");
        e0Var.f264827c[3] = "resourceSize";
        e0Var.f264828d.put("resourceSize", "INTEGER");
        e0Var.f264827c[4] = "md5";
        e0Var.f264828d.put("md5", "TEXT default '' ");
        e0Var.f264827c[5] = "url";
        e0Var.f264828d.put("url", "TEXT default '' ");
        e0Var.f264827c[6] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[7] = "baseVersion";
        e0Var.f264828d.put("baseVersion", "INTEGER");
        e0Var.f264827c[8] = "diffAlgo";
        e0Var.f264828d.put("diffAlgo", "INTEGER");
        e0Var.f264827c[9] = "diffSize";
        e0Var.f264828d.put("diffSize", "INTEGER");
        e0Var.f264827c[10] = "diffMd5";
        e0Var.f264828d.put("diffMd5", "TEXT default '' ");
        e0Var.f264827c[11] = "diffUrl";
        e0Var.f264828d.put("diffUrl", "TEXT default '' ");
        e0Var.f264827c[12] = "resourceRet";
        e0Var.f264828d.put("resourceRet", "INTEGER");
        e0Var.f264827c[13] = "resourceType";
        e0Var.f264828d.put("resourceType", "INTEGER");
        e0Var.f264827c[14] = "resourceExpireTime";
        e0Var.f264828d.put("resourceExpireTime", "LONG");
        e0Var.f264827c[15] = "resourceStoreType";
        e0Var.f264828d.put("resourceStoreType", "INTEGER");
        e0Var.f264827c[16] = "diffEncryptAlgo";
        e0Var.f264828d.put("diffEncryptAlgo", "INTEGER");
        e0Var.f264827c[17] = "diffEncryptFileSize";
        e0Var.f264828d.put("diffEncryptFileSize", "INTEGER");
        e0Var.f264827c[18] = "diffEncryptMd5";
        e0Var.f264828d.put("diffEncryptMd5", "TEXT default '' ");
        e0Var.f264827c[19] = "diffEncryptUrl";
        e0Var.f264828d.put("diffEncryptUrl", "TEXT default '' ");
        e0Var.f264827c[20] = "diffEncryptKey";
        e0Var.f264828d.put("diffEncryptKey", "BLOB");
        e0Var.f264827c[21] = "diffEncryptIv";
        e0Var.f264828d.put("diffEncryptIv", "BLOB");
        e0Var.f264827c[22] = "diffEncryptTag";
        e0Var.f264828d.put("diffEncryptTag", "BLOB");
        e0Var.f264827c[23] = "diffEncryptAad";
        e0Var.f264828d.put("diffEncryptAad", "BLOB");
        e0Var.f264827c[24] = "encryptAlgo";
        e0Var.f264828d.put("encryptAlgo", "INTEGER");
        e0Var.f264827c[25] = "encryptFileSize";
        e0Var.f264828d.put("encryptFileSize", "INTEGER");
        e0Var.f264827c[26] = "encryptMd5";
        e0Var.f264828d.put("encryptMd5", "TEXT default '' ");
        e0Var.f264827c[27] = "encryptUrl";
        e0Var.f264828d.put("encryptUrl", "TEXT default '' ");
        e0Var.f264827c[28] = "encryptKey";
        e0Var.f264828d.put("encryptKey", "BLOB");
        e0Var.f264827c[29] = "encryptIv";
        e0Var.f264828d.put("encryptIv", "BLOB");
        e0Var.f264827c[30] = "encryptTag";
        e0Var.f264828d.put("encryptTag", "BLOB");
        e0Var.f264827c[31] = "encryptAad";
        e0Var.f264828d.put("encryptAad", "BLOB");
        e0Var.f264827c[32] = "rowid";
        e0Var.f264829e = " projectId TEXT,  resourceName TEXT,  resourceVersion INTEGER,  resourceSize INTEGER,  md5 TEXT default '' ,  url TEXT default '' ,  createTime LONG,  baseVersion INTEGER,  diffAlgo INTEGER,  diffSize INTEGER,  diffMd5 TEXT default '' ,  diffUrl TEXT default '' ,  resourceRet INTEGER,  resourceType INTEGER,  resourceExpireTime LONG,  resourceStoreType INTEGER,  diffEncryptAlgo INTEGER,  diffEncryptFileSize INTEGER,  diffEncryptMd5 TEXT default '' ,  diffEncryptUrl TEXT default '' ,  diffEncryptKey BLOB,  diffEncryptIv BLOB,  diffEncryptTag BLOB,  diffEncryptAad BLOB,  encryptAlgo INTEGER,  encryptFileSize INTEGER,  encryptMd5 TEXT default '' ,  encryptUrl TEXT default '' ,  encryptKey BLOB,  encryptIv BLOB,  encryptTag BLOB,  encryptAad BLOB";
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
            if (P == iHashCode) {
                try {
                    this.field_projectId = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_resourceName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_resourceVersion = cursor.getInt(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_resourceSize = cursor.getInt(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_baseVersion = cursor.getInt(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_diffAlgo = cursor.getInt(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_diffSize = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_diffMd5 = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (f323108p0 == iHashCode) {
                try {
                    this.field_diffUrl = cursor.getString(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (f323117x0 == iHashCode) {
                try {
                    this.field_resourceRet = cursor.getInt(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (f323119y0 == iHashCode) {
                try {
                    this.field_resourceType = cursor.getInt(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (f323107l1 == iHashCode) {
                try {
                    this.field_resourceExpireTime = cursor.getLong(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (f323109p1 == iHashCode) {
                try {
                    this.field_resourceStoreType = cursor.getInt(i16);
                } catch (Throwable th21) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = z.f182616a;
                }
            } else if (f323110q1 == iHashCode) {
                try {
                    this.field_diffEncryptAlgo = cursor.getInt(i16);
                } catch (Throwable th22) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = z.f182616a;
                }
            } else if (f323111r1 == iHashCode) {
                try {
                    this.field_diffEncryptFileSize = cursor.getInt(i16);
                } catch (Throwable th23) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = z.f182616a;
                }
            } else if (f323112s1 == iHashCode) {
                try {
                    this.field_diffEncryptMd5 = cursor.getString(i16);
                } catch (Throwable th24) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = z.f182616a;
                }
            } else if (f323113t1 == iHashCode) {
                try {
                    this.field_diffEncryptUrl = cursor.getString(i16);
                } catch (Throwable th25) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = z.f182616a;
                }
            } else if (f323114u1 == iHashCode) {
                try {
                    this.field_diffEncryptKey = cursor.getBlob(i16);
                } catch (Throwable th26) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = z.f182616a;
                }
            } else if (f323115v1 == iHashCode) {
                try {
                    this.field_diffEncryptIv = cursor.getBlob(i16);
                } catch (Throwable th27) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = z.f182616a;
                }
            } else if (f323116w1 == iHashCode) {
                try {
                    this.field_diffEncryptTag = cursor.getBlob(i16);
                } catch (Throwable th28) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = z.f182616a;
                }
            } else if (f323118x1 == iHashCode) {
                try {
                    this.field_diffEncryptAad = cursor.getBlob(i16);
                } catch (Throwable th29) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = z.f182616a;
                }
            } else if (f323120y1 == iHashCode) {
                try {
                    this.field_encryptAlgo = cursor.getInt(i16);
                } catch (Throwable th30) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = z.f182616a;
                }
            } else if (f323121z1 == iHashCode) {
                try {
                    this.field_encryptFileSize = cursor.getInt(i16);
                } catch (Throwable th31) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_encryptMd5 = cursor.getString(i16);
                } catch (Throwable th32) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_encryptUrl = cursor.getString(i16);
                } catch (Throwable th33) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_encryptKey = cursor.getBlob(i16);
                } catch (Throwable th34) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_encryptIv = cursor.getBlob(i16);
                } catch (Throwable th35) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_encryptTag = cursor.getBlob(i16);
                } catch (Throwable th36) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_encryptAad = cursor.getBlob(i16);
                } catch (Throwable th37) {
                    m2.n("MicroMsg.SDK.BaseILinkResourceInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = z.f182616a;
                }
            } else if (G1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f323123d) {
            contentValues.put("projectId", this.field_projectId);
        }
        if (this.f323124e) {
            contentValues.put("resourceName", this.field_resourceName);
        }
        if (this.f323125f) {
            contentValues.put("resourceVersion", Integer.valueOf(this.field_resourceVersion));
        }
        if (this.f323126g) {
            contentValues.put("resourceSize", Integer.valueOf(this.field_resourceSize));
        }
        if (this.field_md5 == null) {
            this.field_md5 = "";
        }
        if (this.f323127h) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.field_url == null) {
            this.field_url = "";
        }
        if (this.f323128i) {
            contentValues.put("url", this.field_url);
        }
        if (this.f323129m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f323130n) {
            contentValues.put("baseVersion", Integer.valueOf(this.field_baseVersion));
        }
        if (this.f323131o) {
            contentValues.put("diffAlgo", Integer.valueOf(this.field_diffAlgo));
        }
        if (this.f323132p) {
            contentValues.put("diffSize", Integer.valueOf(this.field_diffSize));
        }
        if (this.field_diffMd5 == null) {
            this.field_diffMd5 = "";
        }
        if (this.f323133q) {
            contentValues.put("diffMd5", this.field_diffMd5);
        }
        if (this.field_diffUrl == null) {
            this.field_diffUrl = "";
        }
        if (this.f323134r) {
            contentValues.put("diffUrl", this.field_diffUrl);
        }
        if (this.f323135s) {
            contentValues.put("resourceRet", Integer.valueOf(this.field_resourceRet));
        }
        if (this.f323136t) {
            contentValues.put("resourceType", Integer.valueOf(this.field_resourceType));
        }
        if (this.f323137u) {
            contentValues.put("resourceExpireTime", Long.valueOf(this.field_resourceExpireTime));
        }
        if (this.f323138v) {
            contentValues.put("resourceStoreType", Integer.valueOf(this.field_resourceStoreType));
        }
        if (this.f323139w) {
            contentValues.put("diffEncryptAlgo", Integer.valueOf(this.field_diffEncryptAlgo));
        }
        if (this.f323140x) {
            contentValues.put("diffEncryptFileSize", Integer.valueOf(this.field_diffEncryptFileSize));
        }
        if (this.field_diffEncryptMd5 == null) {
            this.field_diffEncryptMd5 = "";
        }
        if (this.f323141y) {
            contentValues.put("diffEncryptMd5", this.field_diffEncryptMd5);
        }
        if (this.field_diffEncryptUrl == null) {
            this.field_diffEncryptUrl = "";
        }
        if (this.f323142z) {
            contentValues.put("diffEncryptUrl", this.field_diffEncryptUrl);
        }
        if (this.A) {
            contentValues.put("diffEncryptKey", this.field_diffEncryptKey);
        }
        if (this.B) {
            contentValues.put("diffEncryptIv", this.field_diffEncryptIv);
        }
        if (this.C) {
            contentValues.put("diffEncryptTag", this.field_diffEncryptTag);
        }
        if (this.D) {
            contentValues.put("diffEncryptAad", this.field_diffEncryptAad);
        }
        if (this.E) {
            contentValues.put("encryptAlgo", Integer.valueOf(this.field_encryptAlgo));
        }
        if (this.F) {
            contentValues.put("encryptFileSize", Integer.valueOf(this.field_encryptFileSize));
        }
        if (this.field_encryptMd5 == null) {
            this.field_encryptMd5 = "";
        }
        if (this.G) {
            contentValues.put("encryptMd5", this.field_encryptMd5);
        }
        if (this.field_encryptUrl == null) {
            this.field_encryptUrl = "";
        }
        if (this.H) {
            contentValues.put("encryptUrl", this.field_encryptUrl);
        }
        if (this.I) {
            contentValues.put("encryptKey", this.field_encryptKey);
        }
        if (this.f323122J) {
            contentValues.put("encryptIv", this.field_encryptIv);
        }
        if (this.K) {
            contentValues.put("encryptTag", this.field_encryptTag);
        }
        if (this.L) {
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
            m2.e("MicroMsg.SDK.BaseILinkResourceInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ILinkResourceInfo ( ");
        e0 e0Var = H1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : N) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseILinkResourceInfo", "createTableSql %s", str2);
            i0Var.i("ILinkResourceInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "ILinkResourceInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseILinkResourceInfo", "updateTableSql %s", str3);
            i0Var.i("ILinkResourceInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseILinkResourceInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return H1;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return I1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return M;
    }

    @Override // ht4.f0
    public String getTableName() {
        return M.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("projectId")) {
            this.field_projectId = contentValues.getAsString("projectId");
            if (z16) {
                this.f323123d = true;
            }
        }
        if (contentValues.containsKey("resourceName")) {
            this.field_resourceName = contentValues.getAsString("resourceName");
            if (z16) {
                this.f323124e = true;
            }
        }
        if (contentValues.containsKey("resourceVersion")) {
            this.field_resourceVersion = contentValues.getAsInteger("resourceVersion").intValue();
            if (z16) {
                this.f323125f = true;
            }
        }
        if (contentValues.containsKey("resourceSize")) {
            this.field_resourceSize = contentValues.getAsInteger("resourceSize").intValue();
            if (z16) {
                this.f323126g = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f323127h = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f323128i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f323129m = true;
            }
        }
        if (contentValues.containsKey("baseVersion")) {
            this.field_baseVersion = contentValues.getAsInteger("baseVersion").intValue();
            if (z16) {
                this.f323130n = true;
            }
        }
        if (contentValues.containsKey("diffAlgo")) {
            this.field_diffAlgo = contentValues.getAsInteger("diffAlgo").intValue();
            if (z16) {
                this.f323131o = true;
            }
        }
        if (contentValues.containsKey("diffSize")) {
            this.field_diffSize = contentValues.getAsInteger("diffSize").intValue();
            if (z16) {
                this.f323132p = true;
            }
        }
        if (contentValues.containsKey("diffMd5")) {
            this.field_diffMd5 = contentValues.getAsString("diffMd5");
            if (z16) {
                this.f323133q = true;
            }
        }
        if (contentValues.containsKey("diffUrl")) {
            this.field_diffUrl = contentValues.getAsString("diffUrl");
            if (z16) {
                this.f323134r = true;
            }
        }
        if (contentValues.containsKey("resourceRet")) {
            this.field_resourceRet = contentValues.getAsInteger("resourceRet").intValue();
            if (z16) {
                this.f323135s = true;
            }
        }
        if (contentValues.containsKey("resourceType")) {
            this.field_resourceType = contentValues.getAsInteger("resourceType").intValue();
            if (z16) {
                this.f323136t = true;
            }
        }
        if (contentValues.containsKey("resourceExpireTime")) {
            this.field_resourceExpireTime = contentValues.getAsLong("resourceExpireTime").longValue();
            if (z16) {
                this.f323137u = true;
            }
        }
        if (contentValues.containsKey("resourceStoreType")) {
            this.field_resourceStoreType = contentValues.getAsInteger("resourceStoreType").intValue();
            if (z16) {
                this.f323138v = true;
            }
        }
        if (contentValues.containsKey("diffEncryptAlgo")) {
            this.field_diffEncryptAlgo = contentValues.getAsInteger("diffEncryptAlgo").intValue();
            if (z16) {
                this.f323139w = true;
            }
        }
        if (contentValues.containsKey("diffEncryptFileSize")) {
            this.field_diffEncryptFileSize = contentValues.getAsInteger("diffEncryptFileSize").intValue();
            if (z16) {
                this.f323140x = true;
            }
        }
        if (contentValues.containsKey("diffEncryptMd5")) {
            this.field_diffEncryptMd5 = contentValues.getAsString("diffEncryptMd5");
            if (z16) {
                this.f323141y = true;
            }
        }
        if (contentValues.containsKey("diffEncryptUrl")) {
            this.field_diffEncryptUrl = contentValues.getAsString("diffEncryptUrl");
            if (z16) {
                this.f323142z = true;
            }
        }
        if (contentValues.containsKey("diffEncryptKey")) {
            this.field_diffEncryptKey = contentValues.getAsByteArray("diffEncryptKey");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("diffEncryptIv")) {
            this.field_diffEncryptIv = contentValues.getAsByteArray("diffEncryptIv");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("diffEncryptTag")) {
            this.field_diffEncryptTag = contentValues.getAsByteArray("diffEncryptTag");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("diffEncryptAad")) {
            this.field_diffEncryptAad = contentValues.getAsByteArray("diffEncryptAad");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("encryptAlgo")) {
            this.field_encryptAlgo = contentValues.getAsInteger("encryptAlgo").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("encryptFileSize")) {
            this.field_encryptFileSize = contentValues.getAsInteger("encryptFileSize").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("encryptMd5")) {
            this.field_encryptMd5 = contentValues.getAsString("encryptMd5");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("encryptUrl")) {
            this.field_encryptUrl = contentValues.getAsString("encryptUrl");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("encryptKey")) {
            this.field_encryptKey = contentValues.getAsByteArray("encryptKey");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("encryptIv")) {
            this.field_encryptIv = contentValues.getAsByteArray("encryptIv");
            if (z16) {
                this.f323122J = true;
            }
        }
        if (contentValues.containsKey("encryptTag")) {
            this.field_encryptTag = contentValues.getAsByteArray("encryptTag");
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("encryptAad")) {
            this.field_encryptAad = contentValues.getAsByteArray("encryptAad");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
