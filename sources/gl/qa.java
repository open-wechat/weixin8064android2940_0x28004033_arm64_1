package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qa extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f252075h;

    /* renamed from: i */
    public static final String[] f252076i;

    /* renamed from: m */
    public static final int f252077m;

    /* renamed from: n */
    public static final int f252078n;

    /* renamed from: o */
    public static final int f252079o;

    /* renamed from: p */
    public static final int f252080p;

    /* renamed from: q */
    public static final int f252081q;

    /* renamed from: r */
    public static final ht4.e0 f252082r;

    /* renamed from: s */
    public static final kt4.e f252083s;
    public long field_bottom;
    public int field_size;
    public int field_state;
    public long field_top;

    /* renamed from: d */
    public boolean f252084d = true;

    /* renamed from: e */
    public boolean f252085e = true;

    /* renamed from: f */
    public boolean f252086f = true;

    /* renamed from: g */
    public boolean f252087g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsWsFoldGroup");
        f252075h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252076i = new String[0];
        f252077m = 115029;
        f252078n = -1383228885;
        f252079o = 3530753;
        f252080p = 109757585;
        f252081q = 108705909;
        f252082r = initAutoDBInfo(qa.class);
        f252083s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "top";
        e0Var.f264828d.put("top", "LONG");
        e0Var.f264827c[1] = "bottom";
        e0Var.f264828d.put("bottom", "LONG PRIMARY KEY ");
        e0Var.f264826b = "bottom";
        e0Var.f264827c[2] = "size";
        e0Var.f264828d.put("size", "INTEGER");
        e0Var.f264827c[3] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " top LONG,  bottom LONG PRIMARY KEY ,  size INTEGER,  state INTEGER";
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
            if (f252077m == iHashCode) {
                try {
                    this.field_top = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroup", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252078n == iHashCode) {
                try {
                    this.field_bottom = cursor.getLong(i16);
                    this.f252085e = true;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroup", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252079o == iHashCode) {
                try {
                    this.field_size = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroup", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252080p == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroup", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252081q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252084d) {
            contentValues.put("top", Long.valueOf(this.field_top));
        }
        if (this.f252085e) {
            contentValues.put("bottom", Long.valueOf(this.field_bottom));
        }
        if (this.f252086f) {
            contentValues.put("size", Integer.valueOf(this.field_size));
        }
        if (this.f252087g) {
            contentValues.put("state", Integer.valueOf(this.field_state));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsWsFoldGroup", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsWsFoldGroup ( ");
        ht4.e0 e0Var = f252082r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252076i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroup", "createTableSql %s", str2);
            i0Var.i("SnsWsFoldGroup", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsWsFoldGroup", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroup", "updateTableSql %s", str3);
            i0Var.i("SnsWsFoldGroup", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroup", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252082r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252083s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_bottom);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252075h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252075h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("top")) {
            this.field_top = contentValues.getAsLong("top").longValue();
            if (z16) {
                this.f252084d = true;
            }
        }
        if (contentValues.containsKey("bottom")) {
            this.field_bottom = contentValues.getAsLong("bottom").longValue();
            if (z16) {
                this.f252085e = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsInteger("size").intValue();
            if (z16) {
                this.f252086f = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f252087g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
