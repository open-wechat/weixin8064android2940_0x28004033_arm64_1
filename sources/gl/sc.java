package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sc extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f252535g;

    /* renamed from: h */
    public static final String[] f252536h;

    /* renamed from: i */
    public static final int f252537i;

    /* renamed from: m */
    public static final int f252538m;

    /* renamed from: n */
    public static final int f252539n;

    /* renamed from: o */
    public static final int f252540o;

    /* renamed from: p */
    public static final ht4.e0 f252541p;

    /* renamed from: q */
    public static final kt4.e f252542q;

    /* renamed from: d */
    public boolean f252543d = true;

    /* renamed from: e */
    public boolean f252544e = true;

    /* renamed from: f */
    public boolean f252545f = true;
    public String field_appId;
    public int field_appVersion;
    public long field_templateId;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaVersionTemplateIdMapping");
        f252535g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252536h = new String[0];
        f252537i = 93028124;
        f252538m = 1484112759;
        f252539n = 1304010549;
        f252540o = 108705909;
        f252541p = initAutoDBInfo(sc.class);
        f252542q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER");
        e0Var.f264827c[2] = "templateId";
        e0Var.f264828d.put("templateId", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT,  appVersion INTEGER,  templateId LONG";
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
            if (f252537i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252538m == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252539n == iHashCode) {
                try {
                    this.field_templateId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252540o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252543d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f252544e) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f252545f) {
            contentValues.put("templateId", Long.valueOf(this.field_templateId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaVersionTemplateIdMapping ( ");
        ht4.e0 e0Var = f252541p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252536h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", "createTableSql %s", str2);
            i0Var.i("WxaVersionTemplateIdMapping", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaVersionTemplateIdMapping", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", "updateTableSql %s", str3);
            i0Var.i("WxaVersionTemplateIdMapping", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaVersionTemplateIdMapping", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252541p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252542q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252535g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252535g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f252543d = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f252544e = true;
            }
        }
        if (contentValues.containsKey("templateId")) {
            this.field_templateId = contentValues.getAsLong("templateId").longValue();
            if (z16) {
                this.f252545f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
