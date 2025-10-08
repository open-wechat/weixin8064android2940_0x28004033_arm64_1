package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.ba0;

/* loaded from: classes4.dex */
public class e7 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final ht4.e0 E;
    public static final kt4.e F;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f249165p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f249166q;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.a f249167r;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.a f249168s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f249169t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249170u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249171v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249172w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249173x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249174y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249175z;
    private byte[] field_byteData;
    private ba0 field_pbData;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249176d = false;
    private String field_id = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f249177e = false;
    private String field_info = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f249178f = false;
    private long field_timestamp = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249179g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249180h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249181i = false;
    private double field_doubleData = 0.0d;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249182m = false;
    private short field_shortData = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249183n = false;
    private int field_intData = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249184o = false;
    private long field_longData = 0;

    static {
        lt4.i0 i0Var = new lt4.i0("LiveDemoDBInfo");
        f249165p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        lt4.a aVar = new lt4.a(d4.COL_ID, "string", tableName, "");
        f249166q = aVar;
        lt4.a aVar2 = new lt4.a("info", "string", tableName, "");
        lt4.a aVar3 = new lt4.a(AppMeasurement.Param.TIMESTAMP, "long", tableName, "");
        f249167r = new lt4.a("intData", "int", tableName, "");
        f249168s = new lt4.a("longData", "long", tableName, "");
        lt4.r rVarF = i0Var.f("IdInfoTimestamp");
        rVarF.b(aVar, aVar2, aVar3);
        f249169t = new String[]{"CREATE INDEX IF NOT EXISTS TimestampIndex ON LiveDemoDBInfo(timestamp)", rVarF.a().f300524a};
        f249170u = 3355;
        f249171v = 3237038;
        f249172w = 55126294;
        f249173x = -1868103470;
        f249174y = -995874628;
        f249175z = 778276635;
        A = -2028516794;
        B = 1957063737;
        C = -2074899386;
        D = 108705909;
        E = initAutoDBInfo(e7.class);
        F = new kt4.e();
    }

    public static final it4.c F0(e7 e7Var, boolean z16) {
        if (!z16) {
            return new it4.c(e7Var, true, null, null, "MicroMsg.SDK.BaseLiveDemoDBInfo");
        }
        e7Var.getClass();
        kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(e7Var.field_id), "MicroMsg.SDK.BaseLiveDemoDBInfo");
        cVar.f294028d = e7Var;
        return new it4.c(e7Var, true, cVar, F, "MicroMsg.SDK.BaseLiveDemoDBInfo");
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveDemoDBInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiveDemoDBInfo ( ");
        ht4.e0 e0Var = E;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249169t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveDemoDBInfo", "createTableSql %s", str2);
            i0Var.i("LiveDemoDBInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LiveDemoDBInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveDemoDBInfo", "updateTableSql %s", str3);
            i0Var.i("LiveDemoDBInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveDemoDBInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "info";
        e0Var.f264828d.put("info", "TEXT default '' ");
        e0Var.f264827c[2] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG default '0' ");
        e0Var.f264827c[3] = "byteData";
        e0Var.f264828d.put("byteData", "BLOB");
        e0Var.f264827c[4] = "pbData";
        e0Var.f264828d.put("pbData", "BLOB");
        e0Var.f264827c[5] = "doubleData";
        e0Var.f264828d.put("doubleData", "DOUBLE default '0' ");
        e0Var.f264827c[6] = "shortData";
        e0Var.f264828d.put("shortData", "SHORT default '0' ");
        e0Var.f264827c[7] = "intData";
        e0Var.f264828d.put("intData", "INTEGER default '0' ");
        e0Var.f264827c[8] = "longData";
        e0Var.f264828d.put("longData", "LONG default '0' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  info TEXT default '' ,  timestamp LONG default '0' ,  byteData BLOB,  pbData BLOB,  doubleData DOUBLE default '0' ,  shortData SHORT default '0' ,  intData INTEGER default '0' ,  longData LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public String D0() {
        return this.field_info;
    }

    public long E0() {
        return this.field_timestamp;
    }

    public void G0(double d16) {
        this.field_doubleData = d16;
        this.f249181i = true;
    }

    public void I0(String str) {
        this.field_id = str;
        this.f249176d = true;
    }

    public void J0(String str) {
        this.field_info = str;
        this.f249177e = true;
    }

    public void K0(int i16) {
        this.field_intData = i16;
        this.f249183n = true;
    }

    public void L0(long j16) {
        this.field_longData = j16;
        this.f249184o = true;
    }

    public void O0(short s16) {
        this.field_shortData = s16;
        this.f249182m = true;
    }

    public void P0(long j16) {
        this.field_timestamp = j16;
        this.f249178f = true;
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
            if (f249170u == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f249176d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249171v == iHashCode) {
                try {
                    this.field_info = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249172w == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249173x == iHashCode) {
                try {
                    this.field_byteData = cursor.getBlob(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249174y == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_pbData = (ba0) new ba0().parseFrom(blob);
                    }
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249175z == iHashCode) {
                try {
                    this.field_doubleData = cursor.getDouble(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_shortData = cursor.getShort(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_intData = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_longData = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveDemoDBInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249176d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.field_info == null) {
            this.field_info = "";
        }
        if (this.f249177e) {
            contentValues.put("info", this.field_info);
        }
        if (this.f249178f) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f249179g) {
            contentValues.put("byteData", this.field_byteData);
        }
        if (this.f249180h) {
            ba0 ba0Var = this.field_pbData;
            if (ba0Var != null) {
                try {
                    contentValues.put("pbData", ba0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveDemoDBInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("pbData", (byte[]) null);
            }
        }
        if (this.f249181i) {
            contentValues.put("doubleData", Double.valueOf(this.field_doubleData));
        }
        if (this.f249182m) {
            contentValues.put("shortData", Short.valueOf(this.field_shortData));
        }
        if (this.f249183n) {
            contentValues.put("intData", Integer.valueOf(this.field_intData));
        }
        if (this.f249184o) {
            contentValues.put("longData", Long.valueOf(this.field_longData));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return E;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return F;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249165p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249165p.f300486a;
    }

    public String y0() {
        return this.field_id;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f249176d = true;
            }
        }
        if (contentValues.containsKey("info")) {
            this.field_info = contentValues.getAsString("info");
            if (z16) {
                this.f249177e = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f249178f = true;
            }
        }
        if (contentValues.containsKey("byteData")) {
            this.field_byteData = contentValues.getAsByteArray("byteData");
            if (z16) {
                this.f249179g = true;
            }
        }
        if (contentValues.containsKey("pbData")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("pbData");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_pbData = (ba0) new ba0().parseFrom(asByteArray);
                    if (z16) {
                        this.f249180h = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveDemoDBInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("doubleData")) {
            this.field_doubleData = contentValues.getAsDouble("doubleData").doubleValue();
            if (z16) {
                this.f249181i = true;
            }
        }
        if (contentValues.containsKey("shortData")) {
            this.field_shortData = contentValues.getAsShort("shortData").shortValue();
            if (z16) {
                this.f249182m = true;
            }
        }
        if (contentValues.containsKey("intData")) {
            this.field_intData = contentValues.getAsInteger("intData").intValue();
            if (z16) {
                this.f249183n = true;
            }
        }
        if (contentValues.containsKey("longData")) {
            this.field_longData = contentValues.getAsLong("longData").longValue();
            if (z16) {
                this.f249184o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
