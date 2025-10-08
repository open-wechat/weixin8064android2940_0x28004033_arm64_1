package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z5 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f253970g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f253971h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253972i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253973m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f253974n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253975o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f253976p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f253977q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253978d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253979e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253980f = true;
    public String field_championMotto;
    public String field_championUrl;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("HardDeviceChampionInfo");
        f253970g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253971h = new String[0];
        f253972i = -265713450;
        f253973m = 424379462;
        f253974n = -200696284;
        f253975o = 108705909;
        f253976p = initAutoDBInfo(z5.class);
        f253977q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[1] = "championUrl";
        e0Var.f264828d.put("championUrl", "TEXT");
        e0Var.f264827c[2] = "championMotto";
        e0Var.f264828d.put("championMotto", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " username TEXT,  championUrl TEXT,  championMotto TEXT";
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
            if (f253972i == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceChampionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253973m == iHashCode) {
                try {
                    this.field_championUrl = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceChampionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253974n == iHashCode) {
                try {
                    this.field_championMotto = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceChampionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253975o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253978d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253979e) {
            contentValues.put("championUrl", this.field_championUrl);
        }
        if (this.f253980f) {
            contentValues.put("championMotto", this.field_championMotto);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceChampionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardDeviceChampionInfo ( ");
        ht4.e0 e0Var = f253976p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253971h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceChampionInfo", "createTableSql %s", str2);
            i0Var.i("HardDeviceChampionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardDeviceChampionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceChampionInfo", "updateTableSql %s", str3);
            i0Var.i("HardDeviceChampionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceChampionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253976p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253977q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253970g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253970g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253978d = true;
            }
        }
        if (contentValues.containsKey("championUrl")) {
            this.field_championUrl = contentValues.getAsString("championUrl");
            if (z16) {
                this.f253979e = true;
            }
        }
        if (contentValues.containsKey("championMotto")) {
            this.field_championMotto = contentValues.getAsString("championMotto");
            if (z16) {
                this.f253980f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
