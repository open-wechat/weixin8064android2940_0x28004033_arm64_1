package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class p extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final ht4.e0 f251599J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f251600t;

    /* renamed from: u */
    public static final String[] f251601u;

    /* renamed from: v */
    public static final int f251602v;

    /* renamed from: w */
    public static final int f251603w;

    /* renamed from: x */
    public static final int f251604x;

    /* renamed from: y */
    public static final int f251605y;

    /* renamed from: z */
    public static final int f251606z;
    public String field_appId;
    public String field_extInfo;
    public boolean field_isServerPatch;
    public String field_newChannelApkPath;
    public int field_noticeId;
    public String field_patchPath;
    public String field_pkgName;
    public int field_scene;
    public int field_ssid;
    public long field_startTime;
    public int field_taskStatus;
    public int field_uiarea;
    public String field_userSessionId;

    /* renamed from: d */
    public boolean f251607d = true;

    /* renamed from: e */
    public boolean f251608e = true;

    /* renamed from: f */
    public boolean f251609f = true;

    /* renamed from: g */
    public boolean f251610g = true;

    /* renamed from: h */
    public boolean f251611h = true;

    /* renamed from: i */
    public boolean f251612i = true;

    /* renamed from: m */
    public boolean f251613m = true;

    /* renamed from: n */
    public boolean f251614n = true;

    /* renamed from: o */
    public boolean f251615o = true;

    /* renamed from: p */
    public boolean f251616p = true;

    /* renamed from: q */
    public boolean f251617q = true;

    /* renamed from: r */
    public boolean f251618r = true;

    /* renamed from: s */
    public boolean f251619s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ApkChannelPatchInfo");
        f251600t = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251601u = new String[0];
        f251602v = -517940617;
        f251603w = 2111942459;
        f251604x = -513502067;
        f251605y = -795999330;
        f251606z = 969538007;
        A = 93028124;
        B = 109254796;
        C = 3539835;
        D = -845384415;
        E = 1585269267;
        F = -1306498449;
        G = -1723169082;
        H = -2129294769;
        I = 108705909;
        f251599J = initAutoDBInfo(p.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "pkgName";
        e0Var.f264828d.put("pkgName", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pkgName";
        e0Var.f264827c[1] = "isServerPatch";
        e0Var.f264828d.put("isServerPatch", "INTEGER default 'false' ");
        e0Var.f264827c[2] = "patchPath";
        e0Var.f264828d.put("patchPath", "TEXT");
        e0Var.f264827c[3] = "newChannelApkPath";
        e0Var.f264828d.put("newChannelApkPath", "TEXT");
        e0Var.f264827c[4] = "taskStatus";
        e0Var.f264828d.put("taskStatus", "INTEGER");
        e0Var.f264827c[5] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[6] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[7] = TPDownloadProxyEnum.USER_SSID;
        e0Var.f264828d.put(TPDownloadProxyEnum.USER_SSID, "INTEGER");
        e0Var.f264827c[8] = "uiarea";
        e0Var.f264828d.put("uiarea", "INTEGER");
        e0Var.f264827c[9] = "noticeId";
        e0Var.f264828d.put("noticeId", "INTEGER");
        e0Var.f264827c[10] = "extInfo";
        e0Var.f264828d.put("extInfo", "TEXT");
        e0Var.f264827c[11] = "userSessionId";
        e0Var.f264828d.put("userSessionId", "TEXT");
        e0Var.f264827c[12] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " pkgName TEXT PRIMARY KEY ,  isServerPatch INTEGER default 'false' ,  patchPath TEXT,  newChannelApkPath TEXT,  taskStatus INTEGER,  appId TEXT,  scene INTEGER,  ssid INTEGER,  uiarea INTEGER,  noticeId INTEGER,  extInfo TEXT,  userSessionId TEXT,  startTime LONG";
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
            boolean z16 = true;
            if (f251602v == iHashCode) {
                try {
                    this.field_pkgName = cursor.getString(i16);
                    this.f251607d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251603w == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isServerPatch = z16;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251604x == iHashCode) {
                try {
                    this.field_patchPath = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251605y == iHashCode) {
                try {
                    this.field_newChannelApkPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251606z == iHashCode) {
                try {
                    this.field_taskStatus = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_ssid = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_uiarea = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_noticeId = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_extInfo = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_userSessionId = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseApkChannelPatchInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251607d) {
            contentValues.put("pkgName", this.field_pkgName);
        }
        if (this.f251608e) {
            if (this.field_isServerPatch) {
                contentValues.put("isServerPatch", (Integer) 1);
            } else {
                contentValues.put("isServerPatch", (Integer) 0);
            }
        }
        if (this.f251609f) {
            contentValues.put("patchPath", this.field_patchPath);
        }
        if (this.f251610g) {
            contentValues.put("newChannelApkPath", this.field_newChannelApkPath);
        }
        if (this.f251611h) {
            contentValues.put("taskStatus", Integer.valueOf(this.field_taskStatus));
        }
        if (this.f251612i) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251613m) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f251614n) {
            contentValues.put(TPDownloadProxyEnum.USER_SSID, Integer.valueOf(this.field_ssid));
        }
        if (this.f251615o) {
            contentValues.put("uiarea", Integer.valueOf(this.field_uiarea));
        }
        if (this.f251616p) {
            contentValues.put("noticeId", Integer.valueOf(this.field_noticeId));
        }
        if (this.f251617q) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.f251618r) {
            contentValues.put("userSessionId", this.field_userSessionId);
        }
        if (this.f251619s) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseApkChannelPatchInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ApkChannelPatchInfo ( ");
        ht4.e0 e0Var = f251599J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251601u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseApkChannelPatchInfo", "createTableSql %s", str2);
            i0Var.i("ApkChannelPatchInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ApkChannelPatchInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseApkChannelPatchInfo", "updateTableSql %s", str3);
            i0Var.i("ApkChannelPatchInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseApkChannelPatchInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251599J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pkgName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251600t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251600t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pkgName")) {
            this.field_pkgName = contentValues.getAsString("pkgName");
            if (z16) {
                this.f251607d = true;
            }
        }
        if (contentValues.containsKey("isServerPatch")) {
            this.field_isServerPatch = contentValues.getAsInteger("isServerPatch").intValue() != 0;
            if (z16) {
                this.f251608e = true;
            }
        }
        if (contentValues.containsKey("patchPath")) {
            this.field_patchPath = contentValues.getAsString("patchPath");
            if (z16) {
                this.f251609f = true;
            }
        }
        if (contentValues.containsKey("newChannelApkPath")) {
            this.field_newChannelApkPath = contentValues.getAsString("newChannelApkPath");
            if (z16) {
                this.f251610g = true;
            }
        }
        if (contentValues.containsKey("taskStatus")) {
            this.field_taskStatus = contentValues.getAsInteger("taskStatus").intValue();
            if (z16) {
                this.f251611h = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251612i = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f251613m = true;
            }
        }
        if (contentValues.containsKey(TPDownloadProxyEnum.USER_SSID)) {
            this.field_ssid = contentValues.getAsInteger(TPDownloadProxyEnum.USER_SSID).intValue();
            if (z16) {
                this.f251614n = true;
            }
        }
        if (contentValues.containsKey("uiarea")) {
            this.field_uiarea = contentValues.getAsInteger("uiarea").intValue();
            if (z16) {
                this.f251615o = true;
            }
        }
        if (contentValues.containsKey("noticeId")) {
            this.field_noticeId = contentValues.getAsInteger("noticeId").intValue();
            if (z16) {
                this.f251616p = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsString("extInfo");
            if (z16) {
                this.f251617q = true;
            }
        }
        if (contentValues.containsKey("userSessionId")) {
            this.field_userSessionId = contentValues.getAsString("userSessionId");
            if (z16) {
                this.f251618r = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f251619s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
