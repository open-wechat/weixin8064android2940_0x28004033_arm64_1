package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o7 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f251515f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f251516g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f251517h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251518i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251519m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f251520n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f251521o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251522d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251523e = true;
    public int field_open_count;
    public String field_send_id;

    static {
        lt4.i0 i0Var = new lt4.i0("LuckyMoneyDetailOpenRecord");
        f251515f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251516g = new String[0];
        f251517h = 1979913522;
        f251518i = 676362970;
        f251519m = 108705909;
        f251520n = initAutoDBInfo(o7.class);
        f251521o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "send_id";
        e0Var.f264828d.put("send_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "send_id";
        e0Var.f264827c[1] = "open_count";
        e0Var.f264828d.put("open_count", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " send_id TEXT PRIMARY KEY ,  open_count INTEGER";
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
            if (f251517h == iHashCode) {
                try {
                    this.field_send_id = cursor.getString(i16);
                    this.f251522d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251518i == iHashCode) {
                try {
                    this.field_open_count = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251519m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251522d) {
            contentValues.put("send_id", this.field_send_id);
        }
        if (this.f251523e) {
            contentValues.put("open_count", Integer.valueOf(this.field_open_count));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LuckyMoneyDetailOpenRecord ( ");
        ht4.e0 e0Var = f251520n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251516g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", "createTableSql %s", str2);
            i0Var.i("LuckyMoneyDetailOpenRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LuckyMoneyDetailOpenRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", "updateTableSql %s", str3);
            i0Var.i("LuckyMoneyDetailOpenRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyDetailOpenRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251520n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251521o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_send_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251515f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251515f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("send_id")) {
            this.field_send_id = contentValues.getAsString("send_id");
            if (z16) {
                this.f251522d = true;
            }
        }
        if (contentValues.containsKey("open_count")) {
            this.field_open_count = contentValues.getAsInteger("open_count").intValue();
            if (z16) {
                this.f251523e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
