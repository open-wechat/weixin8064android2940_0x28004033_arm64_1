package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oc extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f251588g;

    /* renamed from: h */
    public static final String[] f251589h;

    /* renamed from: i */
    public static final int f251590i;

    /* renamed from: m */
    public static final int f251591m;

    /* renamed from: n */
    public static final int f251592n;

    /* renamed from: o */
    public static final int f251593o;

    /* renamed from: p */
    public static final ht4.e0 f251594p;

    /* renamed from: q */
    public static final kt4.e f251595q;

    /* renamed from: d */
    public boolean f251596d = true;

    /* renamed from: e */
    public boolean f251597e = true;

    /* renamed from: f */
    public boolean f251598f = true;
    public String field_pluginAppID;
    public int field_pluginAppVersion;
    public String field_pluginStringVersion;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaPluginCodeVersionInfo");
        f251588g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251589h = new String[0];
        f251590i = 869640073;
        f251591m = -1159730422;
        f251592n = -1177314540;
        f251593o = 108705909;
        f251594p = initAutoDBInfo(oc.class);
        f251595q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "pluginAppID";
        e0Var.f264828d.put("pluginAppID", "TEXT");
        e0Var.f264827c[1] = "pluginAppVersion";
        e0Var.f264828d.put("pluginAppVersion", "INTEGER");
        e0Var.f264827c[2] = "pluginStringVersion";
        e0Var.f264828d.put("pluginStringVersion", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " pluginAppID TEXT,  pluginAppVersion INTEGER,  pluginStringVersion TEXT";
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
            if (f251590i == iHashCode) {
                try {
                    this.field_pluginAppID = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251591m == iHashCode) {
                try {
                    this.field_pluginAppVersion = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251592n == iHashCode) {
                try {
                    this.field_pluginStringVersion = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251593o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251596d) {
            contentValues.put("pluginAppID", this.field_pluginAppID);
        }
        if (this.f251597e) {
            contentValues.put("pluginAppVersion", Integer.valueOf(this.field_pluginAppVersion));
        }
        if (this.f251598f) {
            contentValues.put("pluginStringVersion", this.field_pluginStringVersion);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaPluginCodeVersionInfo ( ");
        ht4.e0 e0Var = f251594p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251589h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", "createTableSql %s", str2);
            i0Var.i("WxaPluginCodeVersionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaPluginCodeVersionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", "updateTableSql %s", str3);
            i0Var.i("WxaPluginCodeVersionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPluginCodeVersionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251594p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251595q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251588g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251588g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pluginAppID")) {
            this.field_pluginAppID = contentValues.getAsString("pluginAppID");
            if (z16) {
                this.f251596d = true;
            }
        }
        if (contentValues.containsKey("pluginAppVersion")) {
            this.field_pluginAppVersion = contentValues.getAsInteger("pluginAppVersion").intValue();
            if (z16) {
                this.f251597e = true;
            }
        }
        if (contentValues.containsKey("pluginStringVersion")) {
            this.field_pluginStringVersion = contentValues.getAsString("pluginStringVersion");
            if (z16) {
                this.f251598f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
