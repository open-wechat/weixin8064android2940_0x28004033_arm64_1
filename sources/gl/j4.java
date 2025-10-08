package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j4 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250309f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f250310g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f250311h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250312i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250313m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f250314n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f250315o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250316d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250317e = true;
    public byte[] field_lastRewardInfo;
    public String field_liveId;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveLastRewardInfo");
        f250309f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250310g = new String[]{"CREATE INDEX IF NOT EXISTS FinderLiveLastRewardInfo_liveId_index ON FinderLiveLastRewardInfo(liveId)"};
        f250311h = -1102434521;
        f250312i = 1899996083;
        f250313m = 108705909;
        f250314n = initAutoDBInfo(j4.class);
        f250315o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "liveId";
        e0Var.f264828d.put("liveId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "liveId";
        e0Var.f264827c[1] = "lastRewardInfo";
        e0Var.f264828d.put("lastRewardInfo", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " liveId TEXT PRIMARY KEY ,  lastRewardInfo BLOB";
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
            if (f250311h == iHashCode) {
                try {
                    this.field_liveId = cursor.getString(i16);
                    this.f250316d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250312i == iHashCode) {
                try {
                    this.field_lastRewardInfo = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250313m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250316d) {
            contentValues.put("liveId", this.field_liveId);
        }
        if (this.f250317e) {
            contentValues.put("lastRewardInfo", this.field_lastRewardInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveLastRewardInfo ( ");
        ht4.e0 e0Var = f250314n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250310g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", "createTableSql %s", str2);
            i0Var.i("FinderLiveLastRewardInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveLastRewardInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", "updateTableSql %s", str3);
            i0Var.i("FinderLiveLastRewardInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveLastRewardInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250314n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250315o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_liveId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250309f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250309f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsString("liveId");
            if (z16) {
                this.f250316d = true;
            }
        }
        if (contentValues.containsKey("lastRewardInfo")) {
            this.field_lastRewardInfo = contentValues.getAsByteArray("lastRewardInfo");
            if (z16) {
                this.f250317e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
