package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j2 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250268g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f250269h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250270i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250271m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250272n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250273o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250274p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250275q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250276d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250277e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250278f = true;
    public String field_appId;
    public long field_modifyTime;
    public int field_status;

    static {
        lt4.i0 i0Var = new lt4.i0("DownloadTaskItem");
        f250268g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250269h = new String[0];
        f250270i = 93028124;
        f250271m = -892481550;
        f250272n = 1211388583;
        f250273o = 108705909;
        f250274p = initAutoDBInfo(j2.class);
        f250275q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[2] = "modifyTime";
        e0Var.f264828d.put("modifyTime", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  status INTEGER,  modifyTime LONG";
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
            if (f250270i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f250276d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDownloadTaskItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250271m == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDownloadTaskItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250272n == iHashCode) {
                try {
                    this.field_modifyTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDownloadTaskItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250273o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250276d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250277e) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250278f) {
            contentValues.put("modifyTime", Long.valueOf(this.field_modifyTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseDownloadTaskItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS DownloadTaskItem ( ");
        ht4.e0 e0Var = f250274p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250269h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDownloadTaskItem", "createTableSql %s", str2);
            i0Var.i("DownloadTaskItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "DownloadTaskItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDownloadTaskItem", "updateTableSql %s", str3);
            i0Var.i("DownloadTaskItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDownloadTaskItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250274p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250275q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250268g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250268g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250276d = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250277e = true;
            }
        }
        if (contentValues.containsKey("modifyTime")) {
            this.field_modifyTime = contentValues.getAsLong("modifyTime").longValue();
            if (z16) {
                this.f250278f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
