package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class g3 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249612f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249613g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249614h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249615i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249616m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249617n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249618o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249619d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249620e = true;
    public int field_configId;
    public String field_value;

    static {
        lt4.i0 i0Var = new lt4.i0("FavConfigInfo");
        f249612f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249613g = new String[0];
        f249614h = -580140035;
        f249615i = 111972721;
        f249616m = 108705909;
        f249617n = initAutoDBInfo(g3.class);
        f249618o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "configId";
        e0Var.f264828d.put("configId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "configId";
        e0Var.f264827c[1] = "value";
        e0Var.f264828d.put("value", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " configId INTEGER PRIMARY KEY ,  value TEXT";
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
            if (f249614h == iHashCode) {
                try {
                    this.field_configId = cursor.getInt(i16);
                    this.f249619d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavConfigInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249615i == iHashCode) {
                try {
                    this.field_value = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavConfigInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249616m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249619d) {
            contentValues.put("configId", Integer.valueOf(this.field_configId));
        }
        if (this.f249620e) {
            contentValues.put("value", this.field_value);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavConfigInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavConfigInfo ( ");
        ht4.e0 e0Var = f249617n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249613g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavConfigInfo", "createTableSql %s", str2);
            i0Var.i("FavConfigInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavConfigInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavConfigInfo", "updateTableSql %s", str3);
            i0Var.i("FavConfigInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavConfigInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249617n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249618o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_configId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249612f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249612f.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "configId", Integer.valueOf(this.field_configId));
            oy0.f.b(jSONObject, "value", this.field_value);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("configId")) {
            this.field_configId = contentValues.getAsInteger("configId").intValue();
            if (z16) {
                this.f249619d = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsString("value");
            if (z16) {
                this.f249620e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
