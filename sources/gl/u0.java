package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u0 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f252752h;

    /* renamed from: i */
    public static final String[] f252753i;

    /* renamed from: m */
    public static final int f252754m;

    /* renamed from: n */
    public static final int f252755n;

    /* renamed from: o */
    public static final int f252756o;

    /* renamed from: p */
    public static final int f252757p;

    /* renamed from: q */
    public static final int f252758q;

    /* renamed from: r */
    public static final ht4.e0 f252759r;

    /* renamed from: s */
    public static final kt4.e f252760s;
    public int field_aScene;
    public long field_appMsgReportContextId;
    public long field_reportTime;
    public String field_url;

    /* renamed from: d */
    public boolean f252761d = true;

    /* renamed from: e */
    public boolean f252762e = true;

    /* renamed from: f */
    public boolean f252763f = true;

    /* renamed from: g */
    public boolean f252764g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizAppMsgReportContext");
        f252752h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252753i = new String[0];
        f252754m = 664879766;
        f252755n = 116079;
        f252756o = 1931371041;
        f252757p = -1438237525;
        f252758q = 108705909;
        f252759r = initAutoDBInfo(u0.class);
        f252760s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "appMsgReportContextId";
        e0Var.f264828d.put("appMsgReportContextId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "appMsgReportContextId";
        e0Var.f264827c[1] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[2] = "reportTime";
        e0Var.f264828d.put("reportTime", "LONG");
        e0Var.f264827c[3] = "aScene";
        e0Var.f264828d.put("aScene", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " appMsgReportContextId LONG PRIMARY KEY ,  url TEXT,  reportTime LONG,  aScene INTEGER";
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
            if (f252754m == iHashCode) {
                try {
                    this.field_appMsgReportContextId = cursor.getLong(i16);
                    this.f252761d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAppMsgReportContext", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252755n == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAppMsgReportContext", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252756o == iHashCode) {
                try {
                    this.field_reportTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAppMsgReportContext", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252757p == iHashCode) {
                try {
                    this.field_aScene = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizAppMsgReportContext", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252758q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252761d) {
            contentValues.put("appMsgReportContextId", Long.valueOf(this.field_appMsgReportContextId));
        }
        if (this.f252762e) {
            contentValues.put("url", this.field_url);
        }
        if (this.f252763f) {
            contentValues.put("reportTime", Long.valueOf(this.field_reportTime));
        }
        if (this.f252764g) {
            contentValues.put("aScene", Integer.valueOf(this.field_aScene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizAppMsgReportContext", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizAppMsgReportContext ( ");
        ht4.e0 e0Var = f252759r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252753i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAppMsgReportContext", "createTableSql %s", str2);
            i0Var.i("BizAppMsgReportContext", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizAppMsgReportContext", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAppMsgReportContext", "updateTableSql %s", str3);
            i0Var.i("BizAppMsgReportContext", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizAppMsgReportContext", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252759r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252760s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_appMsgReportContextId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252752h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252752h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appMsgReportContextId")) {
            this.field_appMsgReportContextId = contentValues.getAsLong("appMsgReportContextId").longValue();
            if (z16) {
                this.f252761d = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f252762e = true;
            }
        }
        if (contentValues.containsKey("reportTime")) {
            this.field_reportTime = contentValues.getAsLong("reportTime").longValue();
            if (z16) {
                this.f252763f = true;
            }
        }
        if (contentValues.containsKey("aScene")) {
            this.field_aScene = contentValues.getAsInteger("aScene").intValue();
            if (z16) {
                this.f252764g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
