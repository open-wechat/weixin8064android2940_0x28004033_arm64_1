package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h1 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249794h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249795i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249796m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249797n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249798o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249799p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249800q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249801r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249802s;
    public String field_exposeId;
    public long field_exposeTime;
    public int field_exposeType;
    public long field_msgId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249803d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249804e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249805f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249806g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizRecExposeInfo");
        f249794h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249795i = new String[0];
        f249796m = -1926022145;
        f249797n = 104191100;
        f249798o = 223959217;
        f249799p = 223974686;
        f249800q = 108705909;
        f249801r = initAutoDBInfo(h1.class);
        f249802s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "exposeId";
        e0Var.f264828d.put("exposeId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "exposeId";
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[2] = "exposeTime";
        e0Var.f264828d.put("exposeTime", "LONG");
        e0Var.f264827c[3] = "exposeType";
        e0Var.f264828d.put("exposeType", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " exposeId TEXT PRIMARY KEY ,  msgId LONG,  exposeTime LONG,  exposeType INTEGER";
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
            if (f249796m == iHashCode) {
                try {
                    this.field_exposeId = cursor.getString(i16);
                    this.f249803d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizRecExposeInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249797n == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizRecExposeInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249798o == iHashCode) {
                try {
                    this.field_exposeTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizRecExposeInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249799p == iHashCode) {
                try {
                    this.field_exposeType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizRecExposeInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249800q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249803d) {
            contentValues.put("exposeId", this.field_exposeId);
        }
        if (this.f249804e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f249805f) {
            contentValues.put("exposeTime", Long.valueOf(this.field_exposeTime));
        }
        if (this.f249806g) {
            contentValues.put("exposeType", Integer.valueOf(this.field_exposeType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizRecExposeInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizRecExposeInfo ( ");
        ht4.e0 e0Var = f249801r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249795i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizRecExposeInfo", "createTableSql %s", str2);
            i0Var.i("BizRecExposeInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizRecExposeInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizRecExposeInfo", "updateTableSql %s", str3);
            i0Var.i("BizRecExposeInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizRecExposeInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249801r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249802s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_exposeId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249794h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249794h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("exposeId")) {
            this.field_exposeId = contentValues.getAsString("exposeId");
            if (z16) {
                this.f249803d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249804e = true;
            }
        }
        if (contentValues.containsKey("exposeTime")) {
            this.field_exposeTime = contentValues.getAsLong("exposeTime").longValue();
            if (z16) {
                this.f249805f = true;
            }
        }
        if (contentValues.containsKey("exposeType")) {
            this.field_exposeType = contentValues.getAsInteger("exposeType").intValue();
            if (z16) {
                this.f249806g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
