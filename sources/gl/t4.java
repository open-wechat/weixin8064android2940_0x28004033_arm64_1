package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.a14;
import wq4.t14;

/* loaded from: classes9.dex */
public class t4 extends ht4.f0 {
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
    public static final int f252609J;
    public static final int K;
    public static final int L;
    public static final ht4.e0 M;
    public static final kt4.e N;

    /* renamed from: u */
    public static final lt4.i0 f252610u;

    /* renamed from: v */
    public static final lt4.a f252611v;

    /* renamed from: w */
    public static final String[] f252612w;

    /* renamed from: x */
    public static final int f252613x;

    /* renamed from: y */
    public static final int f252614y;

    /* renamed from: z */
    public static final int f252615z;
    public long field_accRedDotExpStartTime;
    public a14 field_banCnt;
    public int field_businessType;
    public t14 field_businessTypeBanModel;
    public String field_dicPath;
    public a14 field_exposeCnt;
    public int field_exposeCntLimit;
    public int field_exposeCntStrategy;
    public long field_feedid;
    public String field_findTabRedDotPath;
    public String field_freqControlId;
    public boolean field_isBusinessTypeBanModel;
    public boolean field_isBusinessTypeRedDot;
    public String field_reportExtInfo;

    /* renamed from: d */
    public boolean f252616d = true;

    /* renamed from: e */
    public boolean f252617e = true;

    /* renamed from: f */
    public boolean f252618f = true;

    /* renamed from: g */
    public boolean f252619g = true;

    /* renamed from: h */
    public boolean f252620h = true;

    /* renamed from: i */
    public boolean f252621i = true;

    /* renamed from: m */
    public boolean f252622m = true;

    /* renamed from: n */
    public boolean f252623n = true;

    /* renamed from: o */
    public boolean f252624o = true;

    /* renamed from: p */
    public boolean f252625p = true;

    /* renamed from: q */
    public boolean f252626q = true;

    /* renamed from: r */
    public boolean f252627r = true;

    /* renamed from: s */
    public boolean f252628s = true;

