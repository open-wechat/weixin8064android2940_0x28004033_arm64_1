package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f249547p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f249548q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249549r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249550s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249551t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249552u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249553v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249554w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249555x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249556y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249557z;
    public long field_createdTime;
    public String field_dynamicCanvas;
    public String field_dynamicInfo;
    public String field_extra;
    public String field_extra1;
    public String field_extra2;
    public String field_key;
    public String field_onetimeCanvas;
    public String field_pageId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249558d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249559e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249560f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249561g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249562h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249563i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249564m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249565n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249566o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AdDynamicCanvasInfo");
        f249547p = i0Var;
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
        f249548q = new String[0];
        f249549r = 106079;
        f249550s = -995752950;
        f249551t = -489909803;
        f249552u = -258997875;
        f249553v = 27612791;
        f249554w = -1974661781;
        f249555x = 96965648;
        f249556y = -1289032159;
        f249557z = -1289032158;
        A = 108705909;
        B = initAutoDBInfo(g.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "pageId";
        e0Var.f264828d.put("pageId", "TEXT");
        e0Var.f264827c[2] = "createdTime";
        e0Var.f264828d.put("createdTime", "LONG");
        e0Var.f264827c[3] = "dynamicInfo";
        e0Var.f264828d.put("dynamicInfo", "TEXT");
        e0Var.f264827c[4] = "dynamicCanvas";
        e0Var.f264828d.put("dynamicCanvas", "TEXT");
        e0Var.f264827c[5] = "onetimeCanvas";
        e0Var.f264828d.put("onetimeCanvas", "TEXT");
        e0Var.f264827c[6] = "extra";
        e0Var.f264828d.put("extra", "TEXT");
        e0Var.f264827c[7] = "extra1";
        e0Var.f264828d.put("extra1", "TEXT");
        e0Var.f264827c[8] = "extra2";
        e0Var.f264828d.put("extra2", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  pageId TEXT,  createdTime LONG,  dynamicInfo TEXT,  dynamicCanvas TEXT,  onetimeCanvas TEXT,  extra TEXT,  extra1 TEXT,  extra2 TEXT";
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
            if (f249549r == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f249558d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249550s == iHashCode) {
                try {
                    this.field_pageId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249551t == iHashCode) {
                try {
                    this.field_createdTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249552u == iHashCode) {
                try {
                    this.field_dynamicInfo = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249553v == iHashCode) {
                try {
                    this.field_dynamicCanvas = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249554w == iHashCode) {
                try {
                    this.field_onetimeCanvas = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249555x == iHashCode) {
                try {
                    this.field_extra = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249556y == iHashCode) {
                try {
                    this.field_extra1 = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249557z == iHashCode) {
                try {
                    this.field_extra2 = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAdDynamicCanvasInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249558d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f249559e) {
            contentValues.put("pageId", this.field_pageId);
        }
        if (this.f249560f) {
            contentValues.put("createdTime", Long.valueOf(this.field_createdTime));
        }
        if (this.f249561g) {
            contentValues.put("dynamicInfo", this.field_dynamicInfo);
        }
        if (this.f249562h) {
            contentValues.put("dynamicCanvas", this.field_dynamicCanvas);
        }
        if (this.f249563i) {
            contentValues.put("onetimeCanvas", this.field_onetimeCanvas);
        }
        if (this.f249564m) {
            contentValues.put("extra", this.field_extra);
        }
        if (this.f249565n) {
            contentValues.put("extra1", this.field_extra1);
        }
        if (this.f249566o) {
            contentValues.put("extra2", this.field_extra2);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAdDynamicCanvasInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AdDynamicCanvasInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249548q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdDynamicCanvasInfo", "createTableSql %s", str2);
            i0Var.i("AdDynamicCanvasInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AdDynamicCanvasInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdDynamicCanvasInfo", "updateTableSql %s", str3);
            i0Var.i("AdDynamicCanvasInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAdDynamicCanvasInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249547p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249547p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f249558d = true;
            }
        }
        if (contentValues.containsKey("pageId")) {
            this.field_pageId = contentValues.getAsString("pageId");
            if (z16) {
                this.f249559e = true;
            }
        }
        if (contentValues.containsKey("createdTime")) {
            this.field_createdTime = contentValues.getAsLong("createdTime").longValue();
            if (z16) {
                this.f249560f = true;
            }
        }
        if (contentValues.containsKey("dynamicInfo")) {
            this.field_dynamicInfo = contentValues.getAsString("dynamicInfo");
            if (z16) {
                this.f249561g = true;
            }
        }
        if (contentValues.containsKey("dynamicCanvas")) {
            this.field_dynamicCanvas = contentValues.getAsString("dynamicCanvas");
            if (z16) {
                this.f249562h = true;
            }
        }
        if (contentValues.containsKey("onetimeCanvas")) {
            this.field_onetimeCanvas = contentValues.getAsString("onetimeCanvas");
            if (z16) {
                this.f249563i = true;
            }
        }
        if (contentValues.containsKey("extra")) {
            this.field_extra = contentValues.getAsString("extra");
            if (z16) {
                this.f249564m = true;
            }
        }
        if (contentValues.containsKey("extra1")) {
            this.field_extra1 = contentValues.getAsString("extra1");
            if (z16) {
                this.f249565n = true;
            }
        }
        if (contentValues.containsKey("extra2")) {
            this.field_extra2 = contentValues.getAsString("extra2");
            if (z16) {
                this.f249566o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
