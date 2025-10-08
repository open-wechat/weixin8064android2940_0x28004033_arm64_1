package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m5 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f250913f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f250914g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f250915h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250916i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250917m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f250918n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f250919o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250920d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250921e = true;
    public String field_key;
    public byte[] field_value;

    static {
        lt4.i0 i0Var = new lt4.i0("GamePBCache");
        f250913f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250914g = new String[0];
        f250915h = 106079;
        f250916i = 111972721;
        f250917m = 108705909;
        f250918n = initAutoDBInfo(m5.class);
        f250919o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "value";
        e0Var.f264828d.put("value", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  value BLOB";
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
            if (f250915h == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f250920d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGamePBCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250916i == iHashCode) {
                try {
                    this.field_value = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGamePBCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250917m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250920d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f250921e) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGamePBCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GamePBCache ( ");
        ht4.e0 e0Var = f250918n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250914g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGamePBCache", "createTableSql %s", str2);
            i0Var.i("GamePBCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GamePBCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGamePBCache", "updateTableSql %s", str3);
            i0Var.i("GamePBCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGamePBCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250918n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250919o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250913f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250913f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f250920d = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsByteArray("value");
            if (z16) {
                this.f250921e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
