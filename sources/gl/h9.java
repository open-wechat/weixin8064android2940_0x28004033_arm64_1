package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h9 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f249907m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f249908n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249909o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249910p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249911q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249912r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249913s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249914t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249915u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f249916v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f249917w;
    public String field_appId;
    public long field_endTime;
    public byte[] field_launchProtoBlob;
    public long field_reportId;
    public int field_scene;
    public long field_startTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249918d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249919e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249920f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249921g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249922h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249923i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PredownloadIssueLaunchWxaAppResponse");
        f249907m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249908n = new String[]{"CREATE INDEX IF NOT EXISTS PushDuplicateLaunchWxaAppRespTableStartTimeIndex ON PredownloadIssueLaunchWxaAppResponse(startTime)", "CREATE INDEX IF NOT EXISTS PushDuplicateLaunchWxaAppRespTableEndTimeIndex ON PredownloadIssueLaunchWxaAppResponse(endTime)"};
        f249909o = 93028124;
        f249910p = 109254796;
        f249911q = -205344974;
        f249912r = -2129294769;
        f249913s = -1607243192;
        f249914t = -427040401;
        f249915u = 108705909;
        f249916v = initAutoDBInfo(h9.class);
        f249917w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[2] = "launchProtoBlob";
        e0Var.f264828d.put("launchProtoBlob", "BLOB");
        e0Var.f264827c[3] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[4] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[5] = "reportId";
        e0Var.f264828d.put("reportId", "LONG");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " appId TEXT,  scene INTEGER,  launchProtoBlob BLOB,  startTime LONG,  endTime LONG,  reportId LONG";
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
            if (f249909o == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249910p == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249911q == iHashCode) {
                try {
                    this.field_launchProtoBlob = cursor.getBlob(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249912r == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249913s == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249914t == iHashCode) {
                try {
                    this.field_reportId = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249915u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249918d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249919e) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f249920f) {
            contentValues.put("launchProtoBlob", this.field_launchProtoBlob);
        }
        if (this.f249921g) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f249922h) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
        }
        if (this.f249923i) {
            contentValues.put("reportId", Long.valueOf(this.field_reportId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PredownloadIssueLaunchWxaAppResponse ( ");
        ht4.e0 e0Var = f249916v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249908n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", "createTableSql %s", str2);
            i0Var.i("PredownloadIssueLaunchWxaAppResponse", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PredownloadIssueLaunchWxaAppResponse", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", "updateTableSql %s", str3);
            i0Var.i("PredownloadIssueLaunchWxaAppResponse", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadIssueLaunchWxaAppResponse", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249916v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249917w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249907m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249907m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249918d = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f249919e = true;
            }
        }
        if (contentValues.containsKey("launchProtoBlob")) {
            this.field_launchProtoBlob = contentValues.getAsByteArray("launchProtoBlob");
            if (z16) {
                this.f249920f = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f249921g = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f249922h = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsLong("reportId").longValue();
            if (z16) {
                this.f249923i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
