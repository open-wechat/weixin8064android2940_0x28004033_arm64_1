package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class aa extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f248280f;

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.a f248281g;

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.a f248282h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f248283i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248284m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248285n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248286o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f248287p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f248288q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248289d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248290e = true;
    public int field_showType;
    public long field_snsId;

    static {
        lt4.i0 i0Var = new lt4.i0("ShowTeachSnsInfo");
        f248280f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248281g = new lt4.a("snsId", "long", tableName, "");
        f248282h = new lt4.a("showType", "int", tableName, "");
        f248283i = new String[0];
        f248284m = 109594803;
        f248285n = -338815017;
        f248286o = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "snsId";
        e0Var.f264828d.put("snsId", "LONG");
        e0Var.f264827c[1] = "showType";
        e0Var.f264828d.put("showType", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " snsId LONG,  showType INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f248287p = e0Var;
        f248288q = new kt4.e();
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
            if (f248284m == iHashCode) {
                try {
                    this.field_snsId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShowTeachSnsInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248285n == iHashCode) {
                try {
                    this.field_showType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShowTeachSnsInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248286o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248289d) {
            contentValues.put("snsId", Long.valueOf(this.field_snsId));
        }
        if (this.f248290e) {
            contentValues.put("showType", Integer.valueOf(this.field_showType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseShowTeachSnsInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShowTeachSnsInfo ( ");
        ht4.e0 e0Var = f248287p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248283i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShowTeachSnsInfo", "createTableSql %s", str2);
            i0Var.i("ShowTeachSnsInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ShowTeachSnsInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShowTeachSnsInfo", "updateTableSql %s", str3);
            i0Var.i("ShowTeachSnsInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShowTeachSnsInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248287p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248288q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248280f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248280f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsId")) {
            this.field_snsId = contentValues.getAsLong("snsId").longValue();
            if (z16) {
                this.f248289d = true;
            }
        }
        if (contentValues.containsKey("showType")) {
            this.field_showType = contentValues.getAsInteger("showType").intValue();
            if (z16) {
                this.f248290e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
