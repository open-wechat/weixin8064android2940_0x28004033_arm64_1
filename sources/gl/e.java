package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class e extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249046h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249047i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249048m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249049n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249050o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249051p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249052q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249053r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249054s;
    public int field_dau;
    public int field_key;
    public int field_mau;
    public long field_useTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249055d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249056e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249057f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249058g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ActiveInfo");
        f249046h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249047i = new String[0];
        f249048m = 106079;
        f249049n = 107873;
        f249050o = 99224;
        f249051p = -148016908;
        f249052q = 108705909;
        f249053r = initAutoDBInfo(e.class);
        f249054s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "INTEGER PRIMARY KEY  COLLATE NOCASE ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "mau";
        e0Var.f264828d.put("mau", "INTEGER");
        e0Var.f264827c[2] = "dau";
        e0Var.f264828d.put("dau", "INTEGER");
        e0Var.f264827c[3] = "useTime";
        e0Var.f264828d.put("useTime", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " key INTEGER PRIMARY KEY  COLLATE NOCASE ,  mau INTEGER,  dau INTEGER,  useTime LONG";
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
            if (f249048m == iHashCode) {
                try {
                    this.field_key = cursor.getInt(i16);
                    this.f249055d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseActiveInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249049n == iHashCode) {
                try {
                    this.field_mau = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseActiveInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249050o == iHashCode) {
                try {
                    this.field_dau = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseActiveInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249051p == iHashCode) {
                try {
                    this.field_useTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseActiveInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249052q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249055d) {
            contentValues.put("key", Integer.valueOf(this.field_key));
        }
        if (this.f249056e) {
            contentValues.put("mau", Integer.valueOf(this.field_mau));
        }
        if (this.f249057f) {
            contentValues.put("dau", Integer.valueOf(this.field_dau));
        }
        if (this.f249058g) {
            contentValues.put("useTime", Long.valueOf(this.field_useTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseActiveInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ActiveInfo ( ");
        ht4.e0 e0Var = f249053r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249047i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseActiveInfo", "createTableSql %s", str2);
            i0Var.i("ActiveInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ActiveInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseActiveInfo", "updateTableSql %s", str3);
            i0Var.i("ActiveInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseActiveInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249053r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249054s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_key);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249046h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249046h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsInteger("key").intValue();
            if (z16) {
                this.f249055d = true;
            }
        }
        if (contentValues.containsKey("mau")) {
            this.field_mau = contentValues.getAsInteger("mau").intValue();
            if (z16) {
                this.f249056e = true;
            }
        }
        if (contentValues.containsKey("dau")) {
            this.field_dau = contentValues.getAsInteger("dau").intValue();
            if (z16) {
                this.f249057f = true;
            }
        }
        if (contentValues.containsKey("useTime")) {
            this.field_useTime = contentValues.getAsLong("useTime").longValue();
            if (z16) {
                this.f249058g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
