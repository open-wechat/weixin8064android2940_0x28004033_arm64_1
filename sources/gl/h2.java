package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h2 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249807f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249808g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249809h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249810i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249811m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249812n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249813o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249814d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249815e = true;
    public long field_msgId;
    public String field_transferId;

    static {
        lt4.i0 i0Var = new lt4.i0("DelayTransferRecord");
        f249807f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249808g = new String[0];
        f249809h = 104191100;
        f249810i = -1727368602;
        f249811m = 108705909;
        f249812n = initAutoDBInfo(h2.class);
        f249813o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "transferId";
        e0Var.f264828d.put("transferId", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  transferId TEXT";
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
            if (f249809h == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f249814d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDelayTransferRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249810i == iHashCode) {
                try {
                    this.field_transferId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseDelayTransferRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249811m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249814d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f249815e) {
            contentValues.put("transferId", this.field_transferId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseDelayTransferRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS DelayTransferRecord ( ");
        ht4.e0 e0Var = f249812n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249808g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDelayTransferRecord", "createTableSql %s", str2);
            i0Var.i("DelayTransferRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "DelayTransferRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDelayTransferRecord", "updateTableSql %s", str3);
            i0Var.i("DelayTransferRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseDelayTransferRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249812n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249813o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249807f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249807f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249814d = true;
            }
        }
        if (contentValues.containsKey("transferId")) {
            this.field_transferId = contentValues.getAsString("transferId");
            if (z16) {
                this.f249815e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
