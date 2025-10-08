package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class e0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final ht4.e0 H;
    public static final kt4.e I;

    /* renamed from: q */
    public static final lt4.i0 f249059q;

    /* renamed from: r */
    public static final lt4.a f249060r;

    /* renamed from: s */
    public static final lt4.a f249061s;

    /* renamed from: t */
    public static final lt4.a f249062t;

    /* renamed from: u */
    public static final lt4.a f249063u;

    /* renamed from: v */
    public static final String[] f249064v;

    /* renamed from: w */
    public static final int f249065w;

    /* renamed from: x */
    public static final int f249066x;

    /* renamed from: y */
    public static final int f249067y;

    /* renamed from: z */
    public static final int f249068z;
    public String field_appId;
    public String field_enterPath;
    public String field_iconUrl;
    public boolean field_isGuideShown;
    public String field_nickname;
    public String field_savedImgPath;
    public long field_screenshotLastModified;
    public String field_screenshotMd5;
    public String field_screenshotPath;
    public int field_showSourceView;

    /* renamed from: d */
    public boolean f249069d = true;

    /* renamed from: e */
    public boolean f249070e = true;

    /* renamed from: f */
    public boolean f249071f = true;

    /* renamed from: g */
    public boolean f249072g = true;

    /* renamed from: h */
    public boolean f249073h = true;

    /* renamed from: i */
    public boolean f249074i = true;

    /* renamed from: m */
    public boolean f249075m = true;

    /* renamed from: n */
    public boolean f249076n = true;

    /* renamed from: o */
    public boolean f249077o = true;

    /* renamed from: p */
    public boolean f249078p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandScreenshotInfo");
        f249059q = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249060r = new lt4.a("screenshotPath", "string", tableName, "");
        f249061s = new lt4.a("screenshotLastModified", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249062t = new lt4.a("savedImgPath", "string", tableName, "");
        f249063u = new lt4.a("isGuideShown", DownloadSetting.TYPE_BOOLEAN, tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249064v = new String[]{"CREATE INDEX IF NOT EXISTS screenshotLastModifiedIndex ON AppBrandScreenshotInfo(screenshotLastModified)", "CREATE INDEX IF NOT EXISTS savedImgPathIndex ON AppBrandScreenshotInfo(savedImgPath)"};
        f249065w = -525976917;
        f249066x = 617739269;
        f249067y = 1784145464;
        f249068z = 93028124;
        A = 70690926;
        B = 1638765110;
        C = -858148067;
        D = 1639770625;
        E = -2069572545;
        F = 482701373;
        G = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "screenshotPath";
        e0Var.f264828d.put("screenshotPath", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "screenshotPath";
        e0Var.f264827c[1] = "screenshotLastModified";
        e0Var.f264828d.put("screenshotLastModified", "LONG");
        e0Var.f264827c[2] = "screenshotMd5";
        e0Var.f264828d.put("screenshotMd5", "TEXT");
        e0Var.f264827c[3] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[4] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[5] = "iconUrl";
        e0Var.f264828d.put("iconUrl", "TEXT");
        e0Var.f264827c[6] = "enterPath";
        e0Var.f264828d.put("enterPath", "TEXT");
        e0Var.f264827c[7] = "savedImgPath";
        e0Var.f264828d.put("savedImgPath", "TEXT");
        e0Var.f264827c[8] = "isGuideShown";
        e0Var.f264828d.put("isGuideShown", "INTEGER default 'false' ");
        e0Var.f264827c[9] = "showSourceView";
        e0Var.f264828d.put("showSourceView", "INTEGER default '0' ");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " screenshotPath TEXT PRIMARY KEY ,  screenshotLastModified LONG,  screenshotMd5 TEXT,  appId TEXT,  nickname TEXT,  iconUrl TEXT,  enterPath TEXT,  savedImgPath TEXT,  isGuideShown INTEGER default 'false' ,  showSourceView INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        H = e0Var;
        I = new kt4.e();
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
            boolean z16 = true;
            if (f249065w == iHashCode) {
                try {
                    this.field_screenshotPath = cursor.getString(i16);
                    this.f249069d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249066x == iHashCode) {
                try {
                    this.field_screenshotLastModified = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249067y == iHashCode) {
                try {
                    this.field_screenshotMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249068z == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_iconUrl = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_enterPath = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_savedImgPath = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isGuideShown = z16;
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_showSourceView = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandScreenshotInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249069d) {
            contentValues.put("screenshotPath", this.field_screenshotPath);
        }
        if (this.f249070e) {
            contentValues.put("screenshotLastModified", Long.valueOf(this.field_screenshotLastModified));
        }
        if (this.f249071f) {
            contentValues.put("screenshotMd5", this.field_screenshotMd5);
        }
        if (this.f249072g) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249073h) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f249074i) {
            contentValues.put("iconUrl", this.field_iconUrl);
        }
        if (this.f249075m) {
            contentValues.put("enterPath", this.field_enterPath);
        }
        if (this.f249076n) {
            contentValues.put("savedImgPath", this.field_savedImgPath);
        }
        if (this.f249077o) {
            if (this.field_isGuideShown) {
                contentValues.put("isGuideShown", (Integer) 1);
            } else {
                contentValues.put("isGuideShown", (Integer) 0);
            }
        }
        if (this.f249078p) {
            contentValues.put("showSourceView", Integer.valueOf(this.field_showSourceView));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandScreenshotInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandScreenshotInfo ( ");
        ht4.e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249064v) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandScreenshotInfo", "createTableSql %s", str2);
            i0Var.i("AppBrandScreenshotInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandScreenshotInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandScreenshotInfo", "updateTableSql %s", str3);
            i0Var.i("AppBrandScreenshotInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandScreenshotInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_screenshotPath;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249059q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249059q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("screenshotPath")) {
            this.field_screenshotPath = contentValues.getAsString("screenshotPath");
            if (z16) {
                this.f249069d = true;
            }
        }
        if (contentValues.containsKey("screenshotLastModified")) {
            this.field_screenshotLastModified = contentValues.getAsLong("screenshotLastModified").longValue();
            if (z16) {
                this.f249070e = true;
            }
        }
        if (contentValues.containsKey("screenshotMd5")) {
            this.field_screenshotMd5 = contentValues.getAsString("screenshotMd5");
            if (z16) {
                this.f249071f = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249072g = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f249073h = true;
            }
        }
        if (contentValues.containsKey("iconUrl")) {
            this.field_iconUrl = contentValues.getAsString("iconUrl");
            if (z16) {
                this.f249074i = true;
            }
        }
        if (contentValues.containsKey("enterPath")) {
            this.field_enterPath = contentValues.getAsString("enterPath");
            if (z16) {
                this.f249075m = true;
            }
        }
        if (contentValues.containsKey("savedImgPath")) {
            this.field_savedImgPath = contentValues.getAsString("savedImgPath");
            if (z16) {
                this.f249076n = true;
            }
        }
        if (contentValues.containsKey("isGuideShown")) {
            this.field_isGuideShown = contentValues.getAsInteger("isGuideShown").intValue() != 0;
            if (z16) {
                this.f249077o = true;
            }
        }
        if (contentValues.containsKey("showSourceView")) {
            this.field_showSourceView = contentValues.getAsInteger("showSourceView").intValue();
            if (z16) {
                this.f249078p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
