package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h6 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249865f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249866g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249867h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249868i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249869m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249870n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249871o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249872d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249873e = true;
    public long field_msgId;
    public String field_payMsgId;

    static {
        lt4.i0 i0Var = new lt4.i0("HoneyPayMsgRecord");
        f249865f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249866g = new String[0];
        f249867h = 1353538740;
        f249868i = 104191100;
        f249869m = 108705909;
        f249870n = initAutoDBInfo(h6.class);
        f249871o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "payMsgId";
        e0Var.f264828d.put("payMsgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "payMsgId";
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " payMsgId TEXT PRIMARY KEY ,  msgId LONG";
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
            if (f249867h == iHashCode) {
                try {
                    this.field_payMsgId = cursor.getString(i16);
                    this.f249872d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHoneyPayMsgRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249868i == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHoneyPayMsgRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249869m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249872d) {
            contentValues.put("payMsgId", this.field_payMsgId);
        }
        if (this.f249873e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHoneyPayMsgRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HoneyPayMsgRecord ( ");
        ht4.e0 e0Var = f249870n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249866g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHoneyPayMsgRecord", "createTableSql %s", str2);
            i0Var.i("HoneyPayMsgRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HoneyPayMsgRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHoneyPayMsgRecord", "updateTableSql %s", str3);
            i0Var.i("HoneyPayMsgRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHoneyPayMsgRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249870n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249871o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_payMsgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249865f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249865f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("payMsgId")) {
            this.field_payMsgId = contentValues.getAsString("payMsgId");
            if (z16) {
                this.f249872d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249873e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
