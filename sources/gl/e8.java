package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e8 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f249185g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f249186h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249187i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249188m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249189n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249190o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f249191p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f249192q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249193d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249194e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249195f = true;
    public long field_cacheTime;
    public boolean field_isKeyView;
    public String field_reportStr;

    static {
        lt4.i0 i0Var = new lt4.i0("NewUserBehaviourCache");
        f249185g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249186h = new String[0];
        f249187i = -553589393;
        f249188m = -353340323;
        f249189n = -1395176166;
        f249190o = 108705909;
        f249191p = initAutoDBInfo(e8.class);
        f249192q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "cacheTime";
        e0Var.f264828d.put("cacheTime", "LONG");
        e0Var.f264827c[1] = "reportStr";
        e0Var.f264828d.put("reportStr", "TEXT");
        e0Var.f264827c[2] = "isKeyView";
        e0Var.f264828d.put("isKeyView", "INTEGER");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " cacheTime LONG,  reportStr TEXT,  isKeyView INTEGER";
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
            if (f249187i == iHashCode) {
                try {
                    this.field_cacheTime = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewUserBehaviourCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249188m == iHashCode) {
                try {
                    this.field_reportStr = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewUserBehaviourCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249189n == iHashCode) {
                try {
                    this.field_isKeyView = cursor.getInt(i16) != 0;
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewUserBehaviourCache", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249190o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249193d) {
            contentValues.put("cacheTime", Long.valueOf(this.field_cacheTime));
        }
        if (this.f249194e) {
            contentValues.put("reportStr", this.field_reportStr);
        }
        if (this.f249195f) {
            if (this.field_isKeyView) {
                contentValues.put("isKeyView", (Integer) 1);
            } else {
                contentValues.put("isKeyView", (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewUserBehaviourCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS NewUserBehaviourCache ( ");
        ht4.e0 e0Var = f249191p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249186h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewUserBehaviourCache", "createTableSql %s", str2);
            i0Var.i("NewUserBehaviourCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "NewUserBehaviourCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewUserBehaviourCache", "updateTableSql %s", str3);
            i0Var.i("NewUserBehaviourCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewUserBehaviourCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249191p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249192q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249185g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249185g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("cacheTime")) {
            this.field_cacheTime = contentValues.getAsLong("cacheTime").longValue();
            if (z16) {
                this.f249193d = true;
            }
        }
        if (contentValues.containsKey("reportStr")) {
            this.field_reportStr = contentValues.getAsString("reportStr");
            if (z16) {
                this.f249194e = true;
            }
        }
        if (contentValues.containsKey("isKeyView")) {
            this.field_isKeyView = contentValues.getAsInteger("isKeyView").intValue() != 0;
            if (z16) {
                this.f249195f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
