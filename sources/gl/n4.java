package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n4 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f251164f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f251165g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f251166h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251167i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251168m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f251169n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f251170o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251171d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251172e = true;
    public int field_definition;
    public long field_liveId;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveVideoDefinitionInfo");
        f251164f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251165g = new String[0];
        f251166h = -1102434521;
        f251167i = -1014418093;
        f251168m = 108705909;
        f251169n = initAutoDBInfo(n4.class);
        f251170o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "liveId";
        e0Var.f264828d.put("liveId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "liveId";
        e0Var.f264827c[1] = TPReportKeys.Common.COMMON_MEDIA_RESOLUTION;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_MEDIA_RESOLUTION, "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " liveId LONG PRIMARY KEY ,  definition INTEGER";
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
            if (f251166h == iHashCode) {
                try {
                    this.field_liveId = cursor.getLong(i16);
                    this.f251171d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251167i == iHashCode) {
                try {
                    this.field_definition = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251168m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251171d) {
            contentValues.put("liveId", Long.valueOf(this.field_liveId));
        }
        if (this.f251172e) {
            contentValues.put(TPReportKeys.Common.COMMON_MEDIA_RESOLUTION, Integer.valueOf(this.field_definition));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveVideoDefinitionInfo ( ");
        ht4.e0 e0Var = f251169n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251165g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", "createTableSql %s", str2);
            i0Var.i("FinderLiveVideoDefinitionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveVideoDefinitionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", "updateTableSql %s", str3);
            i0Var.i("FinderLiveVideoDefinitionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveVideoDefinitionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251169n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251170o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_liveId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251164f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251164f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsLong("liveId").longValue();
            if (z16) {
                this.f251171d = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_MEDIA_RESOLUTION)) {
            this.field_definition = contentValues.getAsInteger(TPReportKeys.Common.COMMON_MEDIA_RESOLUTION).intValue();
            if (z16) {
                this.f251172e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
