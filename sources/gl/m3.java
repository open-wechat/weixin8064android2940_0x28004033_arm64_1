package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m3 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250882f;

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.a f250883g;

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.a f250884h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f250885i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250886m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250887n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250888o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250889p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250890q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250891d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250892e = true;
    public int field_id;
    public String field_name;

    static {
        lt4.i0 i0Var = new lt4.i0("FavTagInfo");
        f250882f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250883g = new lt4.a(d4.COL_ID, "int", tableName, "");
        f250884h = new lt4.a(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "string", tableName, "");
        f250885i = new String[]{"CREATE INDEX IF NOT EXISTS FavTagInfo_id ON FavTagInfo(id)", "CREATE INDEX IF NOT EXISTS FavTagInfo_name ON FavTagInfo(name)"};
        f250886m = 3355;
        f250887n = 3373707;
        f250888o = 108705909;
        f250889p = initAutoDBInfo(m3.class);
        f250890q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "INTEGER");
        e0Var.f264827c[1] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " id INTEGER,  name TEXT";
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
            if (f250886m == iHashCode) {
                try {
                    this.field_id = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavTagInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250887n == iHashCode) {
                try {
                    this.field_name = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavTagInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250888o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250891d) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.field_id));
        }
        if (this.f250892e) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavTagInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavTagInfo ( ");
        ht4.e0 e0Var = f250889p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250885i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavTagInfo", "createTableSql %s", str2);
            i0Var.i("FavTagInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavTagInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavTagInfo", "updateTableSql %s", str3);
            i0Var.i("FavTagInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavTagInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250889p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250890q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250882f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250882f.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_ID, Integer.valueOf(this.field_id));
            oy0.f.b(jSONObject, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsInteger(d4.COL_ID).intValue();
            if (z16) {
                this.f250891d = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            this.field_name = contentValues.getAsString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (z16) {
                this.f250892e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
