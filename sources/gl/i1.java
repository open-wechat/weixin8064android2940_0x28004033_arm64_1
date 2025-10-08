package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class i1 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f249988o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f249989p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f249990q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f249991r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249992s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249993t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249994u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249995v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249996w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249997x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249998y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249999z;
    public long field_biz;
    public long field_idx;
    public int field_itemShowType;
    public long field_mid;
    public String field_screenshotMd5;
    public String field_screenshotPath;
    public long field_screenshotTime;
    public String field_url;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250000d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250001e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250002f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250003g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250004h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250005i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250006m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250007n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizScreenshotInfo");
        f249988o = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249989p = new lt4.a("screenshotPath", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249990q = new lt4.a("screenshotTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249991r = new String[0];
        f249992s = 1784145464;
        f249993t = -525976917;
        f249994u = 116079;
        f249995v = -525850285;
        f249996w = 97555;
        f249997x = 108104;
        f249998y = 104125;
        f249999z = 289616906;
        A = 108705909;
        B = initAutoDBInfo(i1.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "screenshotMd5";
        e0Var.f264828d.put("screenshotMd5", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "screenshotMd5";
        e0Var.f264827c[1] = "screenshotPath";
        e0Var.f264828d.put("screenshotPath", "TEXT");
        e0Var.f264827c[2] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[3] = "screenshotTime";
        e0Var.f264828d.put("screenshotTime", "LONG");
        e0Var.f264827c[4] = "biz";
        e0Var.f264828d.put("biz", "LONG");
        e0Var.f264827c[5] = "mid";
        e0Var.f264828d.put("mid", "LONG");
        e0Var.f264827c[6] = "idx";
        e0Var.f264828d.put("idx", "LONG");
        e0Var.f264827c[7] = "itemShowType";
        e0Var.f264828d.put("itemShowType", "INTEGER");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " screenshotMd5 TEXT PRIMARY KEY ,  screenshotPath TEXT,  url TEXT,  screenshotTime LONG,  biz LONG,  mid LONG,  idx LONG,  itemShowType INTEGER";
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
            if (f249992s == iHashCode) {
                try {
                    this.field_screenshotMd5 = cursor.getString(i16);
                    this.f250000d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249993t == iHashCode) {
                try {
                    this.field_screenshotPath = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249994u == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249995v == iHashCode) {
                try {
                    this.field_screenshotTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249996w == iHashCode) {
                try {
                    this.field_biz = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249997x == iHashCode) {
                try {
                    this.field_mid = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249998y == iHashCode) {
                try {
                    this.field_idx = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249999z == iHashCode) {
                try {
                    this.field_itemShowType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizScreenshotInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250000d) {
            contentValues.put("screenshotMd5", this.field_screenshotMd5);
        }
        if (this.f250001e) {
            contentValues.put("screenshotPath", this.field_screenshotPath);
        }
        if (this.f250002f) {
            contentValues.put("url", this.field_url);
        }
        if (this.f250003g) {
            contentValues.put("screenshotTime", Long.valueOf(this.field_screenshotTime));
        }
        if (this.f250004h) {
            contentValues.put("biz", Long.valueOf(this.field_biz));
        }
        if (this.f250005i) {
            contentValues.put("mid", Long.valueOf(this.field_mid));
        }
        if (this.f250006m) {
            contentValues.put("idx", Long.valueOf(this.field_idx));
        }
        if (this.f250007n) {
            contentValues.put("itemShowType", Integer.valueOf(this.field_itemShowType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizScreenshotInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizScreenshotInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249991r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizScreenshotInfo", "createTableSql %s", str2);
            i0Var.i("BizScreenshotInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizScreenshotInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizScreenshotInfo", "updateTableSql %s", str3);
            i0Var.i("BizScreenshotInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizScreenshotInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_screenshotMd5;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249988o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249988o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("screenshotMd5")) {
            this.field_screenshotMd5 = contentValues.getAsString("screenshotMd5");
            if (z16) {
                this.f250000d = true;
            }
        }
        if (contentValues.containsKey("screenshotPath")) {
            this.field_screenshotPath = contentValues.getAsString("screenshotPath");
            if (z16) {
                this.f250001e = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f250002f = true;
            }
        }
        if (contentValues.containsKey("screenshotTime")) {
            this.field_screenshotTime = contentValues.getAsLong("screenshotTime").longValue();
            if (z16) {
                this.f250003g = true;
            }
        }
        if (contentValues.containsKey("biz")) {
            this.field_biz = contentValues.getAsLong("biz").longValue();
            if (z16) {
                this.f250004h = true;
            }
        }
        if (contentValues.containsKey("mid")) {
            this.field_mid = contentValues.getAsLong("mid").longValue();
            if (z16) {
                this.f250005i = true;
            }
        }
        if (contentValues.containsKey("idx")) {
            this.field_idx = contentValues.getAsLong("idx").longValue();
            if (z16) {
                this.f250006m = true;
            }
        }
        if (contentValues.containsKey("itemShowType")) {
            this.field_itemShowType = contentValues.getAsInteger("itemShowType").intValue();
            if (z16) {
                this.f250007n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
