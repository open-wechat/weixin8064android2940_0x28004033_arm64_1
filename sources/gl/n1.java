package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n1 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f251124f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f251125g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f251126h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251127i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251128m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f251129n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f251130o;
    private int field_Priority;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251131d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251132e = false;
    private long field_Quota = 0;

    static {
        lt4.i0 i0Var = new lt4.i0("C2CQuotaQueryDBInfo");
        f251124f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251125g = new String[0];
        f251126h = -1100816956;
        f251127i = -1835527912;
        f251128m = 108705909;
        f251129n = initAutoDBInfo(n1.class);
        f251130o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "Priority";
        e0Var.f264828d.put("Priority", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "Priority";
        e0Var.f264827c[1] = "sum(C2CPreDownloadDBInfo.LastLen)";
        e0Var.f264828d.put("sum(C2CPreDownloadDBInfo.LastLen)", "LONG default '0' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " Priority INTEGER PRIMARY KEY ,  sum(C2CPreDownloadDBInfo.LastLen) LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public long D0() {
        return this.field_Quota;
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
            if (f251126h == iHashCode) {
                try {
                    this.field_Priority = cursor.getInt(i16);
                    this.f251131d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251127i == iHashCode) {
                try {
                    this.field_Quota = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251128m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251131d) {
            contentValues.put("Priority", Integer.valueOf(this.field_Priority));
        }
        if (this.f251132e) {
            contentValues.put("sum(C2CPreDownloadDBInfo.LastLen)", Long.valueOf(this.field_Quota));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS C2CQuotaQueryDBInfo ( ");
        ht4.e0 e0Var = f251129n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251125g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", "createTableSql %s", str2);
            i0Var.i("C2CQuotaQueryDBInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "C2CQuotaQueryDBInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", "updateTableSql %s", str3);
            i0Var.i("C2CQuotaQueryDBInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CQuotaQueryDBInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251129n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251130o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_Priority);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251124f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251124f.f300486a;
    }

    public int y0() {
        return this.field_Priority;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("Priority")) {
            this.field_Priority = contentValues.getAsInteger("Priority").intValue();
            if (z16) {
                this.f251131d = true;
            }
        }
        if (contentValues.containsKey("sum(C2CPreDownloadDBInfo.LastLen)")) {
            this.field_Quota = contentValues.getAsLong("sum(C2CPreDownloadDBInfo.LastLen)").longValue();
            if (z16) {
                this.f251132e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
