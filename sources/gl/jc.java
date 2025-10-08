package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jc extends ht4.f0 {
    public static final lt4.i0 D;
    public static final lt4.a E;
    public static final String[] F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f250427J;
    public static final int K;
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
    public static final int f250428l1;

    /* renamed from: p0 */
    public static final int f250429p0;

    /* renamed from: p1 */
    public static final int f250430p1;

    /* renamed from: q1 */
    public static final ht4.e0 f250431q1;

    /* renamed from: r1 */
    public static final kt4.e f250432r1;

    /* renamed from: x0 */
    public static final int f250433x0;

    /* renamed from: y0 */
    public static final int f250434y0;
    public String field_appId;
    public String field_appInfo;
    public int field_appOpt;
    public String field_bigHeadURL;
    public String field_bindWxaInfo;
    public String field_bizMenu;
    public String field_brandIconURL;
    public String field_dynamicInfo;
    public long field_lastLaunchAppTime;
    public String field_nickname;
    public String field_passThroughInfo;
    public String field_registerSource;
    public String field_reserved;
    public String field_roundedSquareIconURL;
    public String field_shortNickname;
    public String field_signature;
    public String field_smallHeadURL;
    public String field_stablePassThroughInfo;
    public long field_syncTimeSecond;
    public String field_syncVersion;
    public String field_username;
    public int field_usernameHash;
    public String field_versionInfo;

    /* renamed from: d */
    public boolean f250435d = true;

    /* renamed from: e */
    public boolean f250436e = true;

    /* renamed from: f */
    public boolean f250437f = true;

    /* renamed from: g */
    public boolean f250438g = true;

    /* renamed from: h */
    public boolean f250439h = true;

    /* renamed from: i */
    public boolean f250440i = true;

    /* renamed from: m */
    public boolean f250441m = true;

    /* renamed from: n */
    public boolean f250442n = true;

    /* renamed from: o */
    public boolean f250443o = true;

    /* renamed from: p */
    public boolean f250444p = true;

    /* renamed from: q */
    public boolean f250445q = true;

    /* renamed from: r */
    public boolean f250446r = true;

    /* renamed from: s */
    public boolean f250447s = true;

    /* renamed from: t */
    public boolean f250448t = true;

    /* renamed from: u */
    public boolean f250449u = true;

    /* renamed from: v */
    public boolean f250450v = true;

    /* renamed from: w */
    public boolean f250451w = true;

    /* renamed from: x */
    public boolean f250452x = true;

    /* renamed from: y */
    public boolean f250453y = true;

    /* renamed from: z */
    public boolean f250454z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaAttributesTable");
        D = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        E = new lt4.a("appId", "string", tableName, "");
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        F = new String[]{"CREATE INDEX IF NOT EXISTS WxaAttributesTableAppIdIndex ON WxaAttributesTable(appId)"};
        G = 1007641348;
        H = -265713450;
        I = 93028124;
        f250427J = 70690926;
        K = -738700022;
        L = -571464529;
        M = -1153507156;
        N = -1301829041;
        P = 1551813736;
        Q = 1073584312;
        R = -1411089198;
        S = -485573474;
        T = -794273169;
        U = 688769446;
        V = -1954138046;
        W = 566372231;
        X = 1199995761;
        Y = -258997875;
        Z = -350385368;
        f250429p0 = -1164564836;
        f250433x0 = -1289976387;
        f250434y0 = -97827566;
        f250428l1 = -1323319707;
        f250430p1 = 108705909;
        f250431q1 = initAutoDBInfo(jc.class);
        f250432r1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[23];
        String[] strArr = new String[24];
        e0Var.f264827c = strArr;
        strArr[0] = "usernameHash";
        e0Var.f264828d.put("usernameHash", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "usernameHash";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[3] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[4] = "shortNickname";
        e0Var.f264828d.put("shortNickname", "TEXT");
        e0Var.f264827c[5] = "brandIconURL";
        e0Var.f264828d.put("brandIconURL", "TEXT");
        e0Var.f264827c[6] = "roundedSquareIconURL";
        e0Var.f264828d.put("roundedSquareIconURL", "TEXT");
        e0Var.f264827c[7] = "bigHeadURL";
        e0Var.f264828d.put("bigHeadURL", "TEXT");
        e0Var.f264827c[8] = "smallHeadURL";
        e0Var.f264828d.put("smallHeadURL", "TEXT");
        e0Var.f264827c[9] = "signature";
        e0Var.f264828d.put("signature", "TEXT");
        e0Var.f264827c[10] = "appOpt";
        e0Var.f264828d.put("appOpt", "INTEGER default '0' ");
        e0Var.f264827c[11] = "registerSource";
        e0Var.f264828d.put("registerSource", "TEXT");
        e0Var.f264827c[12] = "appInfo";
        e0Var.f264828d.put("appInfo", "TEXT");
        e0Var.f264827c[13] = "versionInfo";
        e0Var.f264828d.put("versionInfo", "TEXT");
        e0Var.f264827c[14] = "passThroughInfo";
        e0Var.f264828d.put("passThroughInfo", "TEXT");
        e0Var.f264827c[15] = "stablePassThroughInfo";
        e0Var.f264828d.put("stablePassThroughInfo", "TEXT");
        e0Var.f264827c[16] = "bindWxaInfo";
        e0Var.f264828d.put("bindWxaInfo", "TEXT");
        e0Var.f264827c[17] = "dynamicInfo";
        e0Var.f264828d.put("dynamicInfo", "TEXT");
        e0Var.f264827c[18] = "reserved";
        e0Var.f264828d.put("reserved", "TEXT");
        e0Var.f264827c[19] = "syncTimeSecond";
        e0Var.f264828d.put("syncTimeSecond", "LONG default '0' ");
        e0Var.f264827c[20] = "syncVersion";
        e0Var.f264828d.put("syncVersion", "TEXT");
        e0Var.f264827c[21] = "bizMenu";
        e0Var.f264828d.put("bizMenu", "TEXT");
        e0Var.f264827c[22] = "lastLaunchAppTime";
        e0Var.f264828d.put("lastLaunchAppTime", "LONG default '0' ");
        e0Var.f264827c[23] = "rowid";
        e0Var.f264829e = " usernameHash INTEGER PRIMARY KEY ,  username TEXT,  appId TEXT,  nickname TEXT,  shortNickname TEXT,  brandIconURL TEXT,  roundedSquareIconURL TEXT,  bigHeadURL TEXT,  smallHeadURL TEXT,  signature TEXT,  appOpt INTEGER default '0' ,  registerSource TEXT,  appInfo TEXT,  versionInfo TEXT,  passThroughInfo TEXT,  stablePassThroughInfo TEXT,  bindWxaInfo TEXT,  dynamicInfo TEXT,  reserved TEXT,  syncTimeSecond LONG default '0' ,  syncVersion TEXT,  bizMenu TEXT,  lastLaunchAppTime LONG default '0' ";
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
            if (G == iHashCode) {
                try {
                    this.field_usernameHash = cursor.getInt(i16);
                    this.f250435d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250427J == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_shortNickname = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_brandIconURL = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_roundedSquareIconURL = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_bigHeadURL = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_smallHeadURL = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_appOpt = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_registerSource = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_appInfo = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_versionInfo = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_passThroughInfo = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_stablePassThroughInfo = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_bindWxaInfo = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_dynamicInfo = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_reserved = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250429p0 == iHashCode) {
                try {
                    this.field_syncTimeSecond = cursor.getLong(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250433x0 == iHashCode) {
                try {
                    this.field_syncVersion = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250434y0 == iHashCode) {
                try {
                    this.field_bizMenu = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250428l1 == iHashCode) {
                try {
                    this.field_lastLaunchAppTime = cursor.getLong(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttributesTable", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250430p1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250435d) {
            contentValues.put("usernameHash", Integer.valueOf(this.field_usernameHash));
        }
        if (this.f250436e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f250437f) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250438g) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f250439h) {
            contentValues.put("shortNickname", this.field_shortNickname);
        }
        if (this.f250440i) {
            contentValues.put("brandIconURL", this.field_brandIconURL);
        }
        if (this.f250441m) {
            contentValues.put("roundedSquareIconURL", this.field_roundedSquareIconURL);
        }
        if (this.f250442n) {
            contentValues.put("bigHeadURL", this.field_bigHeadURL);
        }
        if (this.f250443o) {
            contentValues.put("smallHeadURL", this.field_smallHeadURL);
        }
        if (this.f250444p) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f250445q) {
            contentValues.put("appOpt", Integer.valueOf(this.field_appOpt));
        }
        if (this.f250446r) {
            contentValues.put("registerSource", this.field_registerSource);
        }
        if (this.f250447s) {
            contentValues.put("appInfo", this.field_appInfo);
        }
        if (this.f250448t) {
            contentValues.put("versionInfo", this.field_versionInfo);
        }
        if (this.f250449u) {
            contentValues.put("passThroughInfo", this.field_passThroughInfo);
        }
        if (this.f250450v) {
            contentValues.put("stablePassThroughInfo", this.field_stablePassThroughInfo);
        }
        if (this.f250451w) {
            contentValues.put("bindWxaInfo", this.field_bindWxaInfo);
        }
        if (this.f250452x) {
            contentValues.put("dynamicInfo", this.field_dynamicInfo);
        }
        if (this.f250453y) {
            contentValues.put("reserved", this.field_reserved);
        }
        if (this.f250454z) {
            contentValues.put("syncTimeSecond", Long.valueOf(this.field_syncTimeSecond));
        }
        if (this.A) {
            contentValues.put("syncVersion", this.field_syncVersion);
        }
        if (this.B) {
            contentValues.put("bizMenu", this.field_bizMenu);
        }
        if (this.C) {
            contentValues.put("lastLaunchAppTime", Long.valueOf(this.field_lastLaunchAppTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaAttributesTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaAttributesTable ( ");
        ht4.e0 e0Var = f250431q1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : F) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttributesTable", "createTableSql %s", str2);
            i0Var.i("WxaAttributesTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaAttributesTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttributesTable", "updateTableSql %s", str3);
            i0Var.i("WxaAttributesTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttributesTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250431q1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250432r1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_usernameHash);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return D;
    }

    @Override // ht4.f0
    public String getTableName() {
        return D.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("usernameHash")) {
            this.field_usernameHash = contentValues.getAsInteger("usernameHash").intValue();
            if (z16) {
                this.f250435d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f250436e = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250437f = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f250438g = true;
            }
        }
        if (contentValues.containsKey("shortNickname")) {
            this.field_shortNickname = contentValues.getAsString("shortNickname");
            if (z16) {
                this.f250439h = true;
            }
        }
        if (contentValues.containsKey("brandIconURL")) {
            this.field_brandIconURL = contentValues.getAsString("brandIconURL");
            if (z16) {
                this.f250440i = true;
            }
        }
        if (contentValues.containsKey("roundedSquareIconURL")) {
            this.field_roundedSquareIconURL = contentValues.getAsString("roundedSquareIconURL");
            if (z16) {
                this.f250441m = true;
            }
        }
        if (contentValues.containsKey("bigHeadURL")) {
            this.field_bigHeadURL = contentValues.getAsString("bigHeadURL");
            if (z16) {
                this.f250442n = true;
            }
        }
        if (contentValues.containsKey("smallHeadURL")) {
            this.field_smallHeadURL = contentValues.getAsString("smallHeadURL");
            if (z16) {
                this.f250443o = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f250444p = true;
            }
        }
        if (contentValues.containsKey("appOpt")) {
            this.field_appOpt = contentValues.getAsInteger("appOpt").intValue();
            if (z16) {
                this.f250445q = true;
            }
        }
        if (contentValues.containsKey("registerSource")) {
            this.field_registerSource = contentValues.getAsString("registerSource");
            if (z16) {
                this.f250446r = true;
            }
        }
        if (contentValues.containsKey("appInfo")) {
            this.field_appInfo = contentValues.getAsString("appInfo");
            if (z16) {
                this.f250447s = true;
            }
        }
        if (contentValues.containsKey("versionInfo")) {
            this.field_versionInfo = contentValues.getAsString("versionInfo");
            if (z16) {
                this.f250448t = true;
            }
        }
        if (contentValues.containsKey("passThroughInfo")) {
            this.field_passThroughInfo = contentValues.getAsString("passThroughInfo");
            if (z16) {
                this.f250449u = true;
            }
        }
        if (contentValues.containsKey("stablePassThroughInfo")) {
            this.field_stablePassThroughInfo = contentValues.getAsString("stablePassThroughInfo");
            if (z16) {
                this.f250450v = true;
            }
        }
        if (contentValues.containsKey("bindWxaInfo")) {
            this.field_bindWxaInfo = contentValues.getAsString("bindWxaInfo");
            if (z16) {
                this.f250451w = true;
            }
        }
        if (contentValues.containsKey("dynamicInfo")) {
            this.field_dynamicInfo = contentValues.getAsString("dynamicInfo");
            if (z16) {
                this.f250452x = true;
            }
        }
        if (contentValues.containsKey("reserved")) {
            this.field_reserved = contentValues.getAsString("reserved");
            if (z16) {
                this.f250453y = true;
            }
        }
        if (contentValues.containsKey("syncTimeSecond")) {
            this.field_syncTimeSecond = contentValues.getAsLong("syncTimeSecond").longValue();
            if (z16) {
                this.f250454z = true;
            }
        }
        if (contentValues.containsKey("syncVersion")) {
            this.field_syncVersion = contentValues.getAsString("syncVersion");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("bizMenu")) {
            this.field_bizMenu = contentValues.getAsString("bizMenu");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("lastLaunchAppTime")) {
            this.field_lastLaunchAppTime = contentValues.getAsLong("lastLaunchAppTime").longValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
