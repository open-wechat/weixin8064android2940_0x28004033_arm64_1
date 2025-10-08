package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t0 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f252555g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f252556h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252557i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252558m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252559n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252560o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f252561p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f252562q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252563d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252564e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252565f = true;
    public String field_aId;
    public long field_exposeTime;
    public long field_msgId;

    static {
        lt4.i0 i0Var = new lt4.i0("BizAdInfo");
        f252555g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252556h = new String[0];
        f252557i = 95580;
        f252558m = 104191100;
        f252559n = 223959217;
        f252560o = 108705909;
        f252561p = initAutoDBInfo(t0.class);
        f252562q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "aId";
        e0Var.f264828d.put("aId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "aId";
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[2] = "exposeTime";
        e0Var.f264828d.put("exposeTime", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " aId TEXT PRIMARY KEY ,  msgId LONG,  exposeTime LONG";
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
            if (f252557i == iHashCode) {
                try {
                    this.field_aId = cursor.getString(i16);
                    this.f252563d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAdInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252558m == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAdInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252559n == iHashCode) {
                try {
                    this.field_exposeTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAdInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252560o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252563d) {
            contentValues.put("aId", this.field_aId);
        }
        if (this.f252564e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f252565f) {
            contentValues.put("exposeTime", Long.valueOf(this.field_exposeTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizAdInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizAdInfo ( ");
        ht4.e0 e0Var = f252561p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252556h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAdInfo", "createTableSql %s", str2);
            i0Var.i("BizAdInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizAdInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAdInfo", "updateTableSql %s", str3);
            i0Var.i("BizAdInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAdInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252561p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252562q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_aId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252555g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252555g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("aId")) {
            this.field_aId = contentValues.getAsString("aId");
            if (z16) {
                this.f252563d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f252564e = true;
            }
        }
        if (contentValues.containsKey("exposeTime")) {
            this.field_exposeTime = contentValues.getAsLong("exposeTime").longValue();
            if (z16) {
                this.f252565f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
