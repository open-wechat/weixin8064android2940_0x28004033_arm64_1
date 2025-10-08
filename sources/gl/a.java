package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f248075h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f248076i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248077m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248078n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248079o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248080p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248081q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f248082r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f248083s;
    public String field_chatroom;
    public boolean field_insertmsg;
    public long field_msgId;
    public String field_payMsgId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248084d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248085e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248086f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248087g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AAPayRecord");
        f248075h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248076i = new String[0];
        f248077m = 1353538740;
        f248078n = -384451032;
        f248079o = 1438296115;
        f248080p = 104191100;
        f248081q = 108705909;
        f248082r = initAutoDBInfo(a.class);
        f248083s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "payMsgId";
        e0Var.f264828d.put("payMsgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "payMsgId";
        e0Var.f264827c[1] = "insertmsg";
        e0Var.f264828d.put("insertmsg", "INTEGER");
        e0Var.f264827c[2] = "chatroom";
        e0Var.f264828d.put("chatroom", "TEXT");
        e0Var.f264827c[3] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " payMsgId TEXT PRIMARY KEY ,  insertmsg INTEGER,  chatroom TEXT,  msgId LONG";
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
            boolean z16 = true;
            if (f248077m == iHashCode) {
                try {
                    this.field_payMsgId = cursor.getString(i16);
                    this.f248084d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAAPayRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248078n == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_insertmsg = z16;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAAPayRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248079o == iHashCode) {
                try {
                    this.field_chatroom = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAAPayRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248080p == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAAPayRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248081q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248084d) {
            contentValues.put("payMsgId", this.field_payMsgId);
        }
        if (this.f248085e) {
            if (this.field_insertmsg) {
                contentValues.put("insertmsg", (Integer) 1);
            } else {
                contentValues.put("insertmsg", (Integer) 0);
            }
        }
        if (this.f248086f) {
            contentValues.put("chatroom", this.field_chatroom);
        }
        if (this.f248087g) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAAPayRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AAPayRecord ( ");
        ht4.e0 e0Var = f248082r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248076i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAAPayRecord", "createTableSql %s", str2);
            i0Var.i("AAPayRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AAPayRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAAPayRecord", "updateTableSql %s", str3);
            i0Var.i("AAPayRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAAPayRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248082r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248083s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_payMsgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248075h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248075h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("payMsgId")) {
            this.field_payMsgId = contentValues.getAsString("payMsgId");
            if (z16) {
                this.f248084d = true;
            }
        }
        if (contentValues.containsKey("insertmsg")) {
            this.field_insertmsg = contentValues.getAsInteger("insertmsg").intValue() != 0;
            if (z16) {
                this.f248085e = true;
            }
        }
        if (contentValues.containsKey("chatroom")) {
            this.field_chatroom = contentValues.getAsString("chatroom");
            if (z16) {
                this.f248086f = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f248087g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
