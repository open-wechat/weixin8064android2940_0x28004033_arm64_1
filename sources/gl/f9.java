package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f9 extends ht4.f0 {
    public static final String[] A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f249459J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final ht4.e0 W;
    public static final kt4.e X;

    /* renamed from: z, reason: collision with root package name */
    public static final lt4.i0 f249460z;
    public String field_appId;
    public long field_cmdSequence;
    public boolean field_firstTimeTried;
    public long field_lastRetryTime;
    public String field_localRequestAppId;
    public String field_localRequestKey;
    public String field_localRequestUsername;
    public int field_networkType;
    public String field_packageKey;
    public int field_packageType;
    public String field_pkgMd5;
    public int field_reportId;
    public int field_retriedCount;
    public long field_retryInterval;
    public int field_retryTimes;
    public int field_scene;
    public boolean field_splitDownloadURLCgi;
    public int field_type;
    public int field_version;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249461d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249462e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249463f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249464g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249465h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249466i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249467m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249468n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249469o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f249470p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f249471q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f249472r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f249473s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f249474t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f249475u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f249476v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f249477w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f249478x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f249479y = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PredownloadCmdGetCodePersistentInfo2");
        f249460z = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new String[0];
        B = 93028124;
        C = 351608024;
        D = 3575610;
        E = -1148297858;
        F = 198222360;
        G = -1174977651;
        H = -1940613496;
        I = -986540014;
        f249459J = 29312057;
        K = 908960928;
        L = 1493724063;
        M = 1279317997;
        N = -427040401;
        P = -1821065992;
        Q = 109254796;
        R = -692288741;
        S = 1211737883;
        T = -226126438;
        U = 535054552;
        V = 108705909;
        W = initAutoDBInfo(f9.class);
        X = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[19];
        String[] strArr = new String[20];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "retryTimes";
        e0Var.f264828d.put("retryTimes", "INTEGER");
        e0Var.f264827c[4] = "retriedCount";
        e0Var.f264828d.put("retriedCount", "INTEGER");
        e0Var.f264827c[5] = "retryInterval";
        e0Var.f264828d.put("retryInterval", "LONG");
        e0Var.f264827c[6] = "networkType";
        e0Var.f264828d.put("networkType", "INTEGER");
        e0Var.f264827c[7] = "pkgMd5";
        e0Var.f264828d.put("pkgMd5", "TEXT");
        e0Var.f264827c[8] = "packageKey";
        e0Var.f264828d.put("packageKey", "TEXT");
        e0Var.f264827c[9] = "packageType";
        e0Var.f264828d.put("packageType", "INTEGER default '0' ");
        e0Var.f264827c[10] = "lastRetryTime";
        e0Var.f264828d.put("lastRetryTime", "LONG");
        e0Var.f264827c[11] = "firstTimeTried";
        e0Var.f264828d.put("firstTimeTried", "INTEGER");
        e0Var.f264827c[12] = "reportId";
        e0Var.f264828d.put("reportId", "INTEGER");
        e0Var.f264827c[13] = "splitDownloadURLCgi";
        e0Var.f264828d.put("splitDownloadURLCgi", "INTEGER");
        e0Var.f264827c[14] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[15] = "cmdSequence";
        e0Var.f264828d.put("cmdSequence", "LONG");
        e0Var.f264827c[16] = "localRequestKey";
        e0Var.f264828d.put("localRequestKey", "TEXT");
        e0Var.f264827c[17] = "localRequestUsername";
        e0Var.f264828d.put("localRequestUsername", "TEXT");
        e0Var.f264827c[18] = "localRequestAppId";
        e0Var.f264828d.put("localRequestAppId", "TEXT");
        e0Var.f264827c[19] = "rowid";
        e0Var.f264829e = " appId TEXT,  version INTEGER,  type INTEGER,  retryTimes INTEGER,  retriedCount INTEGER,  retryInterval LONG,  networkType INTEGER,  pkgMd5 TEXT,  packageKey TEXT,  packageType INTEGER default '0' ,  lastRetryTime LONG,  firstTimeTried INTEGER,  reportId INTEGER,  splitDownloadURLCgi INTEGER,  scene INTEGER,  cmdSequence LONG,  localRequestKey TEXT,  localRequestUsername TEXT,  localRequestAppId TEXT";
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
            if (B == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_retryTimes = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_retriedCount = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_retryInterval = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_networkType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_pkgMd5 = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249459J == iHashCode) {
                try {
                    this.field_packageKey = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_packageType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_lastRetryTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else {
                boolean z16 = true;
                if (M == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_firstTimeTried = z16;
                    } catch (Throwable th17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th17, "convertFrom %s", columnNames[i16]);
                        String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (N == iHashCode) {
                    try {
                        this.field_reportId = cursor.getInt(i16);
                    } catch (Throwable th18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th18, "convertFrom %s", columnNames[i16]);
                        String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (P == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_splitDownloadURLCgi = z16;
                    } catch (Throwable th19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th19, "convertFrom %s", columnNames[i16]);
                        String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Q == iHashCode) {
                    try {
                        this.field_scene = cursor.getInt(i16);
                    } catch (Throwable th20) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th20, "convertFrom %s", columnNames[i16]);
                        String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (R == iHashCode) {
                    try {
                        this.field_cmdSequence = cursor.getLong(i16);
                    } catch (Throwable th21) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th21, "convertFrom %s", columnNames[i16]);
                        String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (S == iHashCode) {
                    try {
                        this.field_localRequestKey = cursor.getString(i16);
                    } catch (Throwable th22) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th22, "convertFrom %s", columnNames[i16]);
                        String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (T == iHashCode) {
                    try {
                        this.field_localRequestUsername = cursor.getString(i16);
                    } catch (Throwable th23) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th23, "convertFrom %s", columnNames[i16]);
                        String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (U == iHashCode) {
                    try {
                        this.field_localRequestAppId = cursor.getString(i16);
                    } catch (Throwable th24) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", th24, "convertFrom %s", columnNames[i16]);
                        String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (V == iHashCode) {
                    this.systemRowid = cursor.getLong(i16);
                }
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249461d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249462e) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f249463f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249464g) {
            contentValues.put("retryTimes", Integer.valueOf(this.field_retryTimes));
        }
        if (this.f249465h) {
            contentValues.put("retriedCount", Integer.valueOf(this.field_retriedCount));
        }
        if (this.f249466i) {
            contentValues.put("retryInterval", Long.valueOf(this.field_retryInterval));
        }
        if (this.f249467m) {
            contentValues.put("networkType", Integer.valueOf(this.field_networkType));
        }
        if (this.f249468n) {
            contentValues.put("pkgMd5", this.field_pkgMd5);
        }
        if (this.f249469o) {
            contentValues.put("packageKey", this.field_packageKey);
        }
        if (this.f249470p) {
            contentValues.put("packageType", Integer.valueOf(this.field_packageType));
        }
        if (this.f249471q) {
            contentValues.put("lastRetryTime", Long.valueOf(this.field_lastRetryTime));
        }
        if (this.f249472r) {
            if (this.field_firstTimeTried) {
                contentValues.put("firstTimeTried", (Integer) 1);
            } else {
                contentValues.put("firstTimeTried", (Integer) 0);
            }
        }
        if (this.f249473s) {
            contentValues.put("reportId", Integer.valueOf(this.field_reportId));
        }
        if (this.f249474t) {
            if (this.field_splitDownloadURLCgi) {
                contentValues.put("splitDownloadURLCgi", (Integer) 1);
            } else {
                contentValues.put("splitDownloadURLCgi", (Integer) 0);
            }
        }
        if (this.f249475u) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f249476v) {
            contentValues.put("cmdSequence", Long.valueOf(this.field_cmdSequence));
        }
        if (this.f249477w) {
            contentValues.put("localRequestKey", this.field_localRequestKey);
        }
        if (this.f249478x) {
            contentValues.put("localRequestUsername", this.field_localRequestUsername);
        }
        if (this.f249479y) {
            contentValues.put("localRequestAppId", this.field_localRequestAppId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PredownloadCmdGetCodePersistentInfo2 ( ");
        ht4.e0 e0Var = W;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : A) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", "createTableSql %s", str2);
            i0Var.i("PredownloadCmdGetCodePersistentInfo2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PredownloadCmdGetCodePersistentInfo2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", "updateTableSql %s", str3);
            i0Var.i("PredownloadCmdGetCodePersistentInfo2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadCmdGetCodePersistentInfo2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return W;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return X;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249460z;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249460z.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249461d = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f249462e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249463f = true;
            }
        }
        if (contentValues.containsKey("retryTimes")) {
            this.field_retryTimes = contentValues.getAsInteger("retryTimes").intValue();
            if (z16) {
                this.f249464g = true;
            }
        }
        if (contentValues.containsKey("retriedCount")) {
            this.field_retriedCount = contentValues.getAsInteger("retriedCount").intValue();
            if (z16) {
                this.f249465h = true;
            }
        }
        if (contentValues.containsKey("retryInterval")) {
            this.field_retryInterval = contentValues.getAsLong("retryInterval").longValue();
            if (z16) {
                this.f249466i = true;
            }
        }
        if (contentValues.containsKey("networkType")) {
            this.field_networkType = contentValues.getAsInteger("networkType").intValue();
            if (z16) {
                this.f249467m = true;
            }
        }
        if (contentValues.containsKey("pkgMd5")) {
            this.field_pkgMd5 = contentValues.getAsString("pkgMd5");
            if (z16) {
                this.f249468n = true;
            }
        }
        if (contentValues.containsKey("packageKey")) {
            this.field_packageKey = contentValues.getAsString("packageKey");
            if (z16) {
                this.f249469o = true;
            }
        }
        if (contentValues.containsKey("packageType")) {
            this.field_packageType = contentValues.getAsInteger("packageType").intValue();
            if (z16) {
                this.f249470p = true;
            }
        }
        if (contentValues.containsKey("lastRetryTime")) {
            this.field_lastRetryTime = contentValues.getAsLong("lastRetryTime").longValue();
            if (z16) {
                this.f249471q = true;
            }
        }
        if (contentValues.containsKey("firstTimeTried")) {
            this.field_firstTimeTried = contentValues.getAsInteger("firstTimeTried").intValue() != 0;
            if (z16) {
                this.f249472r = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsInteger("reportId").intValue();
            if (z16) {
                this.f249473s = true;
            }
        }
        if (contentValues.containsKey("splitDownloadURLCgi")) {
            this.field_splitDownloadURLCgi = contentValues.getAsInteger("splitDownloadURLCgi").intValue() != 0;
            if (z16) {
                this.f249474t = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f249475u = true;
            }
        }
        if (contentValues.containsKey("cmdSequence")) {
            this.field_cmdSequence = contentValues.getAsLong("cmdSequence").longValue();
            if (z16) {
                this.f249476v = true;
            }
        }
        if (contentValues.containsKey("localRequestKey")) {
            this.field_localRequestKey = contentValues.getAsString("localRequestKey");
            if (z16) {
                this.f249477w = true;
            }
        }
        if (contentValues.containsKey("localRequestUsername")) {
            this.field_localRequestUsername = contentValues.getAsString("localRequestUsername");
            if (z16) {
                this.f249478x = true;
            }
        }
        if (contentValues.containsKey("localRequestAppId")) {
            this.field_localRequestAppId = contentValues.getAsString("localRequestAppId");
            if (z16) {
                this.f249479y = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
