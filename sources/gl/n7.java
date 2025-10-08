package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class n7 extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f251218o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f251219p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f251220q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251221r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251222s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251223t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251224u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251225v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251226w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251227x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251228y;

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f251229z;
    public int field_height;
    public String field_media_fuzzy_thumbnail_md5;
    public String field_media_fuzzy_thumbnail_url;
    public String field_media_md5;
    public int field_media_type;
    public String field_media_url;
    public String field_packet_id;
    public int field_width;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251230d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251231e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251232f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251233g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251234h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251235i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251236m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251237n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LocalStoryDetail");
        f251218o = i0Var;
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
        f251219p = new String[]{"CREATE INDEX IF NOT EXISTS LocalStoryDetailPacketIdIndex ON LocalStoryDetail(packet_id)"};
        f251220q = 1939875509;
        f251221r = 2140787348;
        f251222s = 2140779171;
        f251223t = -1221029593;
        f251224u = 113126854;
        f251225v = 1806137394;
        f251226w = 138801484;
        f251227x = 138793307;
        f251228y = 108705909;
        f251229z = initAutoDBInfo(n7.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "media_type";
        e0Var.f264828d.put("media_type", "INTEGER");
        e0Var.f264827c[1] = "media_url";
        e0Var.f264828d.put("media_url", "TEXT");
        e0Var.f264827c[2] = "media_md5";
        e0Var.f264828d.put("media_md5", "TEXT");
        e0Var.f264827c[3] = "height";
        e0Var.f264828d.put("height", "INTEGER");
        e0Var.f264827c[4] = "width";
        e0Var.f264828d.put("width", "INTEGER");
        e0Var.f264827c[5] = "packet_id";
        e0Var.f264828d.put("packet_id", "TEXT");
        e0Var.f264827c[6] = "media_fuzzy_thumbnail_url";
        e0Var.f264828d.put("media_fuzzy_thumbnail_url", "TEXT");
        e0Var.f264827c[7] = "media_fuzzy_thumbnail_md5";
        e0Var.f264828d.put("media_fuzzy_thumbnail_md5", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " media_type INTEGER,  media_url TEXT,  media_md5 TEXT,  height INTEGER,  width INTEGER,  packet_id TEXT,  media_fuzzy_thumbnail_url TEXT,  media_fuzzy_thumbnail_md5 TEXT";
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
            if (f251220q == iHashCode) {
                try {
                    this.field_media_type = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251221r == iHashCode) {
                try {
                    this.field_media_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251222s == iHashCode) {
                try {
                    this.field_media_md5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251223t == iHashCode) {
                try {
                    this.field_height = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251224u == iHashCode) {
                try {
                    this.field_width = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251225v == iHashCode) {
                try {
                    this.field_packet_id = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251226w == iHashCode) {
                try {
                    this.field_media_fuzzy_thumbnail_url = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251227x == iHashCode) {
                try {
                    this.field_media_fuzzy_thumbnail_md5 = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalStoryDetail", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251228y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251230d) {
            contentValues.put("media_type", Integer.valueOf(this.field_media_type));
        }
        if (this.f251231e) {
            contentValues.put("media_url", this.field_media_url);
        }
        if (this.f251232f) {
            contentValues.put("media_md5", this.field_media_md5);
        }
        if (this.f251233g) {
            contentValues.put("height", Integer.valueOf(this.field_height));
        }
        if (this.f251234h) {
            contentValues.put("width", Integer.valueOf(this.field_width));
        }
        if (this.f251235i) {
            contentValues.put("packet_id", this.field_packet_id);
        }
        if (this.f251236m) {
            contentValues.put("media_fuzzy_thumbnail_url", this.field_media_fuzzy_thumbnail_url);
        }
        if (this.f251237n) {
            contentValues.put("media_fuzzy_thumbnail_md5", this.field_media_fuzzy_thumbnail_md5);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLocalStoryDetail", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LocalStoryDetail ( ");
        ht4.e0 e0Var = f251229z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251219p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalStoryDetail", "createTableSql %s", str2);
            i0Var.i("LocalStoryDetail", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LocalStoryDetail", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalStoryDetail", "updateTableSql %s", str3);
            i0Var.i("LocalStoryDetail", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalStoryDetail", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251229z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251218o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251218o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("media_type")) {
            this.field_media_type = contentValues.getAsInteger("media_type").intValue();
            if (z16) {
                this.f251230d = true;
            }
        }
        if (contentValues.containsKey("media_url")) {
            this.field_media_url = contentValues.getAsString("media_url");
            if (z16) {
                this.f251231e = true;
            }
        }
        if (contentValues.containsKey("media_md5")) {
            this.field_media_md5 = contentValues.getAsString("media_md5");
            if (z16) {
                this.f251232f = true;
            }
        }
        if (contentValues.containsKey("height")) {
            this.field_height = contentValues.getAsInteger("height").intValue();
            if (z16) {
                this.f251233g = true;
            }
        }
        if (contentValues.containsKey("width")) {
            this.field_width = contentValues.getAsInteger("width").intValue();
            if (z16) {
                this.f251234h = true;
            }
        }
        if (contentValues.containsKey("packet_id")) {
            this.field_packet_id = contentValues.getAsString("packet_id");
            if (z16) {
                this.f251235i = true;
            }
        }
        if (contentValues.containsKey("media_fuzzy_thumbnail_url")) {
            this.field_media_fuzzy_thumbnail_url = contentValues.getAsString("media_fuzzy_thumbnail_url");
            if (z16) {
                this.f251236m = true;
            }
        }
        if (contentValues.containsKey("media_fuzzy_thumbnail_md5")) {
            this.field_media_fuzzy_thumbnail_md5 = contentValues.getAsString("media_fuzzy_thumbnail_md5");
            if (z16) {
                this.f251237n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
