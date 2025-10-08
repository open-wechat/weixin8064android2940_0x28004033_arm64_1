package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l6 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f250766m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f250767n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250768o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250769p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250770q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250771r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250772s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250773t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250774u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f250775v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f250776w;
    public long field_addressId;
    public long field_calltime;
    public long field_duration;
    public int field_phoneType;
    public String field_phonenumber;
    public int field_status;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250777d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250778e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250779f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250780g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250781h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250782i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("IPCallRecord");
        f250766m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250767n = new String[0];
        f250768o = -276836809;
        f250769p = -171676117;
        f250770q = -1992012396;
        f250771r = -892481550;
        f250772s = 874543151;
        f250773t = -1028990520;
        f250774u = 108705909;
        f250775v = initAutoDBInfo(l6.class);
        f250776w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "phonenumber";
        e0Var.f264828d.put("phonenumber", "TEXT");
        e0Var.f264827c[1] = "calltime";
        e0Var.f264828d.put("calltime", "LONG");
        e0Var.f264827c[2] = "duration";
        e0Var.f264828d.put("duration", "LONG");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[4] = "addressId";
        e0Var.f264828d.put("addressId", "LONG default '-1' ");
        e0Var.f264827c[5] = "phoneType";
        e0Var.f264828d.put("phoneType", "INTEGER default '-1' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " phonenumber TEXT,  calltime LONG,  duration LONG,  status INTEGER,  addressId LONG default '-1' ,  phoneType INTEGER default '-1' ";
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
            if (f250768o == iHashCode) {
                try {
                    this.field_phonenumber = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250769p == iHashCode) {
                try {
                    this.field_calltime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250770q == iHashCode) {
                try {
                    this.field_duration = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250771r == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250772s == iHashCode) {
                try {
                    this.field_addressId = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250773t == iHashCode) {
                try {
                    this.field_phoneType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallRecord", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250774u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250777d) {
            contentValues.put("phonenumber", this.field_phonenumber);
        }
        if (this.f250778e) {
            contentValues.put("calltime", Long.valueOf(this.field_calltime));
        }
        if (this.f250779f) {
            contentValues.put("duration", Long.valueOf(this.field_duration));
        }
        if (this.f250780g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250781h) {
            contentValues.put("addressId", Long.valueOf(this.field_addressId));
        }
        if (this.f250782i) {
            contentValues.put("phoneType", Integer.valueOf(this.field_phoneType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseIPCallRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS IPCallRecord ( ");
        ht4.e0 e0Var = f250775v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250767n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallRecord", "createTableSql %s", str2);
            i0Var.i("IPCallRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "IPCallRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallRecord", "updateTableSql %s", str3);
            i0Var.i("IPCallRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250775v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250776w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250766m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250766m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("phonenumber")) {
            this.field_phonenumber = contentValues.getAsString("phonenumber");
            if (z16) {
                this.f250777d = true;
            }
        }
        if (contentValues.containsKey("calltime")) {
            this.field_calltime = contentValues.getAsLong("calltime").longValue();
            if (z16) {
                this.f250778e = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsLong("duration").longValue();
            if (z16) {
                this.f250779f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250780g = true;
            }
        }
        if (contentValues.containsKey("addressId")) {
            this.field_addressId = contentValues.getAsLong("addressId").longValue();
            if (z16) {
                this.f250781h = true;
            }
        }
        if (contentValues.containsKey("phoneType")) {
            this.field_phoneType = contentValues.getAsInteger("phoneType").intValue();
            if (z16) {
                this.f250782i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
