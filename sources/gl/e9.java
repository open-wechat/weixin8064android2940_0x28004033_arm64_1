package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e9 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f249196n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f249197o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249198p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249199q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249200r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249201s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249202t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249203u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249204v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249205w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f249206x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f249207y;
    public String field_appId;
    public String field_cgiList;
    public long field_endTime;
    public int field_reportId;
    public String field_sceneList;
    public long field_startTime;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249208d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249209e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249210f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249211g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249212h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249213i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249214m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PredownloadBlockCgiRequest");
        f249196n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249197o = new String[]{"CREATE INDEX IF NOT EXISTS PredownloadBlockCgiRequestAppIDIndex ON PredownloadBlockCgiRequest(appId)", "CREATE INDEX IF NOT EXISTS PredownloadBlockCgiRequestStartTimeIndex ON PredownloadBlockCgiRequest(startTime)", "CREATE INDEX IF NOT EXISTS PredownloadBlockCgiRequestEndTimeIndex ON PredownloadBlockCgiRequest(endTime)"};
        f249198p = -265713450;
        f249199q = 93028124;
        f249200r = -2129294769;
        f249201s = -1607243192;
        f249202t = 1729107786;
        f249203u = 716692163;
        f249204v = -427040401;
        f249205w = 108705909;
        f249206x = initAutoDBInfo(e9.class);
        f249207y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[3] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[4] = "sceneList";
        e0Var.f264828d.put("sceneList", "TEXT");
        e0Var.f264827c[5] = "cgiList";
        e0Var.f264828d.put("cgiList", "TEXT");
        e0Var.f264827c[6] = "reportId";
        e0Var.f264828d.put("reportId", "INTEGER");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  appId TEXT,  startTime LONG,  endTime LONG,  sceneList TEXT,  cgiList TEXT,  reportId INTEGER";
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
            if (f249198p == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f249208d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249199q == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249200r == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249201s == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249202t == iHashCode) {
                try {
                    this.field_sceneList = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249203u == iHashCode) {
                try {
                    this.field_cgiList = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249204v == iHashCode) {
                try {
                    this.field_reportId = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadBlockCgiRequest", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249205w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249208d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249209e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249210f) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f249211g) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
        }
        if (this.f249212h) {
            contentValues.put("sceneList", this.field_sceneList);
        }
        if (this.f249213i) {
            contentValues.put("cgiList", this.field_cgiList);
        }
        if (this.f249214m) {
            contentValues.put("reportId", Integer.valueOf(this.field_reportId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePredownloadBlockCgiRequest", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PredownloadBlockCgiRequest ( ");
        ht4.e0 e0Var = f249206x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249197o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadBlockCgiRequest", "createTableSql %s", str2);
            i0Var.i("PredownloadBlockCgiRequest", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PredownloadBlockCgiRequest", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadBlockCgiRequest", "updateTableSql %s", str3);
            i0Var.i("PredownloadBlockCgiRequest", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadBlockCgiRequest", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249206x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249207y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249196n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249196n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249208d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249209e = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f249210f = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f249211g = true;
            }
        }
        if (contentValues.containsKey("sceneList")) {
            this.field_sceneList = contentValues.getAsString("sceneList");
            if (z16) {
                this.f249212h = true;
            }
        }
        if (contentValues.containsKey("cgiList")) {
            this.field_cgiList = contentValues.getAsString("cgiList");
            if (z16) {
                this.f249213i = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsInteger("reportId").intValue();
            if (z16) {
                this.f249214m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
