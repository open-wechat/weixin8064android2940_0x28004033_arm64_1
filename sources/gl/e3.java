package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class e3 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f249100g;

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.a f249101h;

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.a f249102i;

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.a f249103m;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.a f249104n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f249105o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249106p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249107q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249108r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249109s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f249110t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f249111u;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249112d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249113e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249114f = false;
    private long field_flag;
    private String field_query;
    private long field_updateTime;

    static {
        lt4.i0 i0Var = new lt4.i0("FTS5NativeQueryClickRecallInfo");
        f249100g = i0Var;
        String str = i0Var.f300486a;
        f249101h = new lt4.a("rowid", "long", str, "");
        f249102i = new lt4.a("query", "string", str, "");
        f249103m = new lt4.a(d4.COL_UPDATETIME, "long", str, "");
        f249104n = new lt4.a("flag", "long", str, "");
        f249105o = new String[0];
        f249106p = 107944136;
        f249107q = -295931082;
        f249108r = 3145580;
        f249109s = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "query";
        e0Var.f264828d.put("query", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "query";
        e0Var.f264827c[1] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[2] = "flag";
        e0Var.f264828d.put("flag", "LONG default '0' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " query TEXT default ''  PRIMARY KEY ,  updateTime LONG default '0' ,  flag LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f249110t = e0Var;
        f249111u = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FTS5NativeQueryClickRecallInfo ( ");
        ht4.e0 e0Var = f249110t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249105o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", "createTableSql %s", str2);
            i0Var.i("FTS5NativeQueryClickRecallInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FTS5NativeQueryClickRecallInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", "updateTableSql %s", str3);
            i0Var.i("FTS5NativeQueryClickRecallInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public String D0() {
        return this.field_query;
    }

    public long E0() {
        return this.field_updateTime;
    }

    public void F0(long j16) {
        this.field_flag = j16;
        this.f249114f = true;
    }

    public void G0(String str) {
        this.field_query = str;
        this.f249112d = true;
    }

    public void I0(long j16) {
        this.field_updateTime = j16;
        this.f249113e = true;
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
            if (f249106p == iHashCode) {
                try {
                    this.field_query = cursor.getString(i16);
                    this.f249112d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249107q == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249108r == iHashCode) {
                try {
                    this.field_flag = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249109s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_query == null) {
            this.field_query = "";
        }
        if (this.f249112d) {
            contentValues.put("query", this.field_query);
        }
        if (this.f249113e) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f249114f) {
            contentValues.put("flag", Long.valueOf(this.field_flag));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249110t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249111u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_query;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249100g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249100g.f300486a;
    }

    public long replaceToDB(ht4.i0 i0Var, boolean z16) {
        it4.d dVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(this.field_query), "MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo");
            cVar.f294028d = this;
            dVar = new it4.d(this, cVar, f249111u, "MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo");
        } else {
            dVar = new it4.d(this, null, null, "MicroMsg.SDK.BaseFTS5NativeQueryClickRecallInfo");
        }
        return dVar.a(i0Var);
    }

    public long y0() {
        return this.field_flag;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("query")) {
            this.field_query = contentValues.getAsString("query");
            if (z16) {
                this.f249112d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249113e = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsLong("flag").longValue();
            if (z16) {
                this.f249114f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
