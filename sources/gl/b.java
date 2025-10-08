package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f248321h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f248322i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248323m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248324n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248325o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248326p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248327q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f248328r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f248329s;
    public String field_billNo;
    public boolean field_insertmsg;
    public long field_localMsgId;
    public int field_status;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248330d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248331e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248332f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248333g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AARecord");
        f248321h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248322i = new String[0];
        f248323m = -1389017048;
        f248324n = -384451032;
        f248325o = 1287057361;
        f248326p = -892481550;
        f248327q = 108705909;
        f248328r = initAutoDBInfo(b.class);
        f248329s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "billNo";
        e0Var.f264828d.put("billNo", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "billNo";
        e0Var.f264827c[1] = "insertmsg";
        e0Var.f264828d.put("insertmsg", "INTEGER");
        e0Var.f264827c[2] = "localMsgId";
        e0Var.f264828d.put("localMsgId", "LONG");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER default '-1' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " billNo TEXT PRIMARY KEY ,  insertmsg INTEGER,  localMsgId LONG,  status INTEGER default '-1' ";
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
            if (f248323m == iHashCode) {
                try {
                    this.field_billNo = cursor.getString(i16);
                    this.f248330d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAARecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248324n == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_insertmsg = z16;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAARecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248325o == iHashCode) {
                try {
                    this.field_localMsgId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAARecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248326p == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAARecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248327q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248330d) {
            contentValues.put("billNo", this.field_billNo);
        }
        if (this.f248331e) {
            if (this.field_insertmsg) {
                contentValues.put("insertmsg", (Integer) 1);
            } else {
                contentValues.put("insertmsg", (Integer) 0);
            }
        }
        if (this.f248332f) {
            contentValues.put("localMsgId", Long.valueOf(this.field_localMsgId));
        }
        if (this.f248333g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAARecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AARecord ( ");
        ht4.e0 e0Var = f248328r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248322i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAARecord", "createTableSql %s", str2);
            i0Var.i("AARecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AARecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAARecord", "updateTableSql %s", str3);
            i0Var.i("AARecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAARecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248328r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248329s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_billNo;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248321h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248321h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("billNo")) {
            this.field_billNo = contentValues.getAsString("billNo");
            if (z16) {
                this.f248330d = true;
            }
        }
        if (contentValues.containsKey("insertmsg")) {
            this.field_insertmsg = contentValues.getAsInteger("insertmsg").intValue() != 0;
            if (z16) {
                this.f248331e = true;
            }
        }
        if (contentValues.containsKey("localMsgId")) {
            this.field_localMsgId = contentValues.getAsLong("localMsgId").longValue();
            if (z16) {
                this.f248332f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f248333g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
