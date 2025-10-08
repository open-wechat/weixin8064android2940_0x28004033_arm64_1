package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u8 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f252915f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f252916g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f252917h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252918i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252919m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f252920n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f252921o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252922d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252923e = true;
    public String field_cardUserId;
    public int field_retryCount;

    static {
        lt4.i0 i0Var = new lt4.i0("PendingCardId");
        f252915f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252916g = new String[0];
        f252917h = 706349430;
        f252918i = -1163811001;
        f252919m = 108705909;
        f252920n = initAutoDBInfo(u8.class);
        f252921o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "cardUserId";
        e0Var.f264828d.put("cardUserId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "cardUserId";
        e0Var.f264827c[1] = "retryCount";
        e0Var.f264828d.put("retryCount", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " cardUserId TEXT PRIMARY KEY ,  retryCount INTEGER";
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
            if (f252917h == iHashCode) {
                try {
                    this.field_cardUserId = cursor.getString(i16);
                    this.f252922d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePendingCardId", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252918i == iHashCode) {
                try {
                    this.field_retryCount = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePendingCardId", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252919m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252922d) {
            contentValues.put("cardUserId", this.field_cardUserId);
        }
        if (this.f252923e) {
            contentValues.put("retryCount", Integer.valueOf(this.field_retryCount));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePendingCardId", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PendingCardId ( ");
        ht4.e0 e0Var = f252920n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252916g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePendingCardId", "createTableSql %s", str2);
            i0Var.i("PendingCardId", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PendingCardId", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePendingCardId", "updateTableSql %s", str3);
            i0Var.i("PendingCardId", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePendingCardId", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252920n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252921o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_cardUserId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252915f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252915f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("cardUserId")) {
            this.field_cardUserId = contentValues.getAsString("cardUserId");
            if (z16) {
                this.f252922d = true;
            }
        }
        if (contentValues.containsKey("retryCount")) {
            this.field_retryCount = contentValues.getAsInteger("retryCount").intValue();
            if (z16) {
                this.f252923e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
