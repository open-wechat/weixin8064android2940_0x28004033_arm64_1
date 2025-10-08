package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v0 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f253013f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f253014g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f253015h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253016i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253017m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f253018n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f253019o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253020d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253021e = true;
    public String field_bizUsername;
    public String field_finderUsername;

    static {
        lt4.i0 i0Var = new lt4.i0("BizBlockFinderInfo");
        f253013f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253014g = new String[0];
        f253015h = -833837303;
        f253016i = -1522671844;
        f253017m = 108705909;
        f253018n = initAutoDBInfo(v0.class);
        f253019o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "bizUsername";
        e0Var.f264828d.put("bizUsername", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "bizUsername";
        e0Var.f264827c[1] = "finderUsername";
        e0Var.f264828d.put("finderUsername", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " bizUsername TEXT PRIMARY KEY ,  finderUsername TEXT";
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
            if (f253015h == iHashCode) {
                try {
                    this.field_bizUsername = cursor.getString(i16);
                    this.f253020d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizBlockFinderInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253016i == iHashCode) {
                try {
                    this.field_finderUsername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizBlockFinderInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253017m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253020d) {
            contentValues.put("bizUsername", this.field_bizUsername);
        }
        if (this.f253021e) {
            contentValues.put("finderUsername", this.field_finderUsername);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizBlockFinderInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizBlockFinderInfo ( ");
        ht4.e0 e0Var = f253018n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253014g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizBlockFinderInfo", "createTableSql %s", str2);
            i0Var.i("BizBlockFinderInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizBlockFinderInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizBlockFinderInfo", "updateTableSql %s", str3);
            i0Var.i("BizBlockFinderInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizBlockFinderInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253018n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253019o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_bizUsername;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253013f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253013f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bizUsername")) {
            this.field_bizUsername = contentValues.getAsString("bizUsername");
            if (z16) {
                this.f253020d = true;
            }
        }
        if (contentValues.containsKey("finderUsername")) {
            this.field_finderUsername = contentValues.getAsString("finderUsername");
            if (z16) {
                this.f253021e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
