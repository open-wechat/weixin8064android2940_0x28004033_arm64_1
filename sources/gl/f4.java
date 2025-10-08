package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f4 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f249374i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f249375m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249376n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249377o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249378p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249379q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249380r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249381s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f249382t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f249383u;
    public int field_freeTimeForLive;
    public int field_freeTimeForReplay;
    public int field_invalid;
    public long field_liveId;
    public int field_payForLive;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249384d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249385e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249386f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249387g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249388h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveChargeInfo");
        f249374i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249375m = new String[0];
        f249376n = -1102434521;
        f249377o = -370888772;
        f249378p = 226087607;
        f249379q = 1648787341;
        f249380r = 1959784951;
        f249381s = 108705909;
        f249382t = initAutoDBInfo(f4.class);
        f249383u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "liveId";
        e0Var.f264828d.put("liveId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "liveId";
        e0Var.f264827c[1] = "freeTimeForLive";
        e0Var.f264828d.put("freeTimeForLive", "INTEGER");
        e0Var.f264827c[2] = "freeTimeForReplay";
        e0Var.f264828d.put("freeTimeForReplay", "INTEGER");
        e0Var.f264827c[3] = "payForLive";
        e0Var.f264828d.put("payForLive", "INTEGER");
        e0Var.f264827c[4] = "invalid";
        e0Var.f264828d.put("invalid", "INTEGER");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " liveId LONG PRIMARY KEY ,  freeTimeForLive INTEGER,  freeTimeForReplay INTEGER,  payForLive INTEGER,  invalid INTEGER";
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
            if (f249376n == iHashCode) {
                try {
                    this.field_liveId = cursor.getLong(i16);
                    this.f249384d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveChargeInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249377o == iHashCode) {
                try {
                    this.field_freeTimeForLive = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveChargeInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249378p == iHashCode) {
                try {
                    this.field_freeTimeForReplay = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveChargeInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249379q == iHashCode) {
                try {
                    this.field_payForLive = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveChargeInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249380r == iHashCode) {
                try {
                    this.field_invalid = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveChargeInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249381s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249384d) {
            contentValues.put("liveId", Long.valueOf(this.field_liveId));
        }
        if (this.f249385e) {
            contentValues.put("freeTimeForLive", Integer.valueOf(this.field_freeTimeForLive));
        }
        if (this.f249386f) {
            contentValues.put("freeTimeForReplay", Integer.valueOf(this.field_freeTimeForReplay));
        }
        if (this.f249387g) {
            contentValues.put("payForLive", Integer.valueOf(this.field_payForLive));
        }
        if (this.f249388h) {
            contentValues.put("invalid", Integer.valueOf(this.field_invalid));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveChargeInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveChargeInfo ( ");
        ht4.e0 e0Var = f249382t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249375m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveChargeInfo", "createTableSql %s", str2);
            i0Var.i("FinderLiveChargeInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveChargeInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveChargeInfo", "updateTableSql %s", str3);
            i0Var.i("FinderLiveChargeInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveChargeInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249382t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249383u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_liveId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249374i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249374i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsLong("liveId").longValue();
            if (z16) {
                this.f249384d = true;
            }
        }
        if (contentValues.containsKey("freeTimeForLive")) {
            this.field_freeTimeForLive = contentValues.getAsInteger("freeTimeForLive").intValue();
            if (z16) {
                this.f249385e = true;
            }
        }
        if (contentValues.containsKey("freeTimeForReplay")) {
            this.field_freeTimeForReplay = contentValues.getAsInteger("freeTimeForReplay").intValue();
            if (z16) {
                this.f249386f = true;
            }
        }
        if (contentValues.containsKey("payForLive")) {
            this.field_payForLive = contentValues.getAsInteger("payForLive").intValue();
            if (z16) {
                this.f249387g = true;
            }
        }
        if (contentValues.containsKey("invalid")) {
            this.field_invalid = contentValues.getAsInteger("invalid").intValue();
            if (z16) {
                this.f249388h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
