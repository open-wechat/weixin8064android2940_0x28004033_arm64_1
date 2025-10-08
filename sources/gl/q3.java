package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class q3 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f251954i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f251955m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f251956n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f251957o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f251958p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f251959q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251960r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251961s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f251962t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f251963u;
    public String field_aeskey;
    public String field_cgi;
    public String field_filePath;
    public long field_msgSvrId;
    public long field_overwriteNewMsgId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251964d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251965e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251966f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251967g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251968h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FileMsgInfo");
        f251954i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251955m = new String[0];
        f251956n = -1294411543;
        f251957o = -565909657;
        f251958p = 98437;
        f251959q = -1421131984;
        f251960r = -735662143;
        f251961s = 108705909;
        f251962t = initAutoDBInfo(q3.class);
        f251963u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgSvrId";
        e0Var.f264827c[1] = "overwriteNewMsgId";
        e0Var.f264828d.put("overwriteNewMsgId", "LONG");
        e0Var.f264827c[2] = "cgi";
        e0Var.f264828d.put("cgi", "TEXT default '' ");
        e0Var.f264827c[3] = "aeskey";
        e0Var.f264828d.put("aeskey", "TEXT default '' ");
        e0Var.f264827c[4] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT default '' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " msgSvrId LONG PRIMARY KEY ,  overwriteNewMsgId LONG,  cgi TEXT default '' ,  aeskey TEXT default '' ,  filePath TEXT default '' ";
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
            if (f251956n == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                    this.f251964d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251957o == iHashCode) {
                try {
                    this.field_overwriteNewMsgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251958p == iHashCode) {
                try {
                    this.field_cgi = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251959q == iHashCode) {
                try {
                    this.field_aeskey = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251960r == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251961s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251964d) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f251965e) {
            contentValues.put("overwriteNewMsgId", Long.valueOf(this.field_overwriteNewMsgId));
        }
        if (this.field_cgi == null) {
            this.field_cgi = "";
        }
        if (this.f251966f) {
            contentValues.put("cgi", this.field_cgi);
        }
        if (this.field_aeskey == null) {
            this.field_aeskey = "";
        }
        if (this.f251967g) {
            contentValues.put("aeskey", this.field_aeskey);
        }
        if (this.field_filePath == null) {
            this.field_filePath = "";
        }
        if (this.f251968h) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFileMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FileMsgInfo ( ");
        ht4.e0 e0Var = f251962t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251955m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileMsgInfo", "createTableSql %s", str2);
            i0Var.i("FileMsgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FileMsgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileMsgInfo", "updateTableSql %s", str3);
            i0Var.i("FileMsgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251962t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251963u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgSvrId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251954i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251954i.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "msgSvrId", Long.valueOf(this.field_msgSvrId));
            oy0.f.b(jSONObject, "overwriteNewMsgId", Long.valueOf(this.field_overwriteNewMsgId));
            oy0.f.b(jSONObject, "cgi", this.field_cgi);
            oy0.f.b(jSONObject, "aeskey", this.field_aeskey);
            oy0.f.b(jSONObject, AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f251964d = true;
            }
        }
        if (contentValues.containsKey("overwriteNewMsgId")) {
            this.field_overwriteNewMsgId = contentValues.getAsLong("overwriteNewMsgId").longValue();
            if (z16) {
                this.f251965e = true;
            }
        }
        if (contentValues.containsKey("cgi")) {
            this.field_cgi = contentValues.getAsString("cgi");
            if (z16) {
                this.f251966f = true;
            }
        }
        if (contentValues.containsKey("aeskey")) {
            this.field_aeskey = contentValues.getAsString("aeskey");
            if (z16) {
                this.f251967g = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f251968h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
