package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class t1 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f252566i;

    /* renamed from: m */
    public static final String[] f252567m;

    /* renamed from: n */
    public static final int f252568n;

    /* renamed from: o */
    public static final int f252569o;

    /* renamed from: p */
    public static final int f252570p;

    /* renamed from: q */
    public static final int f252571q;

    /* renamed from: r */
    public static final int f252572r;

    /* renamed from: s */
    public static final int f252573s;

    /* renamed from: t */
    public static final ht4.e0 f252574t;

    /* renamed from: u */
    public static final kt4.e f252575u;
    public int field_businessId;
    public long field_delayTime;
    public byte[] field_itemInfo;
    public long field_localItemReportId;
    public long field_reportTime;

    /* renamed from: d */
    public boolean f252576d = true;

    /* renamed from: e */
    public boolean f252577e = true;

    /* renamed from: f */
    public boolean f252578f = true;

    /* renamed from: g */
    public boolean f252579g = true;

    /* renamed from: h */
    public boolean f252580h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CgiReportLocalItemDataCache");
        f252566i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252567m = new String[0];
        f252568n = -539006803;
        f252569o = 1177195105;
        f252570p = 1702091003;
        f252571q = 1931371041;
        f252572r = -469104912;
        f252573s = 108705909;
        f252574t = initAutoDBInfo(t1.class);
        f252575u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "localItemReportId";
        e0Var.f264828d.put("localItemReportId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "localItemReportId";
        e0Var.f264827c[1] = "itemInfo";
        e0Var.f264828d.put("itemInfo", "BLOB");
        e0Var.f264827c[2] = "businessId";
        e0Var.f264828d.put("businessId", "INTEGER");
        e0Var.f264827c[3] = "reportTime";
        e0Var.f264828d.put("reportTime", "LONG");
        e0Var.f264827c[4] = "delayTime";
        e0Var.f264828d.put("delayTime", "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " localItemReportId LONG PRIMARY KEY ,  itemInfo BLOB,  businessId INTEGER,  reportTime LONG,  delayTime LONG";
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
            if (f252568n == iHashCode) {
                try {
                    this.field_localItemReportId = cursor.getLong(i16);
                    this.f252576d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252569o == iHashCode) {
                try {
                    this.field_itemInfo = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252570p == iHashCode) {
                try {
                    this.field_businessId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252571q == iHashCode) {
                try {
                    this.field_reportTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252572r == iHashCode) {
                try {
                    this.field_delayTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252573s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252576d) {
            contentValues.put("localItemReportId", Long.valueOf(this.field_localItemReportId));
        }
        if (this.f252577e) {
            contentValues.put("itemInfo", this.field_itemInfo);
        }
        if (this.f252578f) {
            contentValues.put("businessId", Integer.valueOf(this.field_businessId));
        }
        if (this.f252579g) {
            contentValues.put("reportTime", Long.valueOf(this.field_reportTime));
        }
        if (this.f252580h) {
            contentValues.put("delayTime", Long.valueOf(this.field_delayTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CgiReportLocalItemDataCache ( ");
        ht4.e0 e0Var = f252574t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252567m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", "createTableSql %s", str2);
            i0Var.i("CgiReportLocalItemDataCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CgiReportLocalItemDataCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", "updateTableSql %s", str3);
            i0Var.i("CgiReportLocalItemDataCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCgiReportLocalItemDataCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252574t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252575u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localItemReportId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252566i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252566i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("localItemReportId")) {
            this.field_localItemReportId = contentValues.getAsLong("localItemReportId").longValue();
            if (z16) {
                this.f252576d = true;
            }
        }
        if (contentValues.containsKey("itemInfo")) {
            this.field_itemInfo = contentValues.getAsByteArray("itemInfo");
            if (z16) {
                this.f252577e = true;
            }
        }
        if (contentValues.containsKey("businessId")) {
            this.field_businessId = contentValues.getAsInteger("businessId").intValue();
            if (z16) {
                this.f252578f = true;
            }
        }
        if (contentValues.containsKey("reportTime")) {
            this.field_reportTime = contentValues.getAsLong("reportTime").longValue();
            if (z16) {
                this.f252579g = true;
            }
        }
        if (contentValues.containsKey("delayTime")) {
            this.field_delayTime = contentValues.getAsLong("delayTime").longValue();
            if (z16) {
                this.f252580h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
