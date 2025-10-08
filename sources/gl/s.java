package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f252325n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f252326o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252327p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252328q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252329r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252330s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252331t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252332u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252333v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252334w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f252335x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f252336y;
    public String field_data;
    public int field_fetchType;
    public String field_path;
    public String field_query;
    public int field_scene;
    public long field_updateTime;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252337d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252338e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252339f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252340g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252341h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252342i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252343m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandBackgroundFetchData");
        f252325n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252326o = new String[0];
        f252327p = -265713450;
        f252328q = -1237377772;
        f252329r = -295931082;
        f252330s = 3433509;
        f252331t = 107944136;
        f252332u = 109254796;
        f252333v = 3076010;
        f252334w = 108705909;
        f252335x = initAutoDBInfo(s.class);
        f252336y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[1] = "fetchType";
        e0Var.f264828d.put("fetchType", "INTEGER");
        e0Var.f264827c[2] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[3] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[4] = "query";
        e0Var.f264828d.put("query", "TEXT");
        e0Var.f264827c[5] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[6] = "data";
        e0Var.f264828d.put("data", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " username TEXT,  fetchType INTEGER,  updateTime LONG,  path TEXT,  query TEXT,  scene INTEGER,  data TEXT";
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
            if (f252327p == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252328q == iHashCode) {
                try {
                    this.field_fetchType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252329r == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252330s == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252331t == iHashCode) {
                try {
                    this.field_query = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252332u == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252333v == iHashCode) {
                try {
                    this.field_data = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252334w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252337d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252338e) {
            contentValues.put("fetchType", Integer.valueOf(this.field_fetchType));
        }
        if (this.f252339f) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f252340g) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f252341h) {
            contentValues.put("query", this.field_query);
        }
        if (this.f252342i) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f252343m) {
            contentValues.put("data", this.field_data);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandBackgroundFetchData ( ");
        ht4.e0 e0Var = f252335x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252326o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", "createTableSql %s", str2);
            i0Var.i("AppBrandBackgroundFetchData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandBackgroundFetchData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", "updateTableSql %s", str3);
            i0Var.i("AppBrandBackgroundFetchData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandBackgroundFetchData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252335x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252336y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252325n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252325n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252337d = true;
            }
        }
        if (contentValues.containsKey("fetchType")) {
            this.field_fetchType = contentValues.getAsInteger("fetchType").intValue();
            if (z16) {
                this.f252338e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252339f = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f252340g = true;
            }
        }
        if (contentValues.containsKey("query")) {
            this.field_query = contentValues.getAsString("query");
            if (z16) {
                this.f252341h = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f252342i = true;
            }
        }
        if (contentValues.containsKey("data")) {
            this.field_data = contentValues.getAsString("data");
            if (z16) {
                this.f252343m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