    /* renamed from: t */
    public boolean f252629t = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderRedDotFreqControl");
        f252610u = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252611v = new lt4.a("freqControlId", "string", tableName, "");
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
        f252612w = new String[0];
        f252613x = 1742429120;
        f252614y = -807612551;
        f252615z = -672734438;
        A = 422850309;
        B = -1396384038;
        C = 1622705707;
        D = 1656024515;
        E = -1112775300;
        F = -1005824546;
        G = -491303532;
        H = -939931722;
        I = -1990893160;
        f252609J = -1278409927;
        K = 2100308635;
        L = 108705909;
        M = initAutoDBInfo(t4.class);
        N = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "freqControlId";
        e0Var.f264828d.put("freqControlId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "freqControlId";
        e0Var.f264827c[1] = "findTabRedDotPath";
        e0Var.f264828d.put("findTabRedDotPath", "TEXT");
        e0Var.f264827c[2] = "businessType";
        e0Var.f264828d.put("businessType", "INTEGER default '0' ");
        e0Var.f264827c[3] = "exposeCnt";
        e0Var.f264828d.put("exposeCnt", "BLOB");
        e0Var.f264827c[4] = "banCnt";
        e0Var.f264828d.put("banCnt", "BLOB");
        e0Var.f264827c[5] = "accRedDotExpStartTime";
        e0Var.f264828d.put("accRedDotExpStartTime", "LONG");
        e0Var.f264827c[6] = "dicPath";
        e0Var.f264828d.put("dicPath", "TEXT");
        e0Var.f264827c[7] = "isBusinessTypeRedDot";
        e0Var.f264828d.put("isBusinessTypeRedDot", "INTEGER");
        e0Var.f264827c[8] = "isBusinessTypeBanModel";
        e0Var.f264828d.put("isBusinessTypeBanModel", "INTEGER");
        e0Var.f264827c[9] = "businessTypeBanModel";
        e0Var.f264828d.put("businessTypeBanModel", "BLOB");
        e0Var.f264827c[10] = "exposeCntLimit";
        e0Var.f264828d.put("exposeCntLimit", "INTEGER");
        e0Var.f264827c[11] = "exposeCntStrategy";
        e0Var.f264828d.put("exposeCntStrategy", "INTEGER");
        e0Var.f264827c[12] = "feedid";
        e0Var.f264828d.put("feedid", "LONG");
        e0Var.f264827c[13] = "reportExtInfo";
        e0Var.f264828d.put("reportExtInfo", "TEXT");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " freqControlId TEXT PRIMARY KEY ,  findTabRedDotPath TEXT,  businessType INTEGER default '0' ,  exposeCnt BLOB,  banCnt BLOB,  accRedDotExpStartTime LONG,  dicPath TEXT,  isBusinessTypeRedDot INTEGER,  isBusinessTypeBanModel INTEGER,  businessTypeBanModel BLOB,  exposeCntLimit INTEGER,  exposeCntStrategy INTEGER,  feedid LONG,  reportExtInfo TEXT";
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
            if (f252613x == iHashCode) {
                try {
                    this.field_freqControlId = cursor.getString(i16);
                    this.f252616d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252614y == iHashCode) {
                try {
                    this.field_findTabRedDotPath = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252615z == iHashCode) {
                try {
                    this.field_businessType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_exposeCnt = (a14) new a14().parseFrom(blob);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_banCnt = (a14) new a14().parseFrom(blob2);
                    }
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_accRedDotExpStartTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_dicPath = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isBusinessTypeRedDot = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isBusinessTypeBanModel = z16;
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_businessTypeBanModel = (t14) new t14().parseFrom(blob3);
                    }
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_exposeCntLimit = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_exposeCntStrategy = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252609J == iHashCode) {
                try {
                    this.field_feedid = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_reportExtInfo = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotFreqControl", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252616d) {
            contentValues.put("freqControlId", this.field_freqControlId);
        }
        if (this.f252617e) {
            contentValues.put("findTabRedDotPath", this.field_findTabRedDotPath);
        }
        if (this.f252618f) {
            contentValues.put("businessType", Integer.valueOf(this.field_businessType));
        }
        if (this.f252619g) {
            a14 a14Var = this.field_exposeCnt;
            if (a14Var != null) {
                try {
                    contentValues.put("exposeCnt", a14Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e16.getMessage(), null);
                }
            } else {
                contentValues.put("exposeCnt", (byte[]) null);
            }
        }
        if (this.f252620h) {
            a14 a14Var2 = this.field_banCnt;
            if (a14Var2 != null) {
                try {
                    contentValues.put("banCnt", a14Var2.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e17.getMessage(), null);
                }
            } else {
                contentValues.put("banCnt", (byte[]) null);
            }
        }
        if (this.f252621i) {
            contentValues.put("accRedDotExpStartTime", Long.valueOf(this.field_accRedDotExpStartTime));
        }
        if (this.f252622m) {
            contentValues.put("dicPath", this.field_dicPath);
        }
        if (this.f252623n) {
            if (this.field_isBusinessTypeRedDot) {
                contentValues.put("isBusinessTypeRedDot", (Integer) 1);
            } else {
                contentValues.put("isBusinessTypeRedDot", (Integer) 0);
            }
        }
        if (this.f252624o) {
            if (this.field_isBusinessTypeBanModel) {
                contentValues.put("isBusinessTypeBanModel", (Integer) 1);
            } else {
                contentValues.put("isBusinessTypeBanModel", (Integer) 0);
            }
        }
        if (this.f252625p) {
            t14 t14Var = this.field_businessTypeBanModel;
            if (t14Var != null) {
                try {
                    contentValues.put("businessTypeBanModel", t14Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e18.getMessage(), null);
                }
            } else {
                contentValues.put("businessTypeBanModel", (byte[]) null);
            }
        }
        if (this.f252626q) {
            contentValues.put("exposeCntLimit", Integer.valueOf(this.field_exposeCntLimit));
        }
        if (this.f252627r) {
            contentValues.put("exposeCntStrategy", Integer.valueOf(this.field_exposeCntStrategy));
        }
        if (this.f252628s) {
            contentValues.put("feedid", Long.valueOf(this.field_feedid));
        }
        if (this.f252629t) {
            contentValues.put("reportExtInfo", this.field_reportExtInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderRedDotFreqControl ( ");
        ht4.e0 e0Var = M;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252612w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotFreqControl", "createTableSql %s", str2);
            i0Var.i("FinderRedDotFreqControl", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderRedDotFreqControl", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotFreqControl", "updateTableSql %s", str3);
            i0Var.i("FinderRedDotFreqControl", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotFreqControl", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return M;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return N;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_freqControlId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252610u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252610u.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("freqControlId")) {
            this.field_freqControlId = contentValues.getAsString("freqControlId");
            if (z16) {
                this.f252616d = true;
            }
        }
        if (contentValues.containsKey("findTabRedDotPath")) {
            this.field_findTabRedDotPath = contentValues.getAsString("findTabRedDotPath");
            if (z16) {
                this.f252617e = true;
            }
        }
        if (contentValues.containsKey("businessType")) {
            this.field_businessType = contentValues.getAsInteger("businessType").intValue();
            if (z16) {
                this.f252618f = true;
            }
        }
        if (contentValues.containsKey("exposeCnt")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("exposeCnt");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_exposeCnt = (a14) new a14().parseFrom(asByteArray);
                    if (z16) {
                        this.f252619g = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("banCnt")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("banCnt");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_banCnt = (a14) new a14().parseFrom(asByteArray2);
                    if (z16) {
                        this.f252620h = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("accRedDotExpStartTime")) {
            this.field_accRedDotExpStartTime = contentValues.getAsLong("accRedDotExpStartTime").longValue();
            if (z16) {
                this.f252621i = true;
            }
        }
        if (contentValues.containsKey("dicPath")) {
            this.field_dicPath = contentValues.getAsString("dicPath");
            if (z16) {
                this.f252622m = true;
            }
        }
        if (contentValues.containsKey("isBusinessTypeRedDot")) {
            this.field_isBusinessTypeRedDot = contentValues.getAsInteger("isBusinessTypeRedDot").intValue() != 0;
            if (z16) {
                this.f252623n = true;
            }
        }
        if (contentValues.containsKey("isBusinessTypeBanModel")) {
            this.field_isBusinessTypeBanModel = contentValues.getAsInteger("isBusinessTypeBanModel").intValue() != 0;
            if (z16) {
                this.f252624o = true;
            }
        }
        if (contentValues.containsKey("businessTypeBanModel")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("businessTypeBanModel");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_businessTypeBanModel = (t14) new t14().parseFrom(asByteArray3);
                    if (z16) {
                        this.f252625p = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotFreqControl", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("exposeCntLimit")) {
            this.field_exposeCntLimit = contentValues.getAsInteger("exposeCntLimit").intValue();
            if (z16) {
                this.f252626q = true;
            }
        }
        if (contentValues.containsKey("exposeCntStrategy")) {
            this.field_exposeCntStrategy = contentValues.getAsInteger("exposeCntStrategy").intValue();
            if (z16) {
                this.f252627r = true;
            }
        }
        if (contentValues.containsKey("feedid")) {
            this.field_feedid = contentValues.getAsLong("feedid").longValue();
            if (z16) {
                this.f252628s = true;
            }
        }
        if (contentValues.containsKey("reportExtInfo")) {
            this.field_reportExtInfo = contentValues.getAsString("reportExtInfo");
            if (z16) {
                this.f252629t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
