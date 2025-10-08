package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class w9 extends ht4.f0 {
    public static final lt4.i0 A;
    public static final String[] B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f253356J;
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
    public static final ht4.e0 Y;
    public static final kt4.e Z;
    public String field_city;
    public String field_distance;
    public int field_hasHDImg;
    public int field_imgstatus;
    public int field_insertBatch;
    public byte[] field_lvbuffer;
    public String field_nickname;
    public String field_province;
    public String field_regionCode;
    public int field_reserved1;
    public int field_reserved2;
    public String field_reserved3;
    public String field_reserved4;
    public int field_sex;
    public int field_shakeItemID;
    public String field_signature;
    public int field_snsFlag;
    public String field_sns_bgurl;
    public int field_type;
    public String field_username;

    /* renamed from: d */
    public boolean f253357d = true;

    /* renamed from: e */
    public boolean f253358e = true;

    /* renamed from: f */
    public boolean f253359f = true;

    /* renamed from: g */
    public boolean f253360g = true;

    /* renamed from: h */
    public boolean f253361h = true;

    /* renamed from: i */
    public boolean f253362i = true;

    /* renamed from: m */
    public boolean f253363m = true;

    /* renamed from: n */
    public boolean f253364n = true;

    /* renamed from: o */
    public boolean f253365o = true;

    /* renamed from: p */
    public boolean f253366p = true;

    /* renamed from: q */
    public boolean f253367q = true;

    /* renamed from: r */
    public boolean f253368r = true;

    /* renamed from: s */
    public boolean f253369s = true;

    /* renamed from: t */
    public boolean f253370t = true;

    /* renamed from: u */
    public boolean f253371u = true;

    /* renamed from: v */
    public boolean f253372v = true;

    /* renamed from: w */
    public boolean f253373w = true;

    /* renamed from: x */
    public boolean f253374x = true;

    /* renamed from: y */
    public boolean f253375y = true;

    /* renamed from: z */
    public boolean f253376z = true;

    static {
        lt4.i0 i0Var = new lt4.i0("shakeitem1");
        A = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        B = new String[0];
        C = 462907924;
        D = -265713450;
        E = 70690926;
        F = -987485392;
        G = 3053931;
        H = 1073584312;
        I = 288459765;
        f253356J = 113766;
        K = 509692277;
        L = 118137549;
        M = -130486271;
        N = 2022955529;
        P = 2022955530;
        Q = 2022955531;
        R = 2022955532;
        S = 3575610;
        T = -486944182;
        U = -1991004415;
        V = -2053655292;
        W = -1466057341;
        X = 108705909;
        Y = initAutoDBInfo(w9.class);
        Z = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[20];
        String[] strArr = new String[21];
        e0Var.f264827c = strArr;
        strArr[0] = "shakeItemID";
        e0Var.f264828d.put("shakeItemID", "INTEGER default '0'  PRIMARY KEY ");
        e0Var.f264826b = "shakeItemID";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[3] = "province";
        e0Var.f264828d.put("province", "TEXT");
        e0Var.f264827c[4] = "city";
        e0Var.f264828d.put("city", "TEXT");
        e0Var.f264827c[5] = "signature";
        e0Var.f264828d.put("signature", "TEXT");
        e0Var.f264827c[6] = "distance";
        e0Var.f264828d.put("distance", "TEXT");
        e0Var.f264827c[7] = "sex";
        e0Var.f264828d.put("sex", "INTEGER");
        e0Var.f264827c[8] = "imgstatus";
        e0Var.f264828d.put("imgstatus", "INTEGER");
        e0Var.f264827c[9] = "hasHDImg";
        e0Var.f264828d.put("hasHDImg", "INTEGER");
        e0Var.f264827c[10] = "insertBatch";
        e0Var.f264828d.put("insertBatch", "INTEGER");
        e0Var.f264827c[11] = "reserved1";
        e0Var.f264828d.put("reserved1", "INTEGER");
        e0Var.f264827c[12] = "reserved2";
        e0Var.f264828d.put("reserved2", "INTEGER");
        e0Var.f264827c[13] = "reserved3";
        e0Var.f264828d.put("reserved3", "TEXT");
        e0Var.f264827c[14] = "reserved4";
        e0Var.f264828d.put("reserved4", "TEXT");
        e0Var.f264827c[15] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[16] = "lvbuffer";
        e0Var.f264828d.put("lvbuffer", "BLOB");
        e0Var.f264827c[17] = "regionCode";
        e0Var.f264828d.put("regionCode", "TEXT");
        e0Var.f264827c[18] = "snsFlag";
        e0Var.f264828d.put("snsFlag", "INTEGER");
        e0Var.f264827c[19] = "sns_bgurl";
        e0Var.f264828d.put("sns_bgurl", "TEXT");
        e0Var.f264827c[20] = "rowid";
        e0Var.f264829e = " shakeItemID INTEGER default '0'  PRIMARY KEY ,  username TEXT,  nickname TEXT,  province TEXT,  city TEXT,  signature TEXT,  distance TEXT,  sex INTEGER,  imgstatus INTEGER,  hasHDImg INTEGER,  insertBatch INTEGER,  reserved1 INTEGER,  reserved2 INTEGER,  reserved3 TEXT,  reserved4 TEXT,  type INTEGER,  lvbuffer BLOB,  regionCode TEXT,  snsFlag INTEGER,  sns_bgurl TEXT";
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
            if (C == iHashCode) {
                try {
                    this.field_shakeItemID = cursor.getInt(i16);
                    this.f253357d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_province = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_city = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_distance = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253356J == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_imgstatus = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_hasHDImg = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_insertBatch = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_reserved1 = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_reserved2 = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_reserved3 = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_reserved4 = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_lvbuffer = cursor.getBlob(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_regionCode = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_snsFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_sns_bgurl = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeItem", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253357d) {
            contentValues.put("shakeItemID", Integer.valueOf(this.field_shakeItemID));
        }
        if (this.f253358e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253359f) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f253360g) {
            contentValues.put("province", this.field_province);
        }
        if (this.f253361h) {
            contentValues.put("city", this.field_city);
        }
        if (this.f253362i) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f253363m) {
            contentValues.put("distance", this.field_distance);
        }
        if (this.f253364n) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.f253365o) {
            contentValues.put("imgstatus", Integer.valueOf(this.field_imgstatus));
        }
        if (this.f253366p) {
            contentValues.put("hasHDImg", Integer.valueOf(this.field_hasHDImg));
        }
        if (this.f253367q) {
            contentValues.put("insertBatch", Integer.valueOf(this.field_insertBatch));
        }
        if (this.f253368r) {
            contentValues.put("reserved1", Integer.valueOf(this.field_reserved1));
        }
        if (this.f253369s) {
            contentValues.put("reserved2", Integer.valueOf(this.field_reserved2));
        }
        if (this.f253370t) {
            contentValues.put("reserved3", this.field_reserved3);
        }
        if (this.f253371u) {
            contentValues.put("reserved4", this.field_reserved4);
        }
        if (this.f253372v) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253373w) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
        }
        if (this.f253374x) {
            contentValues.put("regionCode", this.field_regionCode);
        }
        if (this.f253375y) {
            contentValues.put("snsFlag", Integer.valueOf(this.field_snsFlag));
        }
        if (this.f253376z) {
            contentValues.put("sns_bgurl", this.field_sns_bgurl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseShakeItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS shakeitem1 ( ");
        ht4.e0 e0Var = Y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : B) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeItem", "createTableSql %s", str2);
            i0Var.i("shakeitem1", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "shakeitem1", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeItem", "updateTableSql %s", str3);
            i0Var.i("shakeitem1", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_shakeItemID);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return A;
    }

    @Override // ht4.f0
    public String getTableName() {
        return A.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("shakeItemID")) {
            this.field_shakeItemID = contentValues.getAsInteger("shakeItemID").intValue();
            if (z16) {
                this.f253357d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253358e = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f253359f = true;
            }
        }
        if (contentValues.containsKey("province")) {
            this.field_province = contentValues.getAsString("province");
            if (z16) {
                this.f253360g = true;
            }
        }
        if (contentValues.containsKey("city")) {
            this.field_city = contentValues.getAsString("city");
            if (z16) {
                this.f253361h = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f253362i = true;
            }
        }
        if (contentValues.containsKey("distance")) {
            this.field_distance = contentValues.getAsString("distance");
            if (z16) {
                this.f253363m = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f253364n = true;
            }
        }
        if (contentValues.containsKey("imgstatus")) {
            this.field_imgstatus = contentValues.getAsInteger("imgstatus").intValue();
            if (z16) {
                this.f253365o = true;
            }
        }
        if (contentValues.containsKey("hasHDImg")) {
            this.field_hasHDImg = contentValues.getAsInteger("hasHDImg").intValue();
            if (z16) {
                this.f253366p = true;
            }
        }
        if (contentValues.containsKey("insertBatch")) {
            this.field_insertBatch = contentValues.getAsInteger("insertBatch").intValue();
            if (z16) {
                this.f253367q = true;
            }
        }
        if (contentValues.containsKey("reserved1")) {
            this.field_reserved1 = contentValues.getAsInteger("reserved1").intValue();
            if (z16) {
                this.f253368r = true;
            }
        }
        if (contentValues.containsKey("reserved2")) {
            this.field_reserved2 = contentValues.getAsInteger("reserved2").intValue();
            if (z16) {
                this.f253369s = true;
            }
        }
        if (contentValues.containsKey("reserved3")) {
            this.field_reserved3 = contentValues.getAsString("reserved3");
            if (z16) {
                this.f253370t = true;
            }
        }
        if (contentValues.containsKey("reserved4")) {
            this.field_reserved4 = contentValues.getAsString("reserved4");
            if (z16) {
                this.f253371u = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253372v = true;
            }
        }
        if (contentValues.containsKey("lvbuffer")) {
            this.field_lvbuffer = contentValues.getAsByteArray("lvbuffer");
            if (z16) {
                this.f253373w = true;
            }
        }
        if (contentValues.containsKey("regionCode")) {
            this.field_regionCode = contentValues.getAsString("regionCode");
            if (z16) {
                this.f253374x = true;
            }
        }
        if (contentValues.containsKey("snsFlag")) {
            this.field_snsFlag = contentValues.getAsInteger("snsFlag").intValue();
            if (z16) {
                this.f253375y = true;
            }
        }
        if (contentValues.containsKey("sns_bgurl")) {
            this.field_sns_bgurl = contentValues.getAsString("sns_bgurl");
            if (z16) {
                this.f253376z = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
