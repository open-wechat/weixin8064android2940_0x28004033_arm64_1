package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s9 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f252473p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f252474q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252475r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252476s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252477t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252478u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252479v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252480w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f252481x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252482y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252483z;
    public String field_brand;
    public String field_fromLang;
    public String field_originMD5;
    public String field_originalImageAesKey;
    public String field_originalImageFileId;
    public String field_resultFile;
    public String field_resultImageAesKey;
    public String field_resultImageFileId;
    public String field_toLang;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252484d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252485e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252486f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252487g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252488h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252489i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252490m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252491n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252492o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ScanTranslationResult");
        f252473p = i0Var;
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
        f252474q = new String[0];
        f252475r = -199335784;
        f252476s = -572269767;
        f252477t = -1244907336;
        f252478u = -869114103;
        f252479v = 93997959;
        f252480w = -497289631;
        f252481x = -643945030;
        f252482y = 1814761621;
        f252483z = 1668106222;
        A = 108705909;
        B = initAutoDBInfo(s9.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "originMD5";
        e0Var.f264828d.put("originMD5", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "originMD5";
        e0Var.f264827c[1] = "resultFile";
        e0Var.f264828d.put("resultFile", "TEXT");
        e0Var.f264827c[2] = "fromLang";
        e0Var.f264828d.put("fromLang", "TEXT");
        e0Var.f264827c[3] = "toLang";
        e0Var.f264828d.put("toLang", "TEXT");
        e0Var.f264827c[4] = "brand";
        e0Var.f264828d.put("brand", "TEXT");
        e0Var.f264827c[5] = "originalImageFileId";
        e0Var.f264828d.put("originalImageFileId", "TEXT");
        e0Var.f264827c[6] = "originalImageAesKey";
        e0Var.f264828d.put("originalImageAesKey", "TEXT");
        e0Var.f264827c[7] = "resultImageFileId";
        e0Var.f264828d.put("resultImageFileId", "TEXT");
        e0Var.f264827c[8] = "resultImageAesKey";
        e0Var.f264828d.put("resultImageAesKey", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " originMD5 TEXT PRIMARY KEY ,  resultFile TEXT,  fromLang TEXT,  toLang TEXT,  brand TEXT,  originalImageFileId TEXT,  originalImageAesKey TEXT,  resultImageFileId TEXT,  resultImageAesKey TEXT";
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
            if (f252475r == iHashCode) {
                try {
                    this.field_originMD5 = cursor.getString(i16);
                    this.f252484d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252476s == iHashCode) {
                try {
                    this.field_resultFile = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252477t == iHashCode) {
                try {
                    this.field_fromLang = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252478u == iHashCode) {
                try {
                    this.field_toLang = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252479v == iHashCode) {
                try {
                    this.field_brand = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252480w == iHashCode) {
                try {
                    this.field_originalImageFileId = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252481x == iHashCode) {
                try {
                    this.field_originalImageAesKey = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252482y == iHashCode) {
                try {
                    this.field_resultImageFileId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252483z == iHashCode) {
                try {
                    this.field_resultImageAesKey = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseScanTranslationResult", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f252484d) {
            contentValues.put("originMD5", this.field_originMD5);
        }
        if (this.f252485e) {
            contentValues.put("resultFile", this.field_resultFile);
        }
        if (this.f252486f) {
            contentValues.put("fromLang", this.field_fromLang);
        }
        if (this.f252487g) {
            contentValues.put("toLang", this.field_toLang);
        }
        if (this.f252488h) {
            contentValues.put("brand", this.field_brand);
        }
        if (this.f252489i) {
            contentValues.put("originalImageFileId", this.field_originalImageFileId);
        }
        if (this.f252490m) {
            contentValues.put("originalImageAesKey", this.field_originalImageAesKey);
        }
        if (this.f252491n) {
            contentValues.put("resultImageFileId", this.field_resultImageFileId);
        }
        if (this.f252492o) {
            contentValues.put("resultImageAesKey", this.field_resultImageAesKey);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseScanTranslationResult", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ScanTranslationResult ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252474q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanTranslationResult", "createTableSql %s", str2);
            i0Var.i("ScanTranslationResult", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ScanTranslationResult", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanTranslationResult", "updateTableSql %s", str3);
            i0Var.i("ScanTranslationResult", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseScanTranslationResult", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_originMD5;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252473p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252473p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("originMD5")) {
            this.field_originMD5 = contentValues.getAsString("originMD5");
            if (z16) {
                this.f252484d = true;
            }
        }
        if (contentValues.containsKey("resultFile")) {
            this.field_resultFile = contentValues.getAsString("resultFile");
            if (z16) {
                this.f252485e = true;
            }
        }
        if (contentValues.containsKey("fromLang")) {
            this.field_fromLang = contentValues.getAsString("fromLang");
            if (z16) {
                this.f252486f = true;
            }
        }
        if (contentValues.containsKey("toLang")) {
            this.field_toLang = contentValues.getAsString("toLang");
            if (z16) {
                this.f252487g = true;
            }
        }
        if (contentValues.containsKey("brand")) {
            this.field_brand = contentValues.getAsString("brand");
            if (z16) {
                this.f252488h = true;
            }
        }
        if (contentValues.containsKey("originalImageFileId")) {
            this.field_originalImageFileId = contentValues.getAsString("originalImageFileId");
            if (z16) {
                this.f252489i = true;
            }
        }
        if (contentValues.containsKey("originalImageAesKey")) {
            this.field_originalImageAesKey = contentValues.getAsString("originalImageAesKey");
            if (z16) {
                this.f252490m = true;
            }
        }
        if (contentValues.containsKey("resultImageFileId")) {
            this.field_resultImageFileId = contentValues.getAsString("resultImageFileId");
            if (z16) {
                this.f252491n = true;
            }
        }
        if (contentValues.containsKey("resultImageAesKey")) {
            this.field_resultImageAesKey = contentValues.getAsString("resultImageAesKey");
            if (z16) {
                this.f252492o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
