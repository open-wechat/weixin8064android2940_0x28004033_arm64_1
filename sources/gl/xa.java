package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xa extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f253642i;

    /* renamed from: m */
    public static final String[] f253643m;

    /* renamed from: n */
    public static final int f253644n;

    /* renamed from: o */
    public static final int f253645o;

    /* renamed from: p */
    public static final int f253646p;

    /* renamed from: q */
    public static final int f253647q;

    /* renamed from: r */
    public static final int f253648r;

    /* renamed from: s */
    public static final int f253649s;

    /* renamed from: t */
    public static final ht4.e0 f253650t;

    /* renamed from: u */
    public static final kt4.e f253651u;
    public int field_cacheSize;
    public String field_filePath;
    public long field_storyId;
    public int field_totalSize;
    public String field_url;

    /* renamed from: d */
    public boolean f253652d = true;

    /* renamed from: e */
    public boolean f253653e = true;

    /* renamed from: f */
    public boolean f253654f = true;

    /* renamed from: g */
    public boolean f253655g = true;

    /* renamed from: h */
    public boolean f253656h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StoryVideoCacheInfo");
        f253642i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253643m = new String[0];
        f253644n = -1884251920;
        f253645o = 116079;
        f253646p = -735662143;
        f253647q = -577311387;
        f253648r = -553618781;
        f253649s = 108705909;
        f253650t = initAutoDBInfo(xa.class);
        f253651u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "storyId";
        e0Var.f264828d.put("storyId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "storyId";
        e0Var.f264827c[1] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[2] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT");
        e0Var.f264827c[3] = "totalSize";
        e0Var.f264828d.put("totalSize", "INTEGER");
        e0Var.f264827c[4] = "cacheSize";
        e0Var.f264828d.put("cacheSize", "INTEGER");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " storyId LONG PRIMARY KEY ,  url TEXT,  filePath TEXT,  totalSize INTEGER,  cacheSize INTEGER";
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
            if (f253644n == iHashCode) {
                try {
                    this.field_storyId = cursor.getLong(i16);
                    this.f253652d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryVideoCacheInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253645o == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryVideoCacheInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253646p == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryVideoCacheInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253647q == iHashCode) {
                try {
                    this.field_totalSize = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryVideoCacheInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253648r == iHashCode) {
                try {
                    this.field_cacheSize = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryVideoCacheInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253649s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253652d) {
            contentValues.put("storyId", Long.valueOf(this.field_storyId));
        }
        if (this.f253653e) {
            contentValues.put("url", this.field_url);
        }
        if (this.f253654f) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f253655g) {
            contentValues.put("totalSize", Integer.valueOf(this.field_totalSize));
        }
        if (this.f253656h) {
            contentValues.put("cacheSize", Integer.valueOf(this.field_cacheSize));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStoryVideoCacheInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StoryVideoCacheInfo ( ");
        ht4.e0 e0Var = f253650t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253643m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryVideoCacheInfo", "createTableSql %s", str2);
            i0Var.i("StoryVideoCacheInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StoryVideoCacheInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryVideoCacheInfo", "updateTableSql %s", str3);
            i0Var.i("StoryVideoCacheInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryVideoCacheInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253650t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253651u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_storyId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253642i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253642i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("storyId")) {
            this.field_storyId = contentValues.getAsLong("storyId").longValue();
            if (z16) {
                this.f253652d = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f253653e = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f253654f = true;
            }
        }
        if (contentValues.containsKey("totalSize")) {
            this.field_totalSize = contentValues.getAsInteger("totalSize").intValue();
            if (z16) {
                this.f253655g = true;
            }
        }
        if (contentValues.containsKey("cacheSize")) {
            this.field_cacheSize = contentValues.getAsInteger("cacheSize").intValue();
            if (z16) {
                this.f253656h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
