package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zb extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f254058m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f254059n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f254060o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f254061p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f254062q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f254063r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f254064s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f254065t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f254066u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f254067v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f254068w;
    public String field_imgUrl;
    public String field_link;
    public String field_recordId;
    public String field_source;
    public long field_timeStamp;
    public String field_title;

    /* renamed from: d, reason: collision with root package name */
    public boolean f254069d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f254070e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254071f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f254072g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f254073h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f254074i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WebViewHistory");
        f254058m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f254059n = new String[0];
        f254060o = -799234740;
        f254061p = 3321850;
        f254062q = 110371416;
        f254063r = -896505829;
        f254064s = -1185088852;
        f254065t = 25573622;
        f254066u = 108705909;
        f254067v = initAutoDBInfo(zb.class);
        f254068w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "recordId";
        e0Var.f264828d.put("recordId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "recordId";
        e0Var.f264827c[1] = "link";
        e0Var.f264828d.put("link", "TEXT");
        e0Var.f264827c[2] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[3] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "TEXT");
        e0Var.f264827c[4] = "imgUrl";
        e0Var.f264828d.put("imgUrl", "TEXT");
        e0Var.f264827c[5] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " recordId TEXT PRIMARY KEY ,  link TEXT,  title TEXT,  source TEXT,  imgUrl TEXT,  timeStamp LONG";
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
            if (f254060o == iHashCode) {
                try {
                    this.field_recordId = cursor.getString(i16);
                    this.f254069d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254061p == iHashCode) {
                try {
                    this.field_link = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254062q == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254063r == iHashCode) {
                try {
                    this.field_source = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254064s == iHashCode) {
                try {
                    this.field_imgUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254065t == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWebViewHistory", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254066u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f254069d) {
            contentValues.put("recordId", this.field_recordId);
        }
        if (this.f254070e) {
            contentValues.put("link", this.field_link);
        }
        if (this.f254071f) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f254072g) {
            contentValues.put(oa.b.SOURCE, this.field_source);
        }
        if (this.f254073h) {
            contentValues.put("imgUrl", this.field_imgUrl);
        }
        if (this.f254074i) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWebViewHistory", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WebViewHistory ( ");
        ht4.e0 e0Var = f254067v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f254059n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHistory", "createTableSql %s", str2);
            i0Var.i("WebViewHistory", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WebViewHistory", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHistory", "updateTableSql %s", str3);
            i0Var.i("WebViewHistory", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWebViewHistory", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f254067v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f254068w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_recordId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f254058m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f254058m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("recordId")) {
            this.field_recordId = contentValues.getAsString("recordId");
            if (z16) {
                this.f254069d = true;
            }
        }
        if (contentValues.containsKey("link")) {
            this.field_link = contentValues.getAsString("link");
            if (z16) {
                this.f254070e = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f254071f = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsString(oa.b.SOURCE);
            if (z16) {
                this.f254072g = true;
            }
        }
        if (contentValues.containsKey("imgUrl")) {
            this.field_imgUrl = contentValues.getAsString("imgUrl");
            if (z16) {
                this.f254073h = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f254074i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
