package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e4 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249115f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249116g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249117h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249118i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249119m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249120n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249121o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249122d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249123e = true;
    public String field_actionTag;
    public long field_actionTime;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveActionRecord");
        f249115f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249116g = new String[0];
        f249117h = 198284676;
        f249118i = 1851865635;
        f249119m = 108705909;
        f249120n = initAutoDBInfo(e4.class);
        f249121o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "actionTag";
        e0Var.f264828d.put("actionTag", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "actionTag";
        e0Var.f264827c[1] = "actionTime";
        e0Var.f264828d.put("actionTime", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " actionTag TEXT PRIMARY KEY ,  actionTime LONG";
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
            if (f249117h == iHashCode) {
                try {
                    this.field_actionTag = cursor.getString(i16);
                    this.f249122d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveActionRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249118i == iHashCode) {
                try {
                    this.field_actionTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveActionRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249119m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249122d) {
            contentValues.put("actionTag", this.field_actionTag);
        }
        if (this.f249123e) {
            contentValues.put("actionTime", Long.valueOf(this.field_actionTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveActionRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveActionRecord ( ");
        ht4.e0 e0Var = f249120n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249116g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveActionRecord", "createTableSql %s", str2);
            i0Var.i("FinderLiveActionRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveActionRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveActionRecord", "updateTableSql %s", str3);
            i0Var.i("FinderLiveActionRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveActionRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249120n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249121o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_actionTag;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249115f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249115f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("actionTag")) {
            this.field_actionTag = contentValues.getAsString("actionTag");
            if (z16) {
                this.f249122d = true;
            }
        }
        if (contentValues.containsKey("actionTime")) {
            this.field_actionTime = contentValues.getAsLong("actionTime").longValue();
            if (z16) {
                this.f249123e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
