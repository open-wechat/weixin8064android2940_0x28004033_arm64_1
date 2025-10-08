package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y4 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final ht4.e0 C;
    public static final kt4.e D;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f253760o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f253761p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f253762q;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.a f253763r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f253764s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253765t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253766u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253767v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253768w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253769x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253770y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253771z;
    public int field_businessId;
    public int field_completePlayCnt;
    public long field_courseId;
    public long field_feedId;
    public int field_maxProgress;
    public long field_playTimeMs;
    public int field_progress;
    public float field_speedRatio;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253772d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253773e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253774f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253775g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253776h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253777i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253778m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253779n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderVideoState");
        f253760o = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253761p = new lt4.a("businessId", "int", tableName, "");
        f253762q = new lt4.a("feedId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253763r = new lt4.a("courseId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253764s = new String[]{"CREATE INDEX IF NOT EXISTS FinderVideoState_businessId_index ON FinderVideoState(businessId)", "CREATE INDEX IF NOT EXISTS FinderVideoState_feedId_index ON FinderVideoState(feedId)", "CREATE INDEX IF NOT EXISTS FinderVideoState_courseId_index ON FinderVideoState(courseId)"};
        f253765t = 1702091003;
        f253766u = -1278410919;
        f253767v = -1001078227;
        f253768w = 1601576359;
        f253769x = 619738116;
        f253770y = -368357738;
        f253771z = 1031219121;
        A = 1017218588;
        B = 108705909;
        C = initAutoDBInfo(y4.class);
        D = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "businessId";
        e0Var.f264828d.put("businessId", "INTEGER default '0' ");
        e0Var.f264827c[1] = "feedId";
        e0Var.f264828d.put("feedId", "LONG default '0' ");
        e0Var.f264827c[2] = "progress";
        e0Var.f264828d.put("progress", "INTEGER default '0' ");
        e0Var.f264827c[3] = "playTimeMs";
        e0Var.f264828d.put("playTimeMs", "LONG default '0' ");
        e0Var.f264827c[4] = "speedRatio";
        e0Var.f264828d.put("speedRatio", "FLOAT default '0' ");
        e0Var.f264827c[5] = "courseId";
        e0Var.f264828d.put("courseId", "LONG default '0' ");
        e0Var.f264827c[6] = "maxProgress";
        e0Var.f264828d.put("maxProgress", "INTEGER default '0' ");
        e0Var.f264827c[7] = "completePlayCnt";
        e0Var.f264828d.put("completePlayCnt", "INTEGER default '0' ");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " businessId INTEGER default '0' ,  feedId LONG default '0' ,  progress INTEGER default '0' ,  playTimeMs LONG default '0' ,  speedRatio FLOAT default '0' ,  courseId LONG default '0' ,  maxProgress INTEGER default '0' ,  completePlayCnt INTEGER default '0' ";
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
            if (f253765t == iHashCode) {
                try {
                    this.field_businessId = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253766u == iHashCode) {
                try {
                    this.field_feedId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253767v == iHashCode) {
                try {
                    this.field_progress = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253768w == iHashCode) {
                try {
                    this.field_playTimeMs = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253769x == iHashCode) {
                try {
                    this.field_speedRatio = cursor.getFloat(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253770y == iHashCode) {
                try {
                    this.field_courseId = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253771z == iHashCode) {
                try {
                    this.field_maxProgress = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_completePlayCnt = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderVideoState", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253772d) {
            contentValues.put("businessId", Integer.valueOf(this.field_businessId));
        }
        if (this.f253773e) {
            contentValues.put("feedId", Long.valueOf(this.field_feedId));
        }
        if (this.f253774f) {
            contentValues.put("progress", Integer.valueOf(this.field_progress));
        }
        if (this.f253775g) {
            contentValues.put("playTimeMs", Long.valueOf(this.field_playTimeMs));
        }
        if (this.f253776h) {
            contentValues.put("speedRatio", Float.valueOf(this.field_speedRatio));
        }
        if (this.f253777i) {
            contentValues.put("courseId", Long.valueOf(this.field_courseId));
        }
        if (this.f253778m) {
            contentValues.put("maxProgress", Integer.valueOf(this.field_maxProgress));
        }
        if (this.f253779n) {
            contentValues.put("completePlayCnt", Integer.valueOf(this.field_completePlayCnt));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderVideoState", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderVideoState ( ");
        ht4.e0 e0Var = C;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253764s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderVideoState", "createTableSql %s", str2);
            i0Var.i("FinderVideoState", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderVideoState", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderVideoState", "updateTableSql %s", str3);
            i0Var.i("FinderVideoState", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderVideoState", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return C;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return D;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253760o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253760o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("businessId")) {
            this.field_businessId = contentValues.getAsInteger("businessId").intValue();
            if (z16) {
                this.f253772d = true;
            }
        }
        if (contentValues.containsKey("feedId")) {
            this.field_feedId = contentValues.getAsLong("feedId").longValue();
            if (z16) {
                this.f253773e = true;
            }
        }
        if (contentValues.containsKey("progress")) {
            this.field_progress = contentValues.getAsInteger("progress").intValue();
            if (z16) {
                this.f253774f = true;
            }
        }
        if (contentValues.containsKey("playTimeMs")) {
            this.field_playTimeMs = contentValues.getAsLong("playTimeMs").longValue();
            if (z16) {
                this.f253775g = true;
            }
        }
        if (contentValues.containsKey("speedRatio")) {
            this.field_speedRatio = contentValues.getAsFloat("speedRatio").floatValue();
            if (z16) {
                this.f253776h = true;
            }
        }
        if (contentValues.containsKey("courseId")) {
            this.field_courseId = contentValues.getAsLong("courseId").longValue();
            if (z16) {
                this.f253777i = true;
            }
        }
        if (contentValues.containsKey("maxProgress")) {
            this.field_maxProgress = contentValues.getAsInteger("maxProgress").intValue();
            if (z16) {
                this.f253778m = true;
            }
        }
        if (contentValues.containsKey("completePlayCnt")) {
            this.field_completePlayCnt = contentValues.getAsInteger("completePlayCnt").intValue();
            if (z16) {
                this.f253779n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
