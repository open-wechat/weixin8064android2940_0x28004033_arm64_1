package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m1 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250853g;

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.a f250854h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f250855i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250856m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250857n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250858o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250859p;

    /* renamed from: q, reason: collision with root package name */
    public static final ht4.e0 f250860q;

    /* renamed from: r, reason: collision with root package name */
    public static final kt4.e f250861r;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250862d = false;
    private long field_MsgId = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250863e = false;
    private String field_CachePath = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f250864f = false;
    private long field_DownloadTime = 0;

    static {
        lt4.i0 i0Var = new lt4.i0("C2CPreloadFileCache");
        f250853g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250854h = new lt4.a("DownloadTime", "long", tableName, "");
        f250855i = new String[]{"CREATE INDEX IF NOT EXISTS MsgIdIndex ON C2CPreloadFileCache(MsgId)", "CREATE INDEX IF NOT EXISTS TimeIndex ON C2CPreloadFileCache(DownloadTime)"};
        f250856m = 74638428;
        f250857n = 1450192141;
        f250858o = 1273388949;
        f250859p = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "MsgId";
        e0Var.f264828d.put("MsgId", "LONG default '0' ");
        e0Var.f264827c[1] = "CacheName";
        e0Var.f264828d.put("CacheName", "TEXT default '' ");
        e0Var.f264827c[2] = "DownloadTime";
        e0Var.f264828d.put("DownloadTime", "LONG default '0' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " MsgId LONG default '0' ,  CacheName TEXT default '' ,  DownloadTime LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f250860q = e0Var;
        f250861r = new kt4.e();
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
            if (f250856m == iHashCode) {
                try {
                    this.field_MsgId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreloadFileCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250857n == iHashCode) {
                try {
                    this.field_CachePath = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreloadFileCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250858o == iHashCode) {
                try {
                    this.field_DownloadTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreloadFileCache", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250859p == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250862d) {
            contentValues.put("MsgId", Long.valueOf(this.field_MsgId));
        }
        if (this.field_CachePath == null) {
            this.field_CachePath = "";
        }
        if (this.f250863e) {
            contentValues.put("CacheName", this.field_CachePath);
        }
        if (this.f250864f) {
            contentValues.put("DownloadTime", Long.valueOf(this.field_DownloadTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseC2CPreloadFileCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS C2CPreloadFileCache ( ");
        ht4.e0 e0Var = f250860q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250855i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreloadFileCache", "createTableSql %s", str2);
            i0Var.i("C2CPreloadFileCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "C2CPreloadFileCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreloadFileCache", "updateTableSql %s", str3);
            i0Var.i("C2CPreloadFileCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreloadFileCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250860q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250861r;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250853g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250853g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("MsgId")) {
            this.field_MsgId = contentValues.getAsLong("MsgId").longValue();
            if (z16) {
                this.f250862d = true;
            }
        }
        if (contentValues.containsKey("CacheName")) {
            this.field_CachePath = contentValues.getAsString("CacheName");
            if (z16) {
                this.f250863e = true;
            }
        }
        if (contentValues.containsKey("DownloadTime")) {
            this.field_DownloadTime = contentValues.getAsLong("DownloadTime").longValue();
            if (z16) {
                this.f250864f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
