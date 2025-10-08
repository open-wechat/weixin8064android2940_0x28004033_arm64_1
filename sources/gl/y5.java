package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y5 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f253780h;

    /* renamed from: i */
    public static final String[] f253781i;

    /* renamed from: m */
    public static final int f253782m;

    /* renamed from: n */
    public static final int f253783n;

    /* renamed from: o */
    public static final int f253784o;

    /* renamed from: p */
    public static final int f253785p;

    /* renamed from: q */
    public static final int f253786q;

    /* renamed from: r */
    public static final ht4.e0 f253787r;

    /* renamed from: s */
    public static final kt4.e f253788s;
    public String field_chatroomname;
    public int field_queryState;
    public String field_recentUseToolList;
    public String field_stickToollist;

    /* renamed from: d */
    public boolean f253789d = true;

    /* renamed from: e */
    public boolean f253790e = true;

    /* renamed from: f */
    public boolean f253791f = true;

    /* renamed from: g */
    public boolean f253792g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GroupTools");
        f253780h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253781i = new String[0];
        f253782m = 724095294;
        f253783n = -311541018;
        f253784o = 880484258;
        f253785p = -179242839;
        f253786q = 108705909;
        f253787r = initAutoDBInfo(y5.class);
        f253788s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "chatroomname";
        e0Var.f264828d.put("chatroomname", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "chatroomname";
        e0Var.f264827c[1] = "stickToollist";
        e0Var.f264828d.put("stickToollist", "TEXT");
        e0Var.f264827c[2] = "recentUseToolList";
        e0Var.f264828d.put("recentUseToolList", "TEXT");
        e0Var.f264827c[3] = "queryState";
        e0Var.f264828d.put("queryState", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " chatroomname TEXT PRIMARY KEY ,  stickToollist TEXT,  recentUseToolList TEXT,  queryState INTEGER";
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
            if (f253782m == iHashCode) {
                try {
                    this.field_chatroomname = cursor.getString(i16);
                    this.f253789d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTools", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253783n == iHashCode) {
                try {
                    this.field_stickToollist = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTools", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253784o == iHashCode) {
                try {
                    this.field_recentUseToolList = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTools", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253785p == iHashCode) {
                try {
                    this.field_queryState = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTools", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253786q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253789d) {
            contentValues.put("chatroomname", this.field_chatroomname);
        }
        if (this.f253790e) {
            contentValues.put("stickToollist", this.field_stickToollist);
        }
        if (this.f253791f) {
            contentValues.put("recentUseToolList", this.field_recentUseToolList);
        }
        if (this.f253792g) {
            contentValues.put("queryState", Integer.valueOf(this.field_queryState));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGroupTools", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GroupTools ( ");
        ht4.e0 e0Var = f253787r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253781i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTools", "createTableSql %s", str2);
            i0Var.i("GroupTools", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GroupTools", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTools", "updateTableSql %s", str3);
            i0Var.i("GroupTools", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTools", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253787r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253788s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_chatroomname;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253780h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253780h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chatroomname")) {
            this.field_chatroomname = contentValues.getAsString("chatroomname");
            if (z16) {
                this.f253789d = true;
            }
        }
        if (contentValues.containsKey("stickToollist")) {
            this.field_stickToollist = contentValues.getAsString("stickToollist");
            if (z16) {
                this.f253790e = true;
            }
        }
        if (contentValues.containsKey("recentUseToolList")) {
            this.field_recentUseToolList = contentValues.getAsString("recentUseToolList");
            if (z16) {
                this.f253791f = true;
            }
        }
        if (contentValues.containsKey("queryState")) {
            this.field_queryState = contentValues.getAsInteger("queryState").intValue();
            if (z16) {
                this.f253792g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
