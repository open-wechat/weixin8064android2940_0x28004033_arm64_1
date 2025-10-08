package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.cw;

/* loaded from: classes4.dex */
public class u9 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f252924h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f252925i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252926m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252927n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252928o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252929p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252930q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f252931r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f252932s;
    public cw field_chatHistoryItem;
    public String field_historyId;
    public long field_msgId;
    public String field_talker;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252933d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252934e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252935f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252936g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SelectRecord");
        f252924h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252925i = new String[0];
        f252926m = 1725503695;
        f252927n = 104191100;
        f252928o = -881080743;
        f252929p = -696748209;
        f252930q = 108705909;
        f252931r = initAutoDBInfo(u9.class);
        f252932s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "historyId";
        e0Var.f264828d.put("historyId", "TEXT");
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[2] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[3] = "chatHistoryItem";
        e0Var.f264828d.put("chatHistoryItem", "BLOB");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " historyId TEXT,  msgId LONG,  talker TEXT,  chatHistoryItem BLOB";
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
            if (f252926m == iHashCode) {
                try {
                    this.field_historyId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSelectRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252927n == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSelectRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252928o == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSelectRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252929p == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_chatHistoryItem = (cw) new cw().parseFrom(blob);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSelectRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252930q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252933d) {
            contentValues.put("historyId", this.field_historyId);
        }
        if (this.f252934e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f252935f) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f252936g) {
            cw cwVar = this.field_chatHistoryItem;
            if (cwVar != null) {
                try {
                    contentValues.put("chatHistoryItem", cwVar.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSelectRecord", e16.getMessage(), null);
                }
            } else {
                contentValues.put("chatHistoryItem", (byte[]) null);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSelectRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SelectRecord ( ");
        ht4.e0 e0Var = f252931r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252925i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSelectRecord", "createTableSql %s", str2);
            i0Var.i("SelectRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SelectRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSelectRecord", "updateTableSql %s", str3);
            i0Var.i("SelectRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSelectRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252931r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252932s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252924h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252924h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("historyId")) {
            this.field_historyId = contentValues.getAsString("historyId");
            if (z16) {
                this.f252933d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f252934e = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f252935f = true;
            }
        }
        if (contentValues.containsKey("chatHistoryItem")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("chatHistoryItem");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_chatHistoryItem = (cw) new cw().parseFrom(asByteArray);
                    if (z16) {
                        this.f252936g = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSelectRecord", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
