package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f249266n;

    /* renamed from: o */
    public static final String[] f249267o;

    /* renamed from: p */
    public static final int f249268p;

    /* renamed from: q */
    public static final int f249269q;

    /* renamed from: r */
    public static final int f249270r;

    /* renamed from: s */
    public static final int f249271s;

    /* renamed from: t */
    public static final int f249272t;

    /* renamed from: u */
    public static final int f249273u;

    /* renamed from: v */
    public static final int f249274v;

    /* renamed from: w */
    public static final int f249275w;

    /* renamed from: x */
    public static final ht4.e0 f249276x;

    /* renamed from: y */
    public static final kt4.e f249277y;
    public String field_cacheKey;
    public long field_canvasId;
    public String field_canvasXml;
    public long field_createTime;
    public String field_dynamicInfo;
    public int field_source;
    public String field_uxInfo;

    /* renamed from: d */
    public boolean f249278d = true;

    /* renamed from: e */
    public boolean f249279e = true;

    /* renamed from: f */
    public boolean f249280f = true;

    /* renamed from: g */
    public boolean f249281g = true;

    /* renamed from: h */
    public boolean f249282h = true;

    /* renamed from: i */
    public boolean f249283i = true;

    /* renamed from: m */
    public boolean f249284m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AdCanvasCacheInfo");
        f249266n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249267o = new String[0];
        f249268p = -433508483;
        f249269q = -105740141;
        f249270r = 1017037727;
        f249271s = 1369213417;
        f249272t = -896505829;
        f249273u = -832250383;
        f249274v = -258997875;
        f249275w = 108705909;
        f249276x = initAutoDBInfo(f.class);
        f249277y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "cacheKey";
        e0Var.f264828d.put("cacheKey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "cacheKey";
        e0Var.f264827c[1] = "canvasId";
        e0Var.f264828d.put("canvasId", "LONG");
        e0Var.f264827c[2] = "canvasXml";
        e0Var.f264828d.put("canvasXml", "TEXT");
        e0Var.f264827c[3] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[4] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER");
        e0Var.f264827c[5] = "uxInfo";
        e0Var.f264828d.put("uxInfo", "TEXT");
        e0Var.f264827c[6] = "dynamicInfo";
        e0Var.f264828d.put("dynamicInfo", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " cacheKey TEXT PRIMARY KEY ,  canvasId LONG,  canvasXml TEXT,  createTime LONG,  source INTEGER,  uxInfo TEXT,  dynamicInfo TEXT";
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
            if (f249268p == iHashCode) {
                try {
                    this.field_cacheKey = cursor.getString(i16);
                    this.f249278d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249269q == iHashCode) {
                try {
                    this.field_canvasId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249270r == iHashCode) {
                try {
                    this.field_canvasXml = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249271s == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249272t == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249273u == iHashCode) {
                try {
                    this.field_uxInfo = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249274v == iHashCode) {
                try {
                    this.field_dynamicInfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdCanvasCacheInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249275w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249278d) {
            contentValues.put("cacheKey", this.field_cacheKey);
        }
        if (this.f249279e) {
            contentValues.put("canvasId", Long.valueOf(this.field_canvasId));
        }
        if (this.f249280f) {
            contentValues.put("canvasXml", this.field_canvasXml);
        }
        if (this.f249281g) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f249282h) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
        }
        if (this.f249283i) {
            contentValues.put("uxInfo", this.field_uxInfo);
        }
        if (this.f249284m) {
            contentValues.put("dynamicInfo", this.field_dynamicInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAdCanvasCacheInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AdCanvasCacheInfo ( ");
        ht4.e0 e0Var = f249276x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249267o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdCanvasCacheInfo", "createTableSql %s", str2);
            i0Var.i("AdCanvasCacheInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AdCanvasCacheInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdCanvasCacheInfo", "updateTableSql %s", str3);
            i0Var.i("AdCanvasCacheInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdCanvasCacheInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249276x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249277y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_cacheKey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249266n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249266n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("cacheKey")) {
            this.field_cacheKey = contentValues.getAsString("cacheKey");
            if (z16) {
                this.f249278d = true;
            }
        }
        if (contentValues.containsKey("canvasId")) {
            this.field_canvasId = contentValues.getAsLong("canvasId").longValue();
            if (z16) {
                this.f249279e = true;
            }
        }
        if (contentValues.containsKey("canvasXml")) {
            this.field_canvasXml = contentValues.getAsString("canvasXml");
            if (z16) {
                this.f249280f = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f249281g = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.f249282h = true;
            }
        }
        if (contentValues.containsKey("uxInfo")) {
            this.field_uxInfo = contentValues.getAsString("uxInfo");
            if (z16) {
                this.f249283i = true;
            }
        }
        if (contentValues.containsKey("dynamicInfo")) {
            this.field_dynamicInfo = contentValues.getAsString("dynamicInfo");
            if (z16) {
                this.f249284m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
