package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a6 extends ht4.f0 {
    public static final lt4.i0 L;
    public static final String[] M;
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
    public static final ht4.e0 f248174l1;

    /* renamed from: p0 */
    public static final int f248175p0;

    /* renamed from: p1 */
    public static final kt4.e f248176p1;

    /* renamed from: x0 */
    public static final int f248177x0;

    /* renamed from: y0 */
    public static final int f248178y0;
    public String A;
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public long G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f248179J;
    public String K;
    public byte[] field_authBuf;
    public String field_authKey;
    public String field_brandName;
    public int field_closeStrategy;
    public String field_connProto;
    public int field_connStrategy;
    public String field_deviceID;
    public String field_deviceType;
    public byte[] field_lvbuffer;
    public long field_mac;
    public String field_md5Str;
    public byte[] field_sessionBuf;
    public byte[] field_sessionKey;
    public String field_url;

    /* renamed from: u */
    public int f248194u;

    /* renamed from: v */
    public int f248195v;

    /* renamed from: w */
    public long f248196w;

    /* renamed from: x */
    public long f248197x;

    /* renamed from: y */
    public String f248198y;

    /* renamed from: z */
    public String f248199z;

    /* renamed from: d */
    public boolean f248180d = true;

    /* renamed from: e */
    public boolean f248181e = true;

    /* renamed from: f */
    public boolean f248182f = true;

    /* renamed from: g */
    public boolean f248183g = true;

    /* renamed from: h */
    public boolean f248184h = true;

    /* renamed from: i */
    public boolean f248185i = true;

    /* renamed from: m */
    public boolean f248186m = true;

    /* renamed from: n */
    public boolean f248187n = true;

    /* renamed from: o */
    public boolean f248188o = true;

    /* renamed from: p */
    public boolean f248189p = true;

    /* renamed from: q */
    public boolean f248190q = true;

    /* renamed from: r */
    public boolean f248191r = true;

    /* renamed from: s */
    public boolean f248192s = true;

    /* renamed from: t */
    public boolean f248193t = true;

    static {
        lt4.i0 i0Var = new lt4.i0("HardDeviceInfo");
        L = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        M = new String[0];
        N = 1109191153;
        P = -787472718;
        Q = 107855;
        R = 781190832;
        S = -598161892;
        T = -1539519809;
        U = -1255248501;
        V = -1080375341;
        W = -646543465;
        X = 116079;
        Y = 1661834217;
        Z = 1661826045;
        f248175p0 = -646551637;
        f248177x0 = -486944182;
        f248178y0 = 108705909;
        f248174l1 = initAutoDBInfo(a6.class);
        f248176p1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "deviceID";
        e0Var.f264828d.put("deviceID", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "deviceID";
        e0Var.f264827c[1] = "brandName";
        e0Var.f264828d.put("brandName", "TEXT");
        e0Var.f264827c[2] = TPDownloadProxyEnum.USER_MAC;
        e0Var.f264828d.put(TPDownloadProxyEnum.USER_MAC, "LONG");
        e0Var.f264827c[3] = "deviceType";
        e0Var.f264828d.put("deviceType", "TEXT");
        e0Var.f264827c[4] = "connProto";
        e0Var.f264828d.put("connProto", "TEXT");
        e0Var.f264827c[5] = "connStrategy";
        e0Var.f264828d.put("connStrategy", "INTEGER");
        e0Var.f264827c[6] = "closeStrategy";
        e0Var.f264828d.put("closeStrategy", "INTEGER");
        e0Var.f264827c[7] = "md5Str";
        e0Var.f264828d.put("md5Str", "TEXT");
        e0Var.f264827c[8] = "authKey";
        e0Var.f264828d.put("authKey", "TEXT");
        e0Var.f264827c[9] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[10] = "sessionKey";
        e0Var.f264828d.put("sessionKey", "BLOB");
        e0Var.f264827c[11] = "sessionBuf";
        e0Var.f264828d.put("sessionBuf", "BLOB");
        e0Var.f264827c[12] = "authBuf";
        e0Var.f264828d.put("authBuf", "BLOB");
        e0Var.f264827c[13] = "lvbuffer";
        e0Var.f264828d.put("lvbuffer", "BLOB");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " deviceID TEXT PRIMARY KEY ,  brandName TEXT,  mac LONG,  deviceType TEXT,  connProto TEXT,  connStrategy INTEGER,  closeStrategy INTEGER,  md5Str TEXT,  authKey TEXT,  url TEXT,  sessionKey BLOB,  sessionBuf BLOB,  authBuf BLOB,  lvbuffer BLOB";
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
            if (N == iHashCode) {
                try {
                    this.field_deviceID = cursor.getString(i16);
                    this.f248180d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_brandName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_mac = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_deviceType = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_connProto = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_connStrategy = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_closeStrategy = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_md5Str = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_authKey = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_sessionKey = cursor.getBlob(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_sessionBuf = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248175p0 == iHashCode) {
                try {
                    this.field_authBuf = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248177x0 == iHashCode) {
                try {
                    this.field_lvbuffer = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248178y0 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
        try {
            byte[] bArr = this.field_lvbuffer;
            if (bArr != null && bArr.length != 0) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                int i17 = e2Var.i(bArr);
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceInfo", "parse LVBuffer error:" + i17, null);
                    return;
                }
                if (!e2Var.c()) {
                    this.f248194u = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f248195v = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f248196w = e2Var.f();
                }
                if (!e2Var.c()) {
                    this.f248197x = e2Var.f();
                }
                if (!e2Var.c()) {
                    this.f248198y = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248199z = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.A = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.B = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.C = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.D = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.E = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.F = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.G = e2Var.f();
                }
                if (!e2Var.c()) {
                    this.H = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.I = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248179J = e2Var.g();
                }
                if (e2Var.c()) {
                    return;
                }
                this.K = e2Var.g();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceInfo", "get value failed", null);
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        try {
            if (this.f248193t) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                e2Var.h();
                e2Var.k(this.f248194u);
                e2Var.k(this.f248195v);
                e2Var.l(this.f248196w);
                e2Var.l(this.f248197x);
                e2Var.m(this.f248198y);
                e2Var.m(this.f248199z);
                e2Var.m(this.A);
                e2Var.m(this.B);
                e2Var.m(this.C);
                e2Var.m(this.D);
                e2Var.k(this.E);
                e2Var.k(this.F);
                e2Var.l(this.G);
                e2Var.m(this.H);
                e2Var.m(this.I);
                e2Var.m(this.f248179J);
                e2Var.m(this.K);
                this.field_lvbuffer = e2Var.a();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceInfo", "get value failed, %s", e16.getMessage());
        }
        ContentValues contentValues = new ContentValues();
        if (this.f248180d) {
            contentValues.put("deviceID", this.field_deviceID);
        }
        if (this.f248181e) {
            contentValues.put("brandName", this.field_brandName);
        }
        if (this.f248182f) {
            contentValues.put(TPDownloadProxyEnum.USER_MAC, Long.valueOf(this.field_mac));
        }
        if (this.f248183g) {
            contentValues.put("deviceType", this.field_deviceType);
        }
        if (this.f248184h) {
            contentValues.put("connProto", this.field_connProto);
        }
        if (this.f248185i) {
            contentValues.put("connStrategy", Integer.valueOf(this.field_connStrategy));
        }
        if (this.f248186m) {
            contentValues.put("closeStrategy", Integer.valueOf(this.field_closeStrategy));
        }
        if (this.f248187n) {
            contentValues.put("md5Str", this.field_md5Str);
        }
        if (this.f248188o) {
            contentValues.put("authKey", this.field_authKey);
        }
        if (this.f248189p) {
            contentValues.put("url", this.field_url);
        }
        if (this.f248190q) {
            contentValues.put("sessionKey", this.field_sessionKey);
        }
        if (this.f248191r) {
            contentValues.put("sessionBuf", this.field_sessionBuf);
        }
        if (this.f248192s) {
            contentValues.put("authBuf", this.field_authBuf);
        }
        if (this.f248193t) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardDeviceInfo ( ");
        ht4.e0 e0Var = f248174l1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : M) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceInfo", "createTableSql %s", str2);
            i0Var.i("HardDeviceInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardDeviceInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceInfo", "updateTableSql %s", str3);
            i0Var.i("HardDeviceInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248174l1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248176p1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_deviceID;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return L;
    }

    @Override // ht4.f0
    public String getTableName() {
        return L.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("deviceID")) {
            this.field_deviceID = contentValues.getAsString("deviceID");
            if (z16) {
                this.f248180d = true;
            }
        }
        if (contentValues.containsKey("brandName")) {
            this.field_brandName = contentValues.getAsString("brandName");
            if (z16) {
                this.f248181e = true;
            }
        }
        if (contentValues.containsKey(TPDownloadProxyEnum.USER_MAC)) {
            this.field_mac = contentValues.getAsLong(TPDownloadProxyEnum.USER_MAC).longValue();
            if (z16) {
                this.f248182f = true;
            }
        }
        if (contentValues.containsKey("deviceType")) {
            this.field_deviceType = contentValues.getAsString("deviceType");
            if (z16) {
                this.f248183g = true;
            }
        }
        if (contentValues.containsKey("connProto")) {
            this.field_connProto = contentValues.getAsString("connProto");
            if (z16) {
                this.f248184h = true;
            }
        }
        if (contentValues.containsKey("connStrategy")) {
            this.field_connStrategy = contentValues.getAsInteger("connStrategy").intValue();
            if (z16) {
                this.f248185i = true;
            }
        }
        if (contentValues.containsKey("closeStrategy")) {
            this.field_closeStrategy = contentValues.getAsInteger("closeStrategy").intValue();
            if (z16) {
                this.f248186m = true;
            }
        }
        if (contentValues.containsKey("md5Str")) {
            this.field_md5Str = contentValues.getAsString("md5Str");
            if (z16) {
                this.f248187n = true;
            }
        }
        if (contentValues.containsKey("authKey")) {
            this.field_authKey = contentValues.getAsString("authKey");
            if (z16) {
                this.f248188o = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f248189p = true;
            }
        }
        if (contentValues.containsKey("sessionKey")) {
            this.field_sessionKey = contentValues.getAsByteArray("sessionKey");
            if (z16) {
                this.f248190q = true;
            }
        }
        if (contentValues.containsKey("sessionBuf")) {
            this.field_sessionBuf = contentValues.getAsByteArray("sessionBuf");
            if (z16) {
                this.f248191r = true;
            }
        }
        if (contentValues.containsKey("authBuf")) {
            this.field_authBuf = contentValues.getAsByteArray("authBuf");
            if (z16) {
                this.f248192s = true;
            }
        }
        if (contentValues.containsKey("lvbuffer")) {
            this.field_lvbuffer = contentValues.getAsByteArray("lvbuffer");
            if (z16) {
                this.f248193t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
