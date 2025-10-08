package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class d6 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f248918i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f248919m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248920n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248921o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248922p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248923q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f248924r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f248925s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f248926t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f248927u;
    public String field_appusername;
    public String field_rankID;
    public int field_sort;
    public int field_step;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248928d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248929e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248930f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248931g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248932h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("HardDeviceRankFollowInfo");
        f248918i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248919m = new String[0];
        f248920n = 417550839;
        f248921o = -938280377;
        f248922p = -265713450;
        f248923q = 3540684;
        f248924r = 3536286;
        f248925s = 108705909;
        f248926t = initAutoDBInfo(d6.class);
        f248927u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "appusername";
        e0Var.f264828d.put("appusername", "TEXT");
        e0Var.f264827c[1] = "rankID";
        e0Var.f264828d.put("rankID", "TEXT");
        e0Var.f264827c[2] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[3] = TPReportKeys.Common.COMMON_STEP;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_STEP, "INTEGER");
        e0Var.f264827c[4] = "sort";
        e0Var.f264828d.put("sort", "INTEGER default '0' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " appusername TEXT,  rankID TEXT,  username TEXT,  step INTEGER,  sort INTEGER default '0' ";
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
            if (f248920n == iHashCode) {
                try {
                    this.field_appusername = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248921o == iHashCode) {
                try {
                    this.field_rankID = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248922p == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248923q == iHashCode) {
                try {
                    this.field_step = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248924r == iHashCode) {
                try {
                    this.field_sort = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248925s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248928d) {
            contentValues.put("appusername", this.field_appusername);
        }
        if (this.f248929e) {
            contentValues.put("rankID", this.field_rankID);
        }
        if (this.f248930f) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f248931g) {
            contentValues.put(TPReportKeys.Common.COMMON_STEP, Integer.valueOf(this.field_step));
        }
        if (this.f248932h) {
            contentValues.put("sort", Integer.valueOf(this.field_sort));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardDeviceRankFollowInfo ( ");
        ht4.e0 e0Var = f248926t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248919m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", "createTableSql %s", str2);
            i0Var.i("HardDeviceRankFollowInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardDeviceRankFollowInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", "updateTableSql %s", str3);
            i0Var.i("HardDeviceRankFollowInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankFollowInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248926t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248927u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248918i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248918i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appusername")) {
            this.field_appusername = contentValues.getAsString("appusername");
            if (z16) {
                this.f248928d = true;
            }
        }
        if (contentValues.containsKey("rankID")) {
            this.field_rankID = contentValues.getAsString("rankID");
            if (z16) {
                this.f248929e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f248930f = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_STEP)) {
            this.field_step = contentValues.getAsInteger(TPReportKeys.Common.COMMON_STEP).intValue();
            if (z16) {
                this.f248931g = true;
            }
        }
        if (contentValues.containsKey("sort")) {
            this.field_sort = contentValues.getAsInteger("sort").intValue();
            if (z16) {
                this.f248932h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
