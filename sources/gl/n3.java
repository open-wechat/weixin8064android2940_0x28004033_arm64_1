package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n3 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final ht4.e0 H;
    public static final kt4.e I;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.i0 f251144s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f251145t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251146u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251147v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251148w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251149x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251150y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251151z;
    public int field_actionType;
    public String field_androidUrl;
    public int field_featureId;
    public String field_helpUrl;
    public String field_iconPath;
    public String field_tag;
    public long field_timestamp;
    public String field_title;
    public String field_titlePY;
    public String field_titleShortPY;
    public String field_updateUrl;
    public String field_url;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251152d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251153e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251154f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251155g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251156h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251157i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251158m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251159n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251160o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251161p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f251162q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f251163r = true;

    static {
        lt4.i0 i0Var = new lt4.i0("Feature");
        f251144s = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251145t = new String[0];
        f251146u = -420503887;
        f251147v = 110371416;
        f251148w = -1307249055;
        f251149x = -1497890291;
        f251150y = 114586;
        f251151z = 1851881104;
        A = 116079;
        B = 805808750;
        C = -1949207578;
        D = 722979968;
        E = -738054082;
        F = 55126294;
        G = 108705909;
        H = initAutoDBInfo(n3.class);
        I = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "featureId";
        e0Var.f264828d.put("featureId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "featureId";
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[2] = "titlePY";
        e0Var.f264828d.put("titlePY", "TEXT");
        e0Var.f264827c[3] = "titleShortPY";
        e0Var.f264828d.put("titleShortPY", "TEXT");
        e0Var.f264827c[4] = "tag";
        e0Var.f264828d.put("tag", "TEXT");
        e0Var.f264827c[5] = "actionType";
        e0Var.f264828d.put("actionType", "INTEGER default '0' ");
        e0Var.f264827c[6] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[7] = "helpUrl";
        e0Var.f264828d.put("helpUrl", "TEXT");
        e0Var.f264827c[8] = "updateUrl";
        e0Var.f264828d.put("updateUrl", "TEXT");
        e0Var.f264827c[9] = "androidUrl";
        e0Var.f264828d.put("androidUrl", "TEXT");
        e0Var.f264827c[10] = "iconPath";
        e0Var.f264828d.put("iconPath", "TEXT");
        e0Var.f264827c[11] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG default '0' ");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " featureId INTEGER PRIMARY KEY ,  title TEXT,  titlePY TEXT,  titleShortPY TEXT,  tag TEXT,  actionType INTEGER default '0' ,  url TEXT,  helpUrl TEXT,  updateUrl TEXT,  androidUrl TEXT,  iconPath TEXT,  timestamp LONG default '0' ";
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
            if (f251146u == iHashCode) {
                try {
                    this.field_featureId = cursor.getInt(i16);
                    this.f251152d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251147v == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251148w == iHashCode) {
                try {
                    this.field_titlePY = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251149x == iHashCode) {
                try {
                    this.field_titleShortPY = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251150y == iHashCode) {
                try {
                    this.field_tag = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251151z == iHashCode) {
                try {
                    this.field_actionType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_helpUrl = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_updateUrl = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_androidUrl = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_iconPath = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFeature", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251152d) {
            contentValues.put("featureId", Integer.valueOf(this.field_featureId));
        }
        if (this.f251153e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f251154f) {
            contentValues.put("titlePY", this.field_titlePY);
        }
        if (this.f251155g) {
            contentValues.put("titleShortPY", this.field_titleShortPY);
        }
        if (this.f251156h) {
            contentValues.put("tag", this.field_tag);
        }
        if (this.f251157i) {
            contentValues.put("actionType", Integer.valueOf(this.field_actionType));
        }
        if (this.f251158m) {
            contentValues.put("url", this.field_url);
        }
        if (this.f251159n) {
            contentValues.put("helpUrl", this.field_helpUrl);
        }
        if (this.f251160o) {
            contentValues.put("updateUrl", this.field_updateUrl);
        }
        if (this.f251161p) {
            contentValues.put("androidUrl", this.field_androidUrl);
        }
        if (this.f251162q) {
            contentValues.put("iconPath", this.field_iconPath);
        }
        if (this.f251163r) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFeature", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS Feature ( ");
        ht4.e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251145t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFeature", "createTableSql %s", str2);
            i0Var.i("Feature", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "Feature", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFeature", "updateTableSql %s", str3);
            i0Var.i("Feature", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFeature", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_featureId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251144s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251144s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("featureId")) {
            this.field_featureId = contentValues.getAsInteger("featureId").intValue();
            if (z16) {
                this.f251152d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f251153e = true;
            }
        }
        if (contentValues.containsKey("titlePY")) {
            this.field_titlePY = contentValues.getAsString("titlePY");
            if (z16) {
                this.f251154f = true;
            }
        }
        if (contentValues.containsKey("titleShortPY")) {
            this.field_titleShortPY = contentValues.getAsString("titleShortPY");
            if (z16) {
                this.f251155g = true;
            }
        }
        if (contentValues.containsKey("tag")) {
            this.field_tag = contentValues.getAsString("tag");
            if (z16) {
                this.f251156h = true;
            }
        }
        if (contentValues.containsKey("actionType")) {
            this.field_actionType = contentValues.getAsInteger("actionType").intValue();
            if (z16) {
                this.f251157i = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f251158m = true;
            }
        }
        if (contentValues.containsKey("helpUrl")) {
            this.field_helpUrl = contentValues.getAsString("helpUrl");
            if (z16) {
                this.f251159n = true;
            }
        }
        if (contentValues.containsKey("updateUrl")) {
            this.field_updateUrl = contentValues.getAsString("updateUrl");
            if (z16) {
                this.f251160o = true;
            }
        }
        if (contentValues.containsKey("androidUrl")) {
            this.field_androidUrl = contentValues.getAsString("androidUrl");
            if (z16) {
                this.f251161p = true;
            }
        }
        if (contentValues.containsKey("iconPath")) {
            this.field_iconPath = contentValues.getAsString("iconPath");
            if (z16) {
                this.f251162q = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f251163r = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
