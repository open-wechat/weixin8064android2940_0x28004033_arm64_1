package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o0 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f251401g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f251402h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251403i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251404m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f251405n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f251406o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f251407p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f251408q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251409d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251410e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251411f = true;
    public String field_appId;
    public long field_flag;
    public int field_sortId;

    static {
        lt4.i0 i0Var = new lt4.i0("AppSort");
        f251401g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251402h = new String[0];
        f251403i = 3145580;
        f251404m = 93028124;
        f251405n = -896594087;
        f251406o = 108705909;
        f251407p = initAutoDBInfo(o0.class);
        f251408q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "flag";
        e0Var.f264828d.put("flag", "LONG default '0' ");
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT default '' ");
        e0Var.f264827c[2] = "sortId";
        e0Var.f264828d.put("sortId", "INTEGER default '0' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " flag LONG default '0' ,  appId TEXT default '' ,  sortId INTEGER default '0' ";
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
            if (f251403i == iHashCode) {
                try {
                    this.field_flag = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppSort", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251404m == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppSort", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251405n == iHashCode) {
                try {
                    this.field_sortId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppSort", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251406o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251409d) {
            contentValues.put("flag", Long.valueOf(this.field_flag));
        }
        if (this.field_appId == null) {
            this.field_appId = "";
        }
        if (this.f251410e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251411f) {
            contentValues.put("sortId", Integer.valueOf(this.field_sortId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppSort", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppSort ( ");
        ht4.e0 e0Var = f251407p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251402h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppSort", "createTableSql %s", str2);
            i0Var.i("AppSort", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppSort", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppSort", "updateTableSql %s", str3);
            i0Var.i("AppSort", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppSort", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251407p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251408q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251401g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251401g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsLong("flag").longValue();
            if (z16) {
                this.f251409d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251410e = true;
            }
        }
        if (contentValues.containsKey("sortId")) {
            this.field_sortId = contentValues.getAsInteger("sortId").intValue();
            if (z16) {
                this.f251411f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
