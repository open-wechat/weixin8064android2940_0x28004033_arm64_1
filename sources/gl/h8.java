package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h8 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249894h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249895i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249896m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249897n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249898o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249899p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249900q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249901r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249902s;
    public String field_ack_key;
    public long field_receive_time;
    public String field_reqkey;
    public int field_status;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249903d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249904e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249905f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249906g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OfflineOrderStatus");
        f249894h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249895i = new String[0];
        f249896m = -934495999;
        f249897n = -1170417239;
        f249898o = -892481550;
        f249899p = -771625303;
        f249900q = 108705909;
        f249901r = initAutoDBInfo(h8.class);
        f249902s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "reqkey";
        e0Var.f264828d.put("reqkey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "reqkey";
        e0Var.f264827c[1] = "ack_key";
        e0Var.f264828d.put("ack_key", "TEXT");
        e0Var.f264827c[2] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[3] = "receive_time";
        e0Var.f264828d.put("receive_time", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " reqkey TEXT PRIMARY KEY ,  ack_key TEXT,  status INTEGER,  receive_time LONG";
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
            if (f249896m == iHashCode) {
                try {
                    this.field_reqkey = cursor.getString(i16);
                    this.f249903d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOfflineOrderStatus", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249897n == iHashCode) {
                try {
                    this.field_ack_key = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOfflineOrderStatus", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249898o == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOfflineOrderStatus", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249899p == iHashCode) {
                try {
                    this.field_receive_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOfflineOrderStatus", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249900q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249903d) {
            contentValues.put("reqkey", this.field_reqkey);
        }
        if (this.f249904e) {
            contentValues.put("ack_key", this.field_ack_key);
        }
        if (this.f249905f) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f249906g) {
            contentValues.put("receive_time", Long.valueOf(this.field_receive_time));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOfflineOrderStatus", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OfflineOrderStatus ( ");
        ht4.e0 e0Var = f249901r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249895i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOfflineOrderStatus", "createTableSql %s", str2);
            i0Var.i("OfflineOrderStatus", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OfflineOrderStatus", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOfflineOrderStatus", "updateTableSql %s", str3);
            i0Var.i("OfflineOrderStatus", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOfflineOrderStatus", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249901r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249902s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_reqkey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249894h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249894h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("reqkey")) {
            this.field_reqkey = contentValues.getAsString("reqkey");
            if (z16) {
                this.f249903d = true;
            }
        }
        if (contentValues.containsKey("ack_key")) {
            this.field_ack_key = contentValues.getAsString("ack_key");
            if (z16) {
                this.f249904e = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f249905f = true;
            }
        }
        if (contentValues.containsKey("receive_time")) {
            this.field_receive_time = contentValues.getAsLong("receive_time").longValue();
            if (z16) {
                this.f249906g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
