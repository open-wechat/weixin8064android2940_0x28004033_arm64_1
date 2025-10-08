package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class q8 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f252043m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f252044n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252045o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252046p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252047q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252048r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252049s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252050t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252051u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f252052v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f252053w;
    public String field_appId;
    public int field_msgState;
    public int field_msgTypeFlag;
    public String field_packageName;
    public int field_sceneFlag;
    public int field_status;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252054d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252055e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252056f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252057g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252058h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252059i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenMsgListener");
        f252043m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252044n = new String[0];
        f252045o = 93028124;
        f252046p = 908759025;
        f252047q = -892481550;
        f252048r = 1728931352;
        f252049s = -1519726489;
        f252050t = -1294486128;
        f252051u = 108705909;
        f252052v = initAutoDBInfo(q8.class);
        f252053w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "TEXT");
        e0Var.f264827c[2] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[3] = "sceneFlag";
        e0Var.f264828d.put("sceneFlag", "INTEGER default '0' ");
        e0Var.f264827c[4] = "msgTypeFlag";
        e0Var.f264828d.put("msgTypeFlag", "INTEGER default '0' ");
        e0Var.f264827c[5] = "msgState";
        e0Var.f264828d.put("msgState", "INTEGER default '0' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  packageName TEXT,  status INTEGER default '0' ,  sceneFlag INTEGER default '0' ,  msgTypeFlag INTEGER default '0' ,  msgState INTEGER default '0' ";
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
            if (f252045o == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f252054d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252046p == iHashCode) {
                try {
                    this.field_packageName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252047q == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252048r == iHashCode) {
                try {
                    this.field_sceneFlag = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252049s == iHashCode) {
                try {
                    this.field_msgTypeFlag = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252050t == iHashCode) {
                try {
                    this.field_msgState = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenMsgListener", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252051u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252054d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f252055e) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.field_packageName);
        }
        if (this.f252056f) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f252057g) {
            contentValues.put("sceneFlag", Integer.valueOf(this.field_sceneFlag));
        }
        if (this.f252058h) {
            contentValues.put("msgTypeFlag", Integer.valueOf(this.field_msgTypeFlag));
        }
        if (this.f252059i) {
            contentValues.put("msgState", Integer.valueOf(this.field_msgState));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenMsgListener", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenMsgListener ( ");
        ht4.e0 e0Var = f252052v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252044n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenMsgListener", "createTableSql %s", str2);
            i0Var.i("OpenMsgListener", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenMsgListener", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenMsgListener", "updateTableSql %s", str3);
            i0Var.i("OpenMsgListener", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenMsgListener", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252052v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252053w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252043m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252043m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f252054d = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME)) {
            this.field_packageName = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (z16) {
                this.f252055e = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f252056f = true;
            }
        }
        if (contentValues.containsKey("sceneFlag")) {
            this.field_sceneFlag = contentValues.getAsInteger("sceneFlag").intValue();
            if (z16) {
                this.f252057g = true;
            }
        }
        if (contentValues.containsKey("msgTypeFlag")) {
            this.field_msgTypeFlag = contentValues.getAsInteger("msgTypeFlag").intValue();
            if (z16) {
                this.f252058h = true;
            }
        }
        if (contentValues.containsKey("msgState")) {
            this.field_msgState = contentValues.getAsInteger("msgState").intValue();
            if (z16) {
                this.f252059i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
