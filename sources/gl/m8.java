package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m8 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250981f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f250982g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f250983h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250984i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250985m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f250986n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f250987o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250988d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250989e = true;
    public String field_finder_username;
    public String field_openIMUsername;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMFinderInfoNew");
        f250981f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250982g = new String[0];
        f250983h = -2124225564;
        f250984i = 1804799183;
        f250985m = 108705909;
        f250986n = initAutoDBInfo(m8.class);
        f250987o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "openIMUsername";
        e0Var.f264828d.put("openIMUsername", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "openIMUsername";
        e0Var.f264827c[1] = "finder_username";
        e0Var.f264828d.put("finder_username", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " openIMUsername TEXT PRIMARY KEY ,  finder_username TEXT";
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
            if (f250983h == iHashCode) {
                try {
                    this.field_openIMUsername = cursor.getString(i16);
                    this.f250988d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMFinderInfoNew", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250984i == iHashCode) {
                try {
                    this.field_finder_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMFinderInfoNew", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250985m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250988d) {
            contentValues.put("openIMUsername", this.field_openIMUsername);
        }
        if (this.f250989e) {
            contentValues.put("finder_username", this.field_finder_username);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMFinderInfoNew", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMFinderInfoNew ( ");
        ht4.e0 e0Var = f250986n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250982g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMFinderInfoNew", "createTableSql %s", str2);
            i0Var.i("OpenIMFinderInfoNew", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMFinderInfoNew", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMFinderInfoNew", "updateTableSql %s", str3);
            i0Var.i("OpenIMFinderInfoNew", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMFinderInfoNew", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250986n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250987o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_openIMUsername;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250981f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250981f.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "openIMUsername", this.field_openIMUsername);
            oy0.f.b(jSONObject, "finder_username", this.field_finder_username);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("openIMUsername")) {
            this.field_openIMUsername = contentValues.getAsString("openIMUsername");
            if (z16) {
                this.f250988d = true;
            }
        }
        if (contentValues.containsKey("finder_username")) {
            this.field_finder_username = contentValues.getAsString("finder_username");
            if (z16) {
                this.f250989e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
