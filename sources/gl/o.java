package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f251382n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f251383o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f251384p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f251385q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251386r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251387s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251388t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251389u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251390v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251391w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f251392x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f251393y;
    private String field_id;
    private long field_message_aid;
    private long field_message_op_time;
    private long field_message_slotid;
    private String field_message_traceid;
    private int field_op_code;
    private long field_timestamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251394d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251395e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251396f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251397g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251398h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251399i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251400m = false;

    static {
        lt4.i0 i0Var = new lt4.i0("AdvertisePushDBInfo");
        f251382n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251383o = new String[]{"CREATE INDEX IF NOT EXISTS TimestampIndex ON AdvertisePushDBInfo(timestamp)", "CREATE INDEX IF NOT EXISTS AdvertisePushDBInfoSlotId ON AdvertisePushDBInfo(message_slotid)"};
        f251384p = 3355;
        f251385q = 55126294;
        f251386r = -1269047925;
        f251387s = -872788732;
        f251388t = 1001432785;
        f251389u = 1824338483;
        f251390v = 2025484520;
        f251391w = 108705909;
        f251392x = initAutoDBInfo(o.class);
        f251393y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG default '0' ");
        e0Var.f264827c[2] = "op_code";
        e0Var.f264828d.put("op_code", "INTEGER default '0' ");
        e0Var.f264827c[3] = "message_aid";
        e0Var.f264828d.put("message_aid", "LONG default '0' ");
        e0Var.f264827c[4] = "message_slotid";
        e0Var.f264828d.put("message_slotid", "LONG default '0' ");
        e0Var.f264827c[5] = "message_op_time";
        e0Var.f264828d.put("message_op_time", "LONG default '0' ");
        e0Var.f264827c[6] = "message_traceid";
        e0Var.f264828d.put("message_traceid", "TEXT default '' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  timestamp LONG default '0' ,  op_code INTEGER default '0' ,  message_aid LONG default '0' ,  message_slotid LONG default '0' ,  message_op_time LONG default '0' ,  message_traceid TEXT default '' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public long D0() {
        return this.field_message_op_time;
    }

    public long E0() {
        return this.field_message_slotid;
    }

    public String F0() {
        return this.field_message_traceid;
    }

    public int G0() {
        return this.field_op_code;
    }

    public long I0() {
        return this.field_timestamp;
    }

    public void J0(String str) {
        this.field_id = str;
        this.f251394d = true;
    }

    public void K0(long j16) {
        this.field_message_aid = j16;
        this.f251397g = true;
    }

    public void L0(long j16) {
        this.field_message_op_time = j16;
        this.f251399i = true;
    }

    public void O0(long j16) {
        this.field_message_slotid = j16;
        this.f251398h = true;
    }

    public void P0(String str) {
        this.field_message_traceid = str;
        this.f251400m = true;
    }

    public void Q0(int i16) {
        this.field_op_code = i16;
        this.f251396f = true;
    }

    public void R0(long j16) {
        this.field_timestamp = j16;
        this.f251395e = true;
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
            if (f251384p == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f251394d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251385q == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251386r == iHashCode) {
                try {
                    this.field_op_code = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251387s == iHashCode) {
                try {
                    this.field_message_aid = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251388t == iHashCode) {
                try {
                    this.field_message_slotid = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251389u == iHashCode) {
                try {
                    this.field_message_op_time = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251390v == iHashCode) {
                try {
                    this.field_message_traceid = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdvertisePushDBInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251391w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251394d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f251395e) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f251396f) {
            contentValues.put("op_code", Integer.valueOf(this.field_op_code));
        }
        if (this.f251397g) {
            contentValues.put("message_aid", Long.valueOf(this.field_message_aid));
        }
        if (this.f251398h) {
            contentValues.put("message_slotid", Long.valueOf(this.field_message_slotid));
        }
        if (this.f251399i) {
            contentValues.put("message_op_time", Long.valueOf(this.field_message_op_time));
        }
        if (this.field_message_traceid == null) {
            this.field_message_traceid = "";
        }
        if (this.f251400m) {
            contentValues.put("message_traceid", this.field_message_traceid);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAdvertisePushDBInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AdvertisePushDBInfo ( ");
        ht4.e0 e0Var = f251392x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251383o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdvertisePushDBInfo", "createTableSql %s", str2);
            i0Var.i("AdvertisePushDBInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AdvertisePushDBInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdvertisePushDBInfo", "updateTableSql %s", str3);
            i0Var.i("AdvertisePushDBInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdvertisePushDBInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251392x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251393y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251382n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251382n.f300486a;
    }

    public long y0() {
        return this.field_message_aid;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f251394d = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f251395e = true;
            }
        }
        if (contentValues.containsKey("op_code")) {
            this.field_op_code = contentValues.getAsInteger("op_code").intValue();
            if (z16) {
                this.f251396f = true;
            }
        }
        if (contentValues.containsKey("message_aid")) {
            this.field_message_aid = contentValues.getAsLong("message_aid").longValue();
            if (z16) {
                this.f251397g = true;
            }
        }
        if (contentValues.containsKey("message_slotid")) {
            this.field_message_slotid = contentValues.getAsLong("message_slotid").longValue();
            if (z16) {
                this.f251398h = true;
            }
        }
        if (contentValues.containsKey("message_op_time")) {
            this.field_message_op_time = contentValues.getAsLong("message_op_time").longValue();
            if (z16) {
                this.f251399i = true;
            }
        }
        if (contentValues.containsKey("message_traceid")) {
            this.field_message_traceid = contentValues.getAsString("message_traceid");
            if (z16) {
                this.f251400m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
