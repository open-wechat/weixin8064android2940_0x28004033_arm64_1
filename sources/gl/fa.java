package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fa extends ht4.f0 {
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
    public static final int f249480J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final ht4.e0 N;
    public static final kt4.e P;

    /* renamed from: v */
    public static final lt4.i0 f249481v;

    /* renamed from: w */
    public static final String[] f249482w;

    /* renamed from: x */
    public static final int f249483x;

    /* renamed from: y */
    public static final int f249484y;

    /* renamed from: z */
    public static final int f249485z;
    public String field_cacheVideo;
    public long field_finderCheckTime;
    public byte[] field_finderObject;
    public String field_imageBgUrl;
    public boolean field_isLike;
    public String field_localImage;
    public String field_localThumb;
    public String field_localVideo;
    public long field_size;
    public long field_snsBgId;
    public boolean field_success;
    public String field_thumbUrl;
    public int field_type;
    public String field_userName;
    public String field_videoBgUrl;

    /* renamed from: d */
    public boolean f249486d = true;

    /* renamed from: e */
    public boolean f249487e = true;

    /* renamed from: f */
    public boolean f249488f = true;

    /* renamed from: g */
    public boolean f249489g = true;

    /* renamed from: h */
    public boolean f249490h = true;

    /* renamed from: i */
    public boolean f249491i = true;

    /* renamed from: m */
    public boolean f249492m = true;

    /* renamed from: n */
    public boolean f249493n = true;

    /* renamed from: o */
    public boolean f249494o = true;

    /* renamed from: p */
    public boolean f249495p = true;

    /* renamed from: q */
    public boolean f249496q = true;

    /* renamed from: r */
    public boolean f249497r = true;

    /* renamed from: s */
    public boolean f249498s = true;

    /* renamed from: t */
    public boolean f249499t = true;

    /* renamed from: u */
    public boolean f249500u = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsCover");
        f249481v = i0Var;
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
        f249482w = new String[0];
        f249483x = -266666762;
        f249484y = 3575610;
        f249485z = -2053780008;
        A = 1566917561;
        B = -1469962673;
        C = -1645039825;
        D = 1293208875;
        E = 1283179696;
        F = 1295069136;
        G = 20436505;
        H = 463590149;
        I = 87579247;
        f249480J = -1867169789;
        K = -1180333087;
        L = 3530753;
        M = 108705909;
        N = initAutoDBInfo(fa.class);
        P = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[2] = "snsBgId";
        e0Var.f264828d.put("snsBgId", "LONG");
        e0Var.f264827c[3] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[4] = "imageBgUrl";
        e0Var.f264828d.put("imageBgUrl", "TEXT");
        e0Var.f264827c[5] = "videoBgUrl";
        e0Var.f264828d.put("videoBgUrl", "TEXT");
        e0Var.f264827c[6] = "localThumb";
        e0Var.f264828d.put("localThumb", "TEXT");
        e0Var.f264827c[7] = "localImage";
        e0Var.f264828d.put("localImage", "TEXT");
        e0Var.f264827c[8] = "localVideo";
        e0Var.f264828d.put("localVideo", "TEXT");
        e0Var.f264827c[9] = "cacheVideo";
        e0Var.f264828d.put("cacheVideo", "TEXT");
        e0Var.f264827c[10] = d4.COL_FINDEROBJECT;
        e0Var.f264828d.put(d4.COL_FINDEROBJECT, "BLOB");
        e0Var.f264827c[11] = "finderCheckTime";
        e0Var.f264828d.put("finderCheckTime", "LONG");
        e0Var.f264827c[12] = oa.b.SUCCESS;
        e0Var.f264828d.put(oa.b.SUCCESS, "INTEGER default 'false' ");
        e0Var.f264827c[13] = "isLike";
        e0Var.f264828d.put("isLike", "INTEGER default 'false' ");
        e0Var.f264827c[14] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " userName TEXT default ''  PRIMARY KEY ,  type INTEGER,  snsBgId LONG,  thumbUrl TEXT,  imageBgUrl TEXT,  videoBgUrl TEXT,  localThumb TEXT,  localImage TEXT,  localVideo TEXT,  cacheVideo TEXT,  finderObject BLOB,  finderCheckTime LONG,  success INTEGER default 'false' ,  isLike INTEGER default 'false' ,  size LONG";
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
            if (f249483x == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f249486d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249484y == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249485z == iHashCode) {
                try {
                    this.field_snsBgId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_imageBgUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_videoBgUrl = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_localThumb = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_localImage = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_localVideo = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_cacheVideo = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_finderObject = cursor.getBlob(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_finderCheckTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249480J == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_success = z16;
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isLike = z16;
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsCover", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_userName == null) {
            this.field_userName = "";
        }
        if (this.f249486d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f249487e) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249488f) {
            contentValues.put("snsBgId", Long.valueOf(this.field_snsBgId));
        }
        if (this.f249489g) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.f249490h) {
            contentValues.put("imageBgUrl", this.field_imageBgUrl);
        }
        if (this.f249491i) {
            contentValues.put("videoBgUrl", this.field_videoBgUrl);
        }
        if (this.f249492m) {
            contentValues.put("localThumb", this.field_localThumb);
        }
        if (this.f249493n) {
            contentValues.put("localImage", this.field_localImage);
        }
        if (this.f249494o) {
            contentValues.put("localVideo", this.field_localVideo);
        }
        if (this.f249495p) {
            contentValues.put("cacheVideo", this.field_cacheVideo);
        }
        if (this.f249496q) {
            contentValues.put(d4.COL_FINDEROBJECT, this.field_finderObject);
        }
        if (this.f249497r) {
            contentValues.put("finderCheckTime", Long.valueOf(this.field_finderCheckTime));
        }
        if (this.f249498s) {
            if (this.field_success) {
                contentValues.put(oa.b.SUCCESS, (Integer) 1);
            } else {
                contentValues.put(oa.b.SUCCESS, (Integer) 0);
            }
        }
        if (this.f249499t) {
            if (this.field_isLike) {
                contentValues.put("isLike", (Integer) 1);
            } else {
                contentValues.put("isLike", (Integer) 0);
            }
        }
        if (this.f249500u) {
            contentValues.put("size", Long.valueOf(this.field_size));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsCover", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsCover ( ");
        ht4.e0 e0Var = N;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249482w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsCover", "createTableSql %s", str2);
            i0Var.i("SnsCover", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsCover", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsCover", "updateTableSql %s", str3);
            i0Var.i("SnsCover", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsCover", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return N;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return P;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249481v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249481v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f249486d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249487e = true;
            }
        }
        if (contentValues.containsKey("snsBgId")) {
            this.field_snsBgId = contentValues.getAsLong("snsBgId").longValue();
            if (z16) {
                this.f249488f = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f249489g = true;
            }
        }
        if (contentValues.containsKey("imageBgUrl")) {
            this.field_imageBgUrl = contentValues.getAsString("imageBgUrl");
            if (z16) {
                this.f249490h = true;
            }
        }
        if (contentValues.containsKey("videoBgUrl")) {
            this.field_videoBgUrl = contentValues.getAsString("videoBgUrl");
            if (z16) {
                this.f249491i = true;
            }
        }
        if (contentValues.containsKey("localThumb")) {
            this.field_localThumb = contentValues.getAsString("localThumb");
            if (z16) {
                this.f249492m = true;
            }
        }
        if (contentValues.containsKey("localImage")) {
            this.field_localImage = contentValues.getAsString("localImage");
            if (z16) {
                this.f249493n = true;
            }
        }
        if (contentValues.containsKey("localVideo")) {
            this.field_localVideo = contentValues.getAsString("localVideo");
            if (z16) {
                this.f249494o = true;
            }
        }
        if (contentValues.containsKey("cacheVideo")) {
            this.field_cacheVideo = contentValues.getAsString("cacheVideo");
            if (z16) {
                this.f249495p = true;
            }
        }
        if (contentValues.containsKey(d4.COL_FINDEROBJECT)) {
            this.field_finderObject = contentValues.getAsByteArray(d4.COL_FINDEROBJECT);
            if (z16) {
                this.f249496q = true;
            }
        }
        if (contentValues.containsKey("finderCheckTime")) {
            this.field_finderCheckTime = contentValues.getAsLong("finderCheckTime").longValue();
            if (z16) {
                this.f249497r = true;
            }
        }
        if (contentValues.containsKey(oa.b.SUCCESS)) {
            this.field_success = contentValues.getAsInteger(oa.b.SUCCESS).intValue() != 0;
            if (z16) {
                this.f249498s = true;
            }
        }
        if (contentValues.containsKey("isLike")) {
            this.field_isLike = contentValues.getAsInteger("isLike").intValue() != 0;
            if (z16) {
                this.f249499t = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f249500u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
