package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o1 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f251412g;

    /* renamed from: h */
    public static final String[] f251413h;

    /* renamed from: i */
    public static final int f251414i;

    /* renamed from: m */
    public static final int f251415m;

    /* renamed from: n */
    public static final int f251416n;

    /* renamed from: o */
    public static final int f251417o;

    /* renamed from: p */
    public static final ht4.e0 f251418p;

    /* renamed from: q */
    public static final kt4.e f251419q;

    /* renamed from: d */
    public boolean f251420d = true;

    /* renamed from: e */
    public boolean f251421e = true;

    /* renamed from: f */
    public boolean f251422f = true;
    public long field_canvasId;
    public String field_canvasXml;
    public long field_createTime;

    static {
        lt4.i0 i0Var = new lt4.i0("CanvasInfo");
        f251412g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251413h = new String[0];
        f251414i = -105740141;
        f251415m = 1017037727;
        f251416n = 1369213417;
        f251417o = 108705909;
        f251418p = initAutoDBInfo(o1.class);
        f251419q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "canvasId";
        e0Var.f264828d.put("canvasId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "canvasId";
        e0Var.f264827c[1] = "canvasXml";
        e0Var.f264828d.put("canvasXml", "TEXT");
        e0Var.f264827c[2] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " canvasId LONG PRIMARY KEY ,  canvasXml TEXT,  createTime LONG";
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
            if (f251414i == iHashCode) {
                try {
                    this.field_canvasId = cursor.getLong(i16);
                    this.f251420d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCanvasInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251415m == iHashCode) {
                try {
                    this.field_canvasXml = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCanvasInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251416n == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCanvasInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251417o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251420d) {
            contentValues.put("canvasId", Long.valueOf(this.field_canvasId));
        }
        if (this.f251421e) {
            contentValues.put("canvasXml", this.field_canvasXml);
        }
        if (this.f251422f) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCanvasInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CanvasInfo ( ");
        ht4.e0 e0Var = f251418p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251413h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCanvasInfo", "createTableSql %s", str2);
            i0Var.i("CanvasInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CanvasInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCanvasInfo", "updateTableSql %s", str3);
            i0Var.i("CanvasInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCanvasInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251418p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251419q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_canvasId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251412g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251412g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("canvasId")) {
            this.field_canvasId = contentValues.getAsLong("canvasId").longValue();
            if (z16) {
                this.f251420d = true;
            }
        }
        if (contentValues.containsKey("canvasXml")) {
            this.field_canvasXml = contentValues.getAsString("canvasXml");
            if (z16) {
                this.f251421e = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f251422f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
