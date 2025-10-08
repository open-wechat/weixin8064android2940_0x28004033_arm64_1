package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l8 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250803f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f250804g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f250805h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250806i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250807m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f250808n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f250809o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250810d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250811e = true;
    public String field_content;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMArchive");
        f250803f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250804g = new String[0];
        f250805h = -265713450;
        f250806i = 951530617;
        f250807m = 108705909;
        f250808n = initAutoDBInfo(l8.class);
        f250809o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  content TEXT";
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
            if (f250805h == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f250810d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMArchive", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250806i == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMArchive", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250807m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250810d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f250811e) {
            contentValues.put("content", this.field_content);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMArchive", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMArchive ( ");
        ht4.e0 e0Var = f250808n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250804g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMArchive", "createTableSql %s", str2);
            i0Var.i("OpenIMArchive", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMArchive", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMArchive", "updateTableSql %s", str3);
            i0Var.i("OpenIMArchive", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMArchive", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250808n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250809o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250803f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250803f.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "content", this.field_content);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f250810d = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250811e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
