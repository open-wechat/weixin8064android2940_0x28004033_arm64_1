package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.common.Scopes;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b1 extends ht4.f0 {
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
    public static final int f248349J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final ht4.e0 Q;
    public static final kt4.e R;

    /* renamed from: w */
    public static final lt4.i0 f248350w;

    /* renamed from: x */
    public static final String[] f248351x;

    /* renamed from: y */
    public static final int f248352y;

    /* renamed from: z */
    public static final int f248353z;
    public byte[] field_InteractiveInfo;
    public long field_cacheLifetime;
    public String field_city;
    public String field_country;
    public long field_createTime;
    public String field_headImgUrl;
    public int field_headType;
    public String field_identityName;
    public int field_identityType;
    public boolean field_inBlacklist;
    public String field_nickname;
    public String field_openid;
    public String field_province;
    public String field_renderMpAppUrl;
    public int field_sex;
    public String field_signature;

    /* renamed from: d */
    public boolean f248354d = true;

    /* renamed from: e */
    public boolean f248355e = true;

    /* renamed from: f */
    public boolean f248356f = true;

    /* renamed from: g */
    public boolean f248357g = true;

    /* renamed from: h */
    public boolean f248358h = true;

    /* renamed from: i */
    public boolean f248359i = true;

    /* renamed from: m */
    public boolean f248360m = true;

    /* renamed from: n */
    public boolean f248361n = true;

    /* renamed from: o */
    public boolean f248362o = true;

    /* renamed from: p */
    public boolean f248363p = true;

    /* renamed from: q */
    public boolean f248364q = true;

    /* renamed from: r */
    public boolean f248365r = true;

    /* renamed from: s */
    public boolean f248366s = true;

    /* renamed from: t */
    public boolean f248367t = true;

    /* renamed from: u */
    public boolean f248368u = true;

    /* renamed from: v */
    public boolean f248369v = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizFansContact");
        f248350w = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248351x = new String[0];
        f248352y = -1010579227;
        f248353z = -120724200;
        A = 70690926;
        B = 1171836076;
        C = 957831062;
        D = -987485392;
        E = 3053931;
        F = 113766;
        G = 1073584312;
        H = 1716598471;
        I = -800967304;
        f248349J = 1369213417;
        K = -1862656368;
        L = -1115758278;
        M = -120926103;
        N = -1252158101;
        P = 108705909;
        Q = initAutoDBInfo(b1.class);
        R = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[16];
        String[] strArr = new String[17];
        e0Var.f264827c = strArr;
        strArr[0] = Scopes.OPEN_ID;
        e0Var.f264828d.put(Scopes.OPEN_ID, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = Scopes.OPEN_ID;
        e0Var.f264827c[1] = "identityType";
        e0Var.f264828d.put("identityType", "INTEGER default '0' ");
        e0Var.f264827c[2] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[3] = "headImgUrl";
        e0Var.f264828d.put("headImgUrl", "TEXT default '' ");
        e0Var.f264827c[4] = "country";
        e0Var.f264828d.put("country", "TEXT default '' ");
        e0Var.f264827c[5] = "province";
        e0Var.f264828d.put("province", "TEXT default '' ");
        e0Var.f264827c[6] = "city";
        e0Var.f264828d.put("city", "TEXT default '' ");
        e0Var.f264827c[7] = "sex";
        e0Var.f264828d.put("sex", "INTEGER default '-1' ");
        e0Var.f264827c[8] = "signature";
        e0Var.f264828d.put("signature", "TEXT default '' ");
        e0Var.f264827c[9] = "renderMpAppUrl";
        e0Var.f264828d.put("renderMpAppUrl", "TEXT default '' ");
        e0Var.f264827c[10] = "inBlacklist";
        e0Var.f264828d.put("inBlacklist", "INTEGER");
        e0Var.f264827c[11] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[12] = "InteractiveInfo";
        e0Var.f264828d.put("InteractiveInfo", "BLOB default '' ");
        e0Var.f264827c[13] = "headType";
        e0Var.f264828d.put("headType", "INTEGER default '0' ");
        e0Var.f264827c[14] = "identityName";
        e0Var.f264828d.put("identityName", "TEXT default '' ");
        e0Var.f264827c[15] = "cacheLifetime";
        e0Var.f264828d.put("cacheLifetime", "LONG default '0' ");
        e0Var.f264827c[16] = "rowid";
        e0Var.f264829e = " openid TEXT default ''  PRIMARY KEY ,  identityType INTEGER default '0' ,  nickname TEXT default '' ,  headImgUrl TEXT default '' ,  country TEXT default '' ,  province TEXT default '' ,  city TEXT default '' ,  sex INTEGER default '-1' ,  signature TEXT default '' ,  renderMpAppUrl TEXT default '' ,  inBlacklist INTEGER,  createTime LONG default '0' ,  InteractiveInfo BLOB default '' ,  headType INTEGER default '0' ,  identityName TEXT default '' ,  cacheLifetime LONG default '0' ";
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
            if (f248352y == iHashCode) {
                try {
                    this.field_openid = cursor.getString(i16);
                    this.f248354d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248353z == iHashCode) {
                try {
                    this.field_identityType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_headImgUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_country = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_province = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_city = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_renderMpAppUrl = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_inBlacklist = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248349J == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_InteractiveInfo = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_headType = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_identityName = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_cacheLifetime = cursor.getLong(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizFansContact", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_openid == null) {
            this.field_openid = "";
        }
        if (this.f248354d) {
            contentValues.put(Scopes.OPEN_ID, this.field_openid);
        }
        if (this.f248355e) {
            contentValues.put("identityType", Integer.valueOf(this.field_identityType));
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f248356f) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_headImgUrl == null) {
            this.field_headImgUrl = "";
        }
        if (this.f248357g) {
            contentValues.put("headImgUrl", this.field_headImgUrl);
        }
        if (this.field_country == null) {
            this.field_country = "";
        }
        if (this.f248358h) {
            contentValues.put("country", this.field_country);
        }
        if (this.field_province == null) {
            this.field_province = "";
        }
        if (this.f248359i) {
            contentValues.put("province", this.field_province);
        }
        if (this.field_city == null) {
            this.field_city = "";
        }
        if (this.f248360m) {
            contentValues.put("city", this.field_city);
        }
        if (this.f248361n) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.field_signature == null) {
            this.field_signature = "";
        }
        if (this.f248362o) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.field_renderMpAppUrl == null) {
            this.field_renderMpAppUrl = "";
        }
        if (this.f248363p) {
            contentValues.put("renderMpAppUrl", this.field_renderMpAppUrl);
        }
        if (this.f248364q) {
            if (this.field_inBlacklist) {
                contentValues.put("inBlacklist", (Integer) 1);
            } else {
                contentValues.put("inBlacklist", (Integer) 0);
            }
        }
        if (this.f248365r) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f248366s) {
            contentValues.put("InteractiveInfo", this.field_InteractiveInfo);
        }
        if (this.f248367t) {
            contentValues.put("headType", Integer.valueOf(this.field_headType));
        }
        if (this.field_identityName == null) {
            this.field_identityName = "";
        }
        if (this.f248368u) {
            contentValues.put("identityName", this.field_identityName);
        }
        if (this.f248369v) {
            contentValues.put("cacheLifetime", Long.valueOf(this.field_cacheLifetime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizFansContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizFansContact ( ");
        ht4.e0 e0Var = Q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248351x) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansContact", "createTableSql %s", str2);
            i0Var.i("BizFansContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizFansContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansContact", "updateTableSql %s", str3);
            i0Var.i("BizFansContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizFansContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return R;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_openid;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248350w;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248350w.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(Scopes.OPEN_ID)) {
            this.field_openid = contentValues.getAsString(Scopes.OPEN_ID);
            if (z16) {
                this.f248354d = true;
            }
        }
        if (contentValues.containsKey("identityType")) {
            this.field_identityType = contentValues.getAsInteger("identityType").intValue();
            if (z16) {
                this.f248355e = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f248356f = true;
            }
        }
        if (contentValues.containsKey("headImgUrl")) {
            this.field_headImgUrl = contentValues.getAsString("headImgUrl");
            if (z16) {
                this.f248357g = true;
            }
        }
        if (contentValues.containsKey("country")) {
            this.field_country = contentValues.getAsString("country");
            if (z16) {
                this.f248358h = true;
            }
        }
        if (contentValues.containsKey("province")) {
            this.field_province = contentValues.getAsString("province");
            if (z16) {
                this.f248359i = true;
            }
        }
        if (contentValues.containsKey("city")) {
            this.field_city = contentValues.getAsString("city");
            if (z16) {
                this.f248360m = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f248361n = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f248362o = true;
            }
        }
        if (contentValues.containsKey("renderMpAppUrl")) {
            this.field_renderMpAppUrl = contentValues.getAsString("renderMpAppUrl");
            if (z16) {
                this.f248363p = true;
            }
        }
        if (contentValues.containsKey("inBlacklist")) {
            this.field_inBlacklist = contentValues.getAsInteger("inBlacklist").intValue() != 0;
            if (z16) {
                this.f248364q = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248365r = true;
            }
        }
        if (contentValues.containsKey("InteractiveInfo")) {
            this.field_InteractiveInfo = contentValues.getAsByteArray("InteractiveInfo");
            if (z16) {
                this.f248366s = true;
            }
        }
        if (contentValues.containsKey("headType")) {
            this.field_headType = contentValues.getAsInteger("headType").intValue();
            if (z16) {
                this.f248367t = true;
            }
        }
        if (contentValues.containsKey("identityName")) {
            this.field_identityName = contentValues.getAsString("identityName");
            if (z16) {
                this.f248368u = true;
            }
        }
        if (contentValues.containsKey("cacheLifetime")) {
            this.field_cacheLifetime = contentValues.getAsLong("cacheLifetime").longValue();
            if (z16) {
                this.f248369v = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
