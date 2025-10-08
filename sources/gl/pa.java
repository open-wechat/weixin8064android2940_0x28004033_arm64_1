package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pa extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f251847h;

    /* renamed from: i */
    public static final String[] f251848i;

    /* renamed from: m */
    public static final int f251849m;

    /* renamed from: n */
    public static final int f251850n;

    /* renamed from: o */
    public static final int f251851o;

    /* renamed from: p */
    public static final int f251852p;

    /* renamed from: q */
    public static final int f251853q;

    /* renamed from: r */
    public static final ht4.e0 f251854r;

    /* renamed from: s */
    public static final kt4.e f251855s;
    public int field_count;
    public String field_memberList;
    public long field_tagId;
    public String field_tagName;

    /* renamed from: d */
    public boolean f251856d = true;

    /* renamed from: e */
    public boolean f251857e = true;

    /* renamed from: f */
    public boolean f251858f = true;

    /* renamed from: g */
    public boolean f251859g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsTagInfo");
        f251847h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251848i = new String[0];
        f251849m = 110119509;
        f251850n = -1549184699;
        f251851o = 94851343;
        f251852p = -1341402536;
        f251853q = 108705909;
        f251854r = initAutoDBInfo(pa.class);
        f251855s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "tagId";
        e0Var.f264828d.put("tagId", "LONG default '0' ");
        e0Var.f264827c[1] = "tagName";
        e0Var.f264828d.put("tagName", "TEXT default '' ");
        e0Var.f264827c[2] = "count";
        e0Var.f264828d.put("count", "INTEGER default '0' ");
        e0Var.f264827c[3] = "memberList";
        e0Var.f264828d.put("memberList", "TEXT default '' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " tagId LONG default '0' ,  tagName TEXT default '' ,  count INTEGER default '0' ,  memberList TEXT default '' ";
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
            if (f251849m == iHashCode) {
                try {
                    this.field_tagId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsTagInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251850n == iHashCode) {
                try {
                    this.field_tagName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsTagInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251851o == iHashCode) {
                try {
                    this.field_count = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsTagInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251852p == iHashCode) {
                try {
                    this.field_memberList = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsTagInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251853q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251856d) {
            contentValues.put("tagId", Long.valueOf(this.field_tagId));
        }
        if (this.field_tagName == null) {
            this.field_tagName = "";
        }
        if (this.f251857e) {
            contentValues.put("tagName", this.field_tagName);
        }
        if (this.f251858f) {
            contentValues.put("count", Integer.valueOf(this.field_count));
        }
        if (this.field_memberList == null) {
            this.field_memberList = "";
        }
        if (this.f251859g) {
            contentValues.put("memberList", this.field_memberList);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsTagInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsTagInfo ( ");
        ht4.e0 e0Var = f251854r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251848i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsTagInfo", "createTableSql %s", str2);
            i0Var.i("SnsTagInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsTagInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsTagInfo", "updateTableSql %s", str3);
            i0Var.i("SnsTagInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsTagInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251854r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251855s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251847h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251847h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("tagId")) {
            this.field_tagId = contentValues.getAsLong("tagId").longValue();
            if (z16) {
                this.f251856d = true;
            }
        }
        if (contentValues.containsKey("tagName")) {
            this.field_tagName = contentValues.getAsString("tagName");
            if (z16) {
                this.f251857e = true;
            }
        }
        if (contentValues.containsKey("count")) {
            this.field_count = contentValues.getAsInteger("count").intValue();
            if (z16) {
                this.f251858f = true;
            }
        }
        if (contentValues.containsKey("memberList")) {
            this.field_memberList = contentValues.getAsString("memberList");
            if (z16) {
                this.f251859g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
