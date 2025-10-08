package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s5 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f252424f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f252425g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f252426h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252427i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252428m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f252429n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f252430o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252431d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252432e = true;
    public byte[] field_cache;
    public String field_reqType;

    static {
        lt4.i0 i0Var = new lt4.i0("GetEmotionStoreRecListCache");
        f252424f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252425g = new String[0];
        f252426h = 1094728952;
        f252427i = 94416770;
        f252428m = 108705909;
        f252429n = initAutoDBInfo(s5.class);
        f252430o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "reqType";
        e0Var.f264828d.put("reqType", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "reqType";
        e0Var.f264827c[1] = "cache";
        e0Var.f264828d.put("cache", "BLOB default '' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " reqType TEXT PRIMARY KEY ,  cache BLOB default '' ";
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
            if (f252426h == iHashCode) {
                try {
                    this.field_reqType = cursor.getString(i16);
                    this.f252431d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252427i == iHashCode) {
                try {
                    this.field_cache = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252428m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252431d) {
            contentValues.put("reqType", this.field_reqType);
        }
        if (this.f252432e) {
            contentValues.put("cache", this.field_cache);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GetEmotionStoreRecListCache ( ");
        ht4.e0 e0Var = f252429n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252425g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", "createTableSql %s", str2);
            i0Var.i("GetEmotionStoreRecListCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GetEmotionStoreRecListCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", "updateTableSql %s", str3);
            i0Var.i("GetEmotionStoreRecListCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGetEmotionStoreRecListCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252429n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252430o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_reqType;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252424f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252424f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("reqType")) {
            this.field_reqType = contentValues.getAsString("reqType");
            if (z16) {
                this.f252431d = true;
            }
        }
        if (contentValues.containsKey("cache")) {
            this.field_cache = contentValues.getAsByteArray("cache");
            if (z16) {
                this.f252432e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
