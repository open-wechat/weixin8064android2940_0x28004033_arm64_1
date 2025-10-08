package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h4 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249836f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249837g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249838h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249839i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249840m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249841n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249842o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249843d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249844e = true;
    public String field_dislikeBannerId;
    public long field_timestamp;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveDislikeBannerRecord");
        f249836f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249837g = new String[0];
        f249838h = 1647778220;
        f249839i = 55126294;
        f249840m = 108705909;
        f249841n = initAutoDBInfo(h4.class);
        f249842o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "dislikeBannerId";
        e0Var.f264828d.put("dislikeBannerId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "dislikeBannerId";
        e0Var.f264827c[1] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " dislikeBannerId TEXT PRIMARY KEY ,  timestamp LONG";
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
            if (f249838h == iHashCode) {
                try {
                    this.field_dislikeBannerId = cursor.getString(i16);
                    this.f249843d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249839i == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249840m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249843d) {
            contentValues.put("dislikeBannerId", this.field_dislikeBannerId);
        }
        if (this.f249844e) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveDislikeBannerRecord ( ");
        ht4.e0 e0Var = f249841n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249837g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", "createTableSql %s", str2);
            i0Var.i("FinderLiveDislikeBannerRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveDislikeBannerRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", "updateTableSql %s", str3);
            i0Var.i("FinderLiveDislikeBannerRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveDislikeBannerRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249841n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249842o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_dislikeBannerId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249836f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249836f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("dislikeBannerId")) {
            this.field_dislikeBannerId = contentValues.getAsString("dislikeBannerId");
            if (z16) {
                this.f249843d = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f249844e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
