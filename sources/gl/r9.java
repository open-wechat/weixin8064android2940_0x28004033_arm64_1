package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r9 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f252273m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f252274n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252275o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252276p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252277q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252278r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252279s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252280t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252281u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f252282v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f252283w;
    public long field_ScanTime;
    public int field_funcType;
    public String field_productId;
    public String field_qrcodeUrl;
    public int field_scene;
    public String field_xmlContent;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252284d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252285e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252286f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252287g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252288h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252289i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ScanHistoryItem");
        f252273m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252274n = new String[0];
        f252275o = -1051830678;
        f252276p = 310314082;
        f252277q = -825857270;
        f252278r = 1380000798;
        f252279s = -325175551;
        f252280t = 109254796;
        f252281u = 108705909;
        f252282v = initAutoDBInfo(r9.class);
        f252283w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "productId";
        e0Var.f264828d.put("productId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "productId";
        e0Var.f264827c[1] = "xmlContent";
        e0Var.f264828d.put("xmlContent", "TEXT");
        e0Var.f264827c[2] = "ScanTime";
        e0Var.f264828d.put("ScanTime", "LONG");
        e0Var.f264827c[3] = "funcType";
        e0Var.f264828d.put("funcType", "INTEGER");
        e0Var.f264827c[4] = "qrcodeUrl";
        e0Var.f264828d.put("qrcodeUrl", "TEXT");
        e0Var.f264827c[5] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " productId TEXT PRIMARY KEY ,  xmlContent TEXT,  ScanTime LONG,  funcType INTEGER,  qrcodeUrl TEXT,  scene INTEGER";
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
            if (f252275o == iHashCode) {
                try {
                    this.field_productId = cursor.getString(i16);
                    this.f252284d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252276p == iHashCode) {
                try {
                    this.field_xmlContent = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252277q == iHashCode) {
                try {
                    this.field_ScanTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252278r == iHashCode) {
                try {
                    this.field_funcType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252279s == iHashCode) {
                try {
                    this.field_qrcodeUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252280t == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanHistoryItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252281u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252284d) {
            contentValues.put("productId", this.field_productId);
        }
        if (this.f252285e) {
            contentValues.put("xmlContent", this.field_xmlContent);
        }
        if (this.f252286f) {
            contentValues.put("ScanTime", Long.valueOf(this.field_ScanTime));
        }
        if (this.f252287g) {
            contentValues.put("funcType", Integer.valueOf(this.field_funcType));
        }
        if (this.f252288h) {
            contentValues.put("qrcodeUrl", this.field_qrcodeUrl);
        }
        if (this.f252289i) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseScanHistoryItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ScanHistoryItem ( ");
        ht4.e0 e0Var = f252282v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252274n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanHistoryItem", "createTableSql %s", str2);
            i0Var.i("ScanHistoryItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ScanHistoryItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanHistoryItem", "updateTableSql %s", str3);
            i0Var.i("ScanHistoryItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanHistoryItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252282v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252283w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_productId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252273m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252273m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("productId")) {
            this.field_productId = contentValues.getAsString("productId");
            if (z16) {
                this.f252284d = true;
            }
        }
        if (contentValues.containsKey("xmlContent")) {
            this.field_xmlContent = contentValues.getAsString("xmlContent");
            if (z16) {
                this.f252285e = true;
            }
        }
        if (contentValues.containsKey("ScanTime")) {
            this.field_ScanTime = contentValues.getAsLong("ScanTime").longValue();
            if (z16) {
                this.f252286f = true;
            }
        }
        if (contentValues.containsKey("funcType")) {
            this.field_funcType = contentValues.getAsInteger("funcType").intValue();
            if (z16) {
                this.f252287g = true;
            }
        }
        if (contentValues.containsKey("qrcodeUrl")) {
            this.field_qrcodeUrl = contentValues.getAsString("qrcodeUrl");
            if (z16) {
                this.f252288h = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f252289i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
