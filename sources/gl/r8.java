package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r8 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f252262g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f252263h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252264i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252265m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252266n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252267o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f252268p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f252269q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252270d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252271e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252272f = true;
    public String field_isRead;
    public String field_msgContentXml;
    public String field_msgId;

    static {
        lt4.i0 i0Var = new lt4.i0("OrderCommonMsgXml");
        f252262g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252263h = new String[0];
        f252264i = 104191100;
        f252265m = 1899068223;
        f252266n = -1180158496;
        f252267o = 108705909;
        f252268p = initAutoDBInfo(r8.class);
        f252269q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "msgContentXml";
        e0Var.f264828d.put("msgContentXml", "TEXT");
        e0Var.f264827c[2] = "isRead";
        e0Var.f264828d.put("isRead", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " msgId TEXT PRIMARY KEY ,  msgContentXml TEXT,  isRead TEXT";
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
            if (f252264i == iHashCode) {
                try {
                    this.field_msgId = cursor.getString(i16);
                    this.f252270d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOrderCommonMsgXml", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252265m == iHashCode) {
                try {
                    this.field_msgContentXml = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOrderCommonMsgXml", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252266n == iHashCode) {
                try {
                    this.field_isRead = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOrderCommonMsgXml", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252267o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252270d) {
            contentValues.put("msgId", this.field_msgId);
        }
        if (this.f252271e) {
            contentValues.put("msgContentXml", this.field_msgContentXml);
        }
        if (this.f252272f) {
            contentValues.put("isRead", this.field_isRead);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOrderCommonMsgXml", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OrderCommonMsgXml ( ");
        ht4.e0 e0Var = f252268p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252263h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOrderCommonMsgXml", "createTableSql %s", str2);
            i0Var.i("OrderCommonMsgXml", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OrderCommonMsgXml", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOrderCommonMsgXml", "updateTableSql %s", str3);
            i0Var.i("OrderCommonMsgXml", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOrderCommonMsgXml", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252268p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252269q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_msgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252262g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252262g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsString("msgId");
            if (z16) {
                this.f252270d = true;
            }
        }
        if (contentValues.containsKey("msgContentXml")) {
            this.field_msgContentXml = contentValues.getAsString("msgContentXml");
            if (z16) {
                this.f252271e = true;
            }
        }
        if (contentValues.containsKey("isRead")) {
            this.field_isRead = contentValues.getAsString("isRead");
            if (z16) {
                this.f252272f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
