package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t7 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f252651h;

    /* renamed from: i */
    public static final String[] f252652i;

    /* renamed from: m */
    public static final int f252653m;

    /* renamed from: n */
    public static final int f252654n;

    /* renamed from: o */
    public static final int f252655o;

    /* renamed from: p */
    public static final int f252656p;

    /* renamed from: q */
    public static final int f252657q;

    /* renamed from: r */
    public static final ht4.e0 f252658r;

    /* renamed from: s */
    public static final kt4.e f252659s;
    public String field_bizName;
    public int field_frameSetHeight;
    public String field_frameSetName;
    public String field_frameSetRootPath;

    /* renamed from: d */
    public boolean f252660d = true;

    /* renamed from: e */
    public boolean f252661e = true;

    /* renamed from: f */
    public boolean f252662f = true;

    /* renamed from: g */
    public boolean f252663g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MagicSclFrameSetInfo");
        f252651h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252652i = new String[0];
        f252653m = -97801666;
        f252654n = -453798944;
        f252655o = 1817684284;
        f252656p = -540705028;
        f252657q = 108705909;
        f252658r = initAutoDBInfo(t7.class);
        f252659s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "bizName";
        e0Var.f264828d.put("bizName", "TEXT");
        e0Var.f264827c[1] = "frameSetName";
        e0Var.f264828d.put("frameSetName", "TEXT");
        e0Var.f264827c[2] = "frameSetHeight";
        e0Var.f264828d.put("frameSetHeight", "INTEGER");
        e0Var.f264827c[3] = "frameSetRootPath";
        e0Var.f264828d.put("frameSetRootPath", "TEXT");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " bizName TEXT,  frameSetName TEXT,  frameSetHeight INTEGER,  frameSetRootPath TEXT";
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
            if (f252653m == iHashCode) {
                try {
                    this.field_bizName = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMagicSclFrameSetInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252654n == iHashCode) {
                try {
                    this.field_frameSetName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMagicSclFrameSetInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252655o == iHashCode) {
                try {
                    this.field_frameSetHeight = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMagicSclFrameSetInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252656p == iHashCode) {
                try {
                    this.field_frameSetRootPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMagicSclFrameSetInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252657q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252660d) {
            contentValues.put("bizName", this.field_bizName);
        }
        if (this.f252661e) {
            contentValues.put("frameSetName", this.field_frameSetName);
        }
        if (this.f252662f) {
            contentValues.put("frameSetHeight", Integer.valueOf(this.field_frameSetHeight));
        }
        if (this.f252663g) {
            contentValues.put("frameSetRootPath", this.field_frameSetRootPath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMagicSclFrameSetInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MagicSclFrameSetInfo ( ");
        ht4.e0 e0Var = f252658r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252652i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMagicSclFrameSetInfo", "createTableSql %s", str2);
            i0Var.i("MagicSclFrameSetInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MagicSclFrameSetInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMagicSclFrameSetInfo", "updateTableSql %s", str3);
            i0Var.i("MagicSclFrameSetInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMagicSclFrameSetInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252658r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252659s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252651h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252651h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bizName")) {
            this.field_bizName = contentValues.getAsString("bizName");
            if (z16) {
                this.f252660d = true;
            }
        }
        if (contentValues.containsKey("frameSetName")) {
            this.field_frameSetName = contentValues.getAsString("frameSetName");
            if (z16) {
                this.f252661e = true;
            }
        }
        if (contentValues.containsKey("frameSetHeight")) {
            this.field_frameSetHeight = contentValues.getAsInteger("frameSetHeight").intValue();
            if (z16) {
                this.f252662f = true;
            }
        }
        if (contentValues.containsKey("frameSetRootPath")) {
            this.field_frameSetRootPath = contentValues.getAsString("frameSetRootPath");
            if (z16) {
                this.f252663g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
