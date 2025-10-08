package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f7 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f249428g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f249429h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249430i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249431m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249432n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249433o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f249434p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f249435q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249436d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249437e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249438f = true;
    public String field_id;
    public String field_md5;
    public String field_path;

    static {
        lt4.i0 i0Var = new lt4.i0("LiveElementMediaResource");
        f249428g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249429h = new String[0];
        f249430i = 3355;
        f249431m = 3433509;
        f249432n = 107902;
        f249433o = 108705909;
        f249434p = initAutoDBInfo(f7.class);
        f249435q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[2] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  path TEXT,  md5 TEXT";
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
            if (f249430i == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f249436d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveElementMediaResource", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249431m == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveElementMediaResource", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249432n == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveElementMediaResource", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249433o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249436d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f249437e) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f249438f) {
            contentValues.put("md5", this.field_md5);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveElementMediaResource", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiveElementMediaResource ( ");
        ht4.e0 e0Var = f249434p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249429h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveElementMediaResource", "createTableSql %s", str2);
            i0Var.i("LiveElementMediaResource", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LiveElementMediaResource", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveElementMediaResource", "updateTableSql %s", str3);
            i0Var.i("LiveElementMediaResource", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveElementMediaResource", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249434p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249435q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249428g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249428g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f249436d = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f249437e = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f249438f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
