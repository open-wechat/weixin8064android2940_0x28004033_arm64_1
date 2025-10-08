package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x7 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f253586m;

    /* renamed from: n */
    public static final String[] f253587n;

    /* renamed from: o */
    public static final int f253588o;

    /* renamed from: p */
    public static final int f253589p;

    /* renamed from: q */
    public static final int f253590q;

    /* renamed from: r */
    public static final int f253591r;

    /* renamed from: s */
    public static final int f253592s;

    /* renamed from: t */
    public static final int f253593t;

    /* renamed from: u */
    public static final int f253594u;

    /* renamed from: v */
    public static final ht4.e0 f253595v;

    /* renamed from: w */
    public static final kt4.e f253596w;
    public long field_msgId;
    public long field_msgSvrId;
    public long field_quotedMsgId;
    public long field_quotedMsgSvrId;
    public String field_quotedMsgTalker;
    public int field_status;

    /* renamed from: d */
    public boolean f253597d = true;

    /* renamed from: e */
    public boolean f253598e = true;

    /* renamed from: f */
    public boolean f253599f = true;

    /* renamed from: g */
    public boolean f253600g = true;

    /* renamed from: h */
    public boolean f253601h = true;

    /* renamed from: i */
    public boolean f253602i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MsgQuote");
        f253586m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253587n = new String[0];
        f253588o = 104191100;
        f253589p = -1294411543;
        f253590q = 1210381300;
        f253591r = -2066225551;
        f253592s = -892481550;
        f253593t = 380606642;
        f253594u = 108705909;
        f253595v = initAutoDBInfo(x7.class);
        f253596w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[1] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[2] = "quotedMsgId";
        e0Var.f264828d.put("quotedMsgId", "LONG");
        e0Var.f264827c[3] = "quotedMsgSvrId";
        e0Var.f264828d.put("quotedMsgSvrId", "LONG");
        e0Var.f264827c[4] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[5] = "quotedMsgTalker";
        e0Var.f264828d.put("quotedMsgTalker", "TEXT");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " msgId LONG,  msgSvrId LONG,  quotedMsgId LONG,  quotedMsgSvrId LONG,  status INTEGER,  quotedMsgTalker TEXT";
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
            if (f253588o == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253589p == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253590q == iHashCode) {
                try {
                    this.field_quotedMsgId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253591r == iHashCode) {
                try {
                    this.field_quotedMsgSvrId = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253592s == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253593t == iHashCode) {
                try {
                    this.field_quotedMsgTalker = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQuote", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253594u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253597d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f253598e) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f253599f) {
            contentValues.put("quotedMsgId", Long.valueOf(this.field_quotedMsgId));
        }
        if (this.f253600g) {
            contentValues.put("quotedMsgSvrId", Long.valueOf(this.field_quotedMsgSvrId));
        }
        if (this.f253601h) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f253602i) {
            contentValues.put("quotedMsgTalker", this.field_quotedMsgTalker);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgQuote", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MsgQuote ( ");
        ht4.e0 e0Var = f253595v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253587n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQuote", "createTableSql %s", str2);
            i0Var.i("MsgQuote", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MsgQuote", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQuote", "updateTableSql %s", str3);
            i0Var.i("MsgQuote", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQuote", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253595v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253596w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253586m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253586m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f253597d = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f253598e = true;
            }
        }
        if (contentValues.containsKey("quotedMsgId")) {
            this.field_quotedMsgId = contentValues.getAsLong("quotedMsgId").longValue();
            if (z16) {
                this.f253599f = true;
            }
        }
        if (contentValues.containsKey("quotedMsgSvrId")) {
            this.field_quotedMsgSvrId = contentValues.getAsLong("quotedMsgSvrId").longValue();
            if (z16) {
                this.f253600g = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f253601h = true;
            }
        }
        if (contentValues.containsKey("quotedMsgTalker")) {
            this.field_quotedMsgTalker = contentValues.getAsString("quotedMsgTalker");
            if (z16) {
                this.f253602i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
