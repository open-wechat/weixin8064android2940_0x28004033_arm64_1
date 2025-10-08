package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l3 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f250719m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f250720n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250721o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250722p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250723q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250724r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250725s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250726t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250727u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f250728v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f250729w;
    public String field_content;
    public long field_localId;
    public int field_subtype;
    public String field_tagContent;
    public long field_time;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250730d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250731e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250732f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250733g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250734h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250735i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FavSearchInfo");
        f250719m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250720n = new String[]{"CREATE INDEX IF NOT EXISTS FavSearchInfo_Content_Index ON FavSearchInfo(content)", "CREATE INDEX IF NOT EXISTS FavSearchInfo_TagContent_Index ON FavSearchInfo(tagContent)", "CREATE INDEX IF NOT EXISTS FavSearchInfo_SubType_Index ON FavSearchInfo(subtype)"};
        f250721o = 338409958;
        f250722p = 951530617;
        f250723q = 1186868095;
        f250724r = 3560141;
        f250725s = 3575610;
        f250726t = -1867567750;
        f250727u = 108705909;
        f250728v = initAutoDBInfo(l3.class);
        f250729w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[2] = "tagContent";
        e0Var.f264828d.put("tagContent", "TEXT");
        e0Var.f264827c[3] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[4] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[5] = "subtype";
        e0Var.f264828d.put("subtype", "INTEGER default '0' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  content TEXT,  tagContent TEXT,  time LONG,  type INTEGER,  subtype INTEGER default '0' ";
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
            if (f250721o == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.f250730d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250722p == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250723q == iHashCode) {
                try {
                    this.field_tagContent = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250724r == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250725s == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250726t == iHashCode) {
                try {
                    this.field_subtype = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavSearchInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250727u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250730d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f250731e) {
            contentValues.put("content", this.field_content);
        }
        if (this.f250732f) {
            contentValues.put("tagContent", this.field_tagContent);
        }
        if (this.f250733g) {
            contentValues.put("time", Long.valueOf(this.field_time));
        }
        if (this.f250734h) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250735i) {
            contentValues.put("subtype", Integer.valueOf(this.field_subtype));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavSearchInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavSearchInfo ( ");
        ht4.e0 e0Var = f250728v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250720n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavSearchInfo", "createTableSql %s", str2);
            i0Var.i("FavSearchInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavSearchInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavSearchInfo", "updateTableSql %s", str3);
            i0Var.i("FavSearchInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavSearchInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250728v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250729w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250719m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250719m.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_LOCALID, Long.valueOf(this.field_localId));
            oy0.f.b(jSONObject, "content", this.field_content);
            oy0.f.b(jSONObject, "tagContent", this.field_tagContent);
            oy0.f.b(jSONObject, "time", Long.valueOf(this.field_time));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "subtype", Integer.valueOf(this.field_subtype));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f250730d = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250731e = true;
            }
        }
        if (contentValues.containsKey("tagContent")) {
            this.field_tagContent = contentValues.getAsString("tagContent");
            if (z16) {
                this.f250732f = true;
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f250733g = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250734h = true;
            }
        }
        if (contentValues.containsKey("subtype")) {
            this.field_subtype = contentValues.getAsInteger("subtype").intValue();
            if (z16) {
                this.f250735i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
