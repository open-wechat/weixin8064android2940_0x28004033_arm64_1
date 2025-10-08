package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.ng2;

/* loaded from: classes2.dex */
public class p4 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final ht4.e0 G;
    public static final kt4.e H;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.i0 f251758r;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.a f251759s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f251760t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251761u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251762v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251763w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251764x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251765y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251766z;
    public String field_address;
    public ng2 field_basicInfoResponse;
    public String field_businessHour;
    public String field_categoryTips;
    public String field_fromType;
    public float field_latitude;
    public float field_longitude;
    public String field_noticeWording;
    public String field_phoneNumber;
    public String field_poiId;
    public String field_priceTips;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251767d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251768e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251769f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251770g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251771h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251772i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251773m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251774n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251775o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251776p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f251777q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderMapPoiInfo");
        f251758r = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251759s = new lt4.a("poiId", "string", tableName, "");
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
        f251760t = new String[0];
        f251761u = 106844421;
        f251762v = 426235222;
        f251763w = -673101372;
        f251764x = -1192969641;
        f251765y = -2125747167;
        f251766z = -1937827168;
        A = -1439978388;
        B = 137365935;
        C = -1244645884;
        D = -1147692044;
        E = 1374528093;
        F = 108705909;
        G = initAutoDBInfo(p4.class);
        H = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = "poiId";
        e0Var.f264828d.put("poiId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "poiId";
        e0Var.f264827c[1] = "categoryTips";
        e0Var.f264828d.put("categoryTips", "TEXT");
        e0Var.f264827c[2] = "businessHour";
        e0Var.f264828d.put("businessHour", "TEXT");
        e0Var.f264827c[3] = "phoneNumber";
        e0Var.f264828d.put("phoneNumber", "TEXT");
        e0Var.f264827c[4] = "priceTips";
        e0Var.f264828d.put("priceTips", "TEXT");
        e0Var.f264827c[5] = "noticeWording";
        e0Var.f264828d.put("noticeWording", "TEXT");
        e0Var.f264827c[6] = "latitude";
        e0Var.f264828d.put("latitude", "FLOAT");
        e0Var.f264827c[7] = "longitude";
        e0Var.f264828d.put("longitude", "FLOAT");
        e0Var.f264827c[8] = "fromType";
        e0Var.f264828d.put("fromType", "TEXT");
        e0Var.f264827c[9] = "address";
        e0Var.f264828d.put("address", "TEXT default '' ");
        e0Var.f264827c[10] = "basicInfoResponse";
        e0Var.f264828d.put("basicInfoResponse", "BLOB");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " poiId TEXT PRIMARY KEY ,  categoryTips TEXT,  businessHour TEXT,  phoneNumber TEXT,  priceTips TEXT,  noticeWording TEXT,  latitude FLOAT,  longitude FLOAT,  fromType TEXT,  address TEXT default '' ,  basicInfoResponse BLOB";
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
            if (f251761u == iHashCode) {
                try {
                    this.field_poiId = cursor.getString(i16);
                    this.f251767d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251762v == iHashCode) {
                try {
                    this.field_categoryTips = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251763w == iHashCode) {
                try {
                    this.field_businessHour = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251764x == iHashCode) {
                try {
                    this.field_phoneNumber = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251765y == iHashCode) {
                try {
                    this.field_priceTips = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251766z == iHashCode) {
                try {
                    this.field_noticeWording = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_latitude = cursor.getFloat(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_longitude = cursor.getFloat(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_fromType = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_address = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_basicInfoResponse = (ng2) new ng2().parseFrom(blob);
                    }
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMapPoiInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251767d) {
            contentValues.put("poiId", this.field_poiId);
        }
        if (this.f251768e) {
            contentValues.put("categoryTips", this.field_categoryTips);
        }
        if (this.f251769f) {
            contentValues.put("businessHour", this.field_businessHour);
        }
        if (this.f251770g) {
            contentValues.put("phoneNumber", this.field_phoneNumber);
        }
        if (this.f251771h) {
            contentValues.put("priceTips", this.field_priceTips);
        }
        if (this.f251772i) {
            contentValues.put("noticeWording", this.field_noticeWording);
        }
        if (this.f251773m) {
            contentValues.put("latitude", Float.valueOf(this.field_latitude));
        }
        if (this.f251774n) {
            contentValues.put("longitude", Float.valueOf(this.field_longitude));
        }
        if (this.f251775o) {
            contentValues.put("fromType", this.field_fromType);
        }
        if (this.field_address == null) {
            this.field_address = "";
        }
        if (this.f251776p) {
            contentValues.put("address", this.field_address);
        }
        if (this.f251777q) {
            ng2 ng2Var = this.field_basicInfoResponse;
            if (ng2Var != null) {
                try {
                    contentValues.put("basicInfoResponse", ng2Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderMapPoiInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("basicInfoResponse", (byte[]) null);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderMapPoiInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderMapPoiInfo ( ");
        ht4.e0 e0Var = G;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251760t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMapPoiInfo", "createTableSql %s", str2);
            i0Var.i("FinderMapPoiInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderMapPoiInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMapPoiInfo", "updateTableSql %s", str3);
            i0Var.i("FinderMapPoiInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMapPoiInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return G;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return H;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_poiId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251758r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251758r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("poiId")) {
            this.field_poiId = contentValues.getAsString("poiId");
            if (z16) {
                this.f251767d = true;
            }
        }
        if (contentValues.containsKey("categoryTips")) {
            this.field_categoryTips = contentValues.getAsString("categoryTips");
            if (z16) {
                this.f251768e = true;
            }
        }
        if (contentValues.containsKey("businessHour")) {
            this.field_businessHour = contentValues.getAsString("businessHour");
            if (z16) {
                this.f251769f = true;
            }
        }
        if (contentValues.containsKey("phoneNumber")) {
            this.field_phoneNumber = contentValues.getAsString("phoneNumber");
            if (z16) {
                this.f251770g = true;
            }
        }
        if (contentValues.containsKey("priceTips")) {
            this.field_priceTips = contentValues.getAsString("priceTips");
            if (z16) {
                this.f251771h = true;
            }
        }
        if (contentValues.containsKey("noticeWording")) {
            this.field_noticeWording = contentValues.getAsString("noticeWording");
            if (z16) {
                this.f251772i = true;
            }
        }
        if (contentValues.containsKey("latitude")) {
            this.field_latitude = contentValues.getAsFloat("latitude").floatValue();
            if (z16) {
                this.f251773m = true;
            }
        }
        if (contentValues.containsKey("longitude")) {
            this.field_longitude = contentValues.getAsFloat("longitude").floatValue();
            if (z16) {
                this.f251774n = true;
            }
        }
        if (contentValues.containsKey("fromType")) {
            this.field_fromType = contentValues.getAsString("fromType");
            if (z16) {
                this.f251775o = true;
            }
        }
        if (contentValues.containsKey("address")) {
            this.field_address = contentValues.getAsString("address");
            if (z16) {
                this.f251776p = true;
            }
        }
        if (contentValues.containsKey("basicInfoResponse")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("basicInfoResponse");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_basicInfoResponse = (ng2) new ng2().parseFrom(asByteArray);
                    if (z16) {
                        this.f251777q = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderMapPoiInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
