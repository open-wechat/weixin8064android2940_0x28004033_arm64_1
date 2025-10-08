package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class o6 extends ht4.f0 {
    public static final lt4.i0 D;
    public static final String[] E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f251488J;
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
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f251489l1;

    /* renamed from: p0 */
    public static final int f251490p0;

    /* renamed from: p1 */
    public static final ht4.e0 f251491p1;

    /* renamed from: q1 */
    public static final kt4.e f251492q1;

    /* renamed from: x0 */
    public static final int f251493x0;

    /* renamed from: y0 */
    public static final int f251494y0;
    public String field_all_heaviest_features;
    public String field_all_null_features;
    public String field_desc;
    public String field_error_on_extract_all_feature;
    public String field_error_on_predict;
    public long field_extract_time;
    public long field_happen_time;
    public String field_id;
    public boolean field_is_full_links_data_collector_finished;
    public boolean field_is_train_data_upload_finished;
    public String field_model_heaviest_features;
    public String field_model_null_features;
    public int field_positive;
    public long field_predict_time;
    public int field_predict_type;
    public float field_prediction;
    public long field_prepare_time;
    public long field_recall_time;
    public long field_time_on_extract;
    public long field_time_on_extract_all_feature;
    public long field_time_on_predict;
    public String field_type;
    public int field_version;

    /* renamed from: d */
    public boolean f251495d = true;

    /* renamed from: e */
    public boolean f251496e = true;

    /* renamed from: f */
    public boolean f251497f = true;

    /* renamed from: g */
    public boolean f251498g = true;

    /* renamed from: h */
    public boolean f251499h = true;

    /* renamed from: i */
    public boolean f251500i = true;

    /* renamed from: m */
    public boolean f251501m = true;

    /* renamed from: n */
    public boolean f251502n = true;

    /* renamed from: o */
    public boolean f251503o = true;

    /* renamed from: p */
    public boolean f251504p = true;

    /* renamed from: q */
    public boolean f251505q = true;

    /* renamed from: r */
    public boolean f251506r = true;

    /* renamed from: s */
    public boolean f251507s = true;

    /* renamed from: t */
    public boolean f251508t = true;

    /* renamed from: u */
    public boolean f251509u = true;

    /* renamed from: v */
    public boolean f251510v = true;

    /* renamed from: w */
    public boolean f251511w = true;

    /* renamed from: x */
    public boolean f251512x = true;

    /* renamed from: y */
    public boolean f251513y = true;

    /* renamed from: z */
    public boolean f251514z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;

    static {
        lt4.i0 i0Var = new lt4.i0("KeyNodeInfo");
        D = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        E = new String[0];
        F = 3355;
        G = 3575610;
        H = -47436342;
        I = 1886885691;
        f251488J = -898153369;
        K = 852208024;
        L = -754157965;
        M = -2028139771;
        N = 684251083;
        P = 1161234575;
        Q = 747805177;
        R = 3079825;
        S = 1307724587;
        T = -895514352;
        U = 321155795;
        V = -1616341268;
        W = 345449809;
        X = -2062150161;
        Y = 1204549079;
        Z = 1083065719;
        f251490p0 = -610719393;
        f251493x0 = 351608024;
        f251494y0 = -754142496;
        f251489l1 = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[23];
        String[] strArr = new String[24];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT");
        e0Var.f264827c[1] = "type";
        e0Var.f264828d.put("type", "TEXT");
        e0Var.f264827c[2] = "happen_time";
        e0Var.f264828d.put("happen_time", "LONG");
        e0Var.f264827c[3] = "recall_time";
        e0Var.f264828d.put("recall_time", "LONG");
        e0Var.f264827c[4] = "is_train_data_upload_finished";
        e0Var.f264828d.put("is_train_data_upload_finished", "INTEGER default 'false' ");
        e0Var.f264827c[5] = "is_full_links_data_collector_finished";
        e0Var.f264828d.put("is_full_links_data_collector_finished", "INTEGER default 'false' ");
        e0Var.f264827c[6] = "predict_time";
        e0Var.f264828d.put("predict_time", "LONG");
        e0Var.f264827c[7] = "prepare_time";
        e0Var.f264828d.put("prepare_time", "LONG");
        e0Var.f264827c[8] = "extract_time";
        e0Var.f264828d.put("extract_time", "LONG");
        e0Var.f264827c[9] = "prediction";
        e0Var.f264828d.put("prediction", "FLOAT");
        e0Var.f264827c[10] = "positive";
        e0Var.f264828d.put("positive", "INTEGER");
        e0Var.f264827c[11] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[12] = "time_on_predict";
        e0Var.f264828d.put("time_on_predict", "LONG");
        e0Var.f264827c[13] = "error_on_predict";
        e0Var.f264828d.put("error_on_predict", "TEXT");
        e0Var.f264827c[14] = "time_on_extract";
        e0Var.f264828d.put("time_on_extract", "LONG");
        e0Var.f264827c[15] = "time_on_extract_all_feature";
        e0Var.f264828d.put("time_on_extract_all_feature", "LONG");
        e0Var.f264827c[16] = "error_on_extract_all_feature";
        e0Var.f264828d.put("error_on_extract_all_feature", "TEXT");
        e0Var.f264827c[17] = "all_heaviest_features";
        e0Var.f264828d.put("all_heaviest_features", "TEXT");
        e0Var.f264827c[18] = "all_null_features";
        e0Var.f264828d.put("all_null_features", "TEXT");
        e0Var.f264827c[19] = "model_heaviest_features";
        e0Var.f264828d.put("model_heaviest_features", "TEXT");
        e0Var.f264827c[20] = "model_null_features";
        e0Var.f264828d.put("model_null_features", "TEXT");
        e0Var.f264827c[21] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[22] = "predict_type";
        e0Var.f264828d.put("predict_type", "INTEGER");
        e0Var.f264827c[23] = "rowid";
        e0Var.f264829e = " id TEXT,  type TEXT,  happen_time LONG,  recall_time LONG,  is_train_data_upload_finished INTEGER default 'false' ,  is_full_links_data_collector_finished INTEGER default 'false' ,  predict_time LONG,  prepare_time LONG,  extract_time LONG,  prediction FLOAT,  positive INTEGER,  desc TEXT,  time_on_predict LONG,  error_on_predict TEXT,  time_on_extract LONG,  time_on_extract_all_feature LONG,  error_on_extract_all_feature TEXT,  all_heaviest_features TEXT,  all_null_features TEXT,  model_heaviest_features TEXT,  model_null_features TEXT,  version INTEGER,  predict_type INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f251491p1 = e0Var;
        f251492q1 = new kt4.e();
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
            if (F == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_type = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_happen_time = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_recall_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else {
                boolean z16 = true;
                if (f251488J == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_is_train_data_upload_finished = z16;
                    } catch (Throwable th10) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th10, "convertFrom %s", columnNames[i16]);
                        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (K == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_is_full_links_data_collector_finished = z16;
                    } catch (Throwable th11) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th11, "convertFrom %s", columnNames[i16]);
                        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (L == iHashCode) {
                    try {
                        this.field_predict_time = cursor.getLong(i16);
                    } catch (Throwable th12) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th12, "convertFrom %s", columnNames[i16]);
                        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (M == iHashCode) {
                    try {
                        this.field_prepare_time = cursor.getLong(i16);
                    } catch (Throwable th13) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th13, "convertFrom %s", columnNames[i16]);
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (N == iHashCode) {
                    try {
                        this.field_extract_time = cursor.getLong(i16);
                    } catch (Throwable th14) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th14, "convertFrom %s", columnNames[i16]);
                        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (P == iHashCode) {
                    try {
                        this.field_prediction = cursor.getFloat(i16);
                    } catch (Throwable th15) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th15, "convertFrom %s", columnNames[i16]);
                        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Q == iHashCode) {
                    try {
                        this.field_positive = cursor.getInt(i16);
                    } catch (Throwable th16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th16, "convertFrom %s", columnNames[i16]);
                        String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (R == iHashCode) {
                    try {
                        this.field_desc = cursor.getString(i16);
                    } catch (Throwable th17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th17, "convertFrom %s", columnNames[i16]);
                        String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (S == iHashCode) {
                    try {
                        this.field_time_on_predict = cursor.getLong(i16);
                    } catch (Throwable th18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th18, "convertFrom %s", columnNames[i16]);
                        String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (T == iHashCode) {
                    try {
                        this.field_error_on_predict = cursor.getString(i16);
                    } catch (Throwable th19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th19, "convertFrom %s", columnNames[i16]);
                        String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (U == iHashCode) {
                    try {
                        this.field_time_on_extract = cursor.getLong(i16);
                    } catch (Throwable th20) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th20, "convertFrom %s", columnNames[i16]);
                        String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (V == iHashCode) {
                    try {
                        this.field_time_on_extract_all_feature = cursor.getLong(i16);
                    } catch (Throwable th21) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th21, "convertFrom %s", columnNames[i16]);
                        String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (W == iHashCode) {
                    try {
                        this.field_error_on_extract_all_feature = cursor.getString(i16);
                    } catch (Throwable th22) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th22, "convertFrom %s", columnNames[i16]);
                        String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (X == iHashCode) {
                    try {
                        this.field_all_heaviest_features = cursor.getString(i16);
                    } catch (Throwable th23) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th23, "convertFrom %s", columnNames[i16]);
                        String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Y == iHashCode) {
                    try {
                        this.field_all_null_features = cursor.getString(i16);
                    } catch (Throwable th24) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th24, "convertFrom %s", columnNames[i16]);
                        String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Z == iHashCode) {
                    try {
                        this.field_model_heaviest_features = cursor.getString(i16);
                    } catch (Throwable th25) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th25, "convertFrom %s", columnNames[i16]);
                        String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251490p0 == iHashCode) {
                    try {
                        this.field_model_null_features = cursor.getString(i16);
                    } catch (Throwable th26) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th26, "convertFrom %s", columnNames[i16]);
                        String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251493x0 == iHashCode) {
                    try {
                        this.field_version = cursor.getInt(i16);
                    } catch (Throwable th27) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th27, "convertFrom %s", columnNames[i16]);
                        String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251494y0 == iHashCode) {
                    try {
                        this.field_predict_type = cursor.getInt(i16);
                    } catch (Throwable th28) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseKeyNodeInfo", th28, "convertFrom %s", columnNames[i16]);
                        String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251489l1 == iHashCode) {
                    this.systemRowid = cursor.getLong(i16);
                }
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251495d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f251496e) {
            contentValues.put("type", this.field_type);
        }
        if (this.f251497f) {
            contentValues.put("happen_time", Long.valueOf(this.field_happen_time));
        }
        if (this.f251498g) {
            contentValues.put("recall_time", Long.valueOf(this.field_recall_time));
        }
        if (this.f251499h) {
            if (this.field_is_train_data_upload_finished) {
                contentValues.put("is_train_data_upload_finished", (Integer) 1);
            } else {
                contentValues.put("is_train_data_upload_finished", (Integer) 0);
            }
        }
        if (this.f251500i) {
            if (this.field_is_full_links_data_collector_finished) {
                contentValues.put("is_full_links_data_collector_finished", (Integer) 1);
            } else {
                contentValues.put("is_full_links_data_collector_finished", (Integer) 0);
            }
        }
        if (this.f251501m) {
            contentValues.put("predict_time", Long.valueOf(this.field_predict_time));
        }
        if (this.f251502n) {
            contentValues.put("prepare_time", Long.valueOf(this.field_prepare_time));
        }
        if (this.f251503o) {
            contentValues.put("extract_time", Long.valueOf(this.field_extract_time));
        }
        if (this.f251504p) {
            contentValues.put("prediction", Float.valueOf(this.field_prediction));
        }
        if (this.f251505q) {
            contentValues.put("positive", Integer.valueOf(this.field_positive));
        }
        if (this.f251506r) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f251507s) {
            contentValues.put("time_on_predict", Long.valueOf(this.field_time_on_predict));
        }
        if (this.f251508t) {
            contentValues.put("error_on_predict", this.field_error_on_predict);
        }
        if (this.f251509u) {
            contentValues.put("time_on_extract", Long.valueOf(this.field_time_on_extract));
        }
        if (this.f251510v) {
            contentValues.put("time_on_extract_all_feature", Long.valueOf(this.field_time_on_extract_all_feature));
        }
        if (this.f251511w) {
            contentValues.put("error_on_extract_all_feature", this.field_error_on_extract_all_feature);
        }
        if (this.f251512x) {
            contentValues.put("all_heaviest_features", this.field_all_heaviest_features);
        }
        if (this.f251513y) {
            contentValues.put("all_null_features", this.field_all_null_features);
        }
        if (this.f251514z) {
            contentValues.put("model_heaviest_features", this.field_model_heaviest_features);
        }
        if (this.A) {
            contentValues.put("model_null_features", this.field_model_null_features);
        }
        if (this.B) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.C) {
            contentValues.put("predict_type", Integer.valueOf(this.field_predict_type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseKeyNodeInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS KeyNodeInfo ( ");
        ht4.e0 e0Var = f251491p1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : E) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseKeyNodeInfo", "createTableSql %s", str2);
            i0Var.i("KeyNodeInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "KeyNodeInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseKeyNodeInfo", "updateTableSql %s", str3);
            i0Var.i("KeyNodeInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseKeyNodeInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251491p1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251492q1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return D;
    }

    @Override // ht4.f0
    public String getTableName() {
        return D.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f251495d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsString("type");
            if (z16) {
                this.f251496e = true;
            }
        }
        if (contentValues.containsKey("happen_time")) {
            this.field_happen_time = contentValues.getAsLong("happen_time").longValue();
            if (z16) {
                this.f251497f = true;
            }
        }
        if (contentValues.containsKey("recall_time")) {
            this.field_recall_time = contentValues.getAsLong("recall_time").longValue();
            if (z16) {
                this.f251498g = true;
            }
        }
        if (contentValues.containsKey("is_train_data_upload_finished")) {
            this.field_is_train_data_upload_finished = contentValues.getAsInteger("is_train_data_upload_finished").intValue() != 0;
            if (z16) {
                this.f251499h = true;
            }
        }
        if (contentValues.containsKey("is_full_links_data_collector_finished")) {
            this.field_is_full_links_data_collector_finished = contentValues.getAsInteger("is_full_links_data_collector_finished").intValue() != 0;
            if (z16) {
                this.f251500i = true;
            }
        }
        if (contentValues.containsKey("predict_time")) {
            this.field_predict_time = contentValues.getAsLong("predict_time").longValue();
            if (z16) {
                this.f251501m = true;
            }
        }
        if (contentValues.containsKey("prepare_time")) {
            this.field_prepare_time = contentValues.getAsLong("prepare_time").longValue();
            if (z16) {
                this.f251502n = true;
            }
        }
        if (contentValues.containsKey("extract_time")) {
            this.field_extract_time = contentValues.getAsLong("extract_time").longValue();
            if (z16) {
                this.f251503o = true;
            }
        }
        if (contentValues.containsKey("prediction")) {
            this.field_prediction = contentValues.getAsFloat("prediction").floatValue();
            if (z16) {
                this.f251504p = true;
            }
        }
        if (contentValues.containsKey("positive")) {
            this.field_positive = contentValues.getAsInteger("positive").intValue();
            if (z16) {
                this.f251505q = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f251506r = true;
            }
        }
        if (contentValues.containsKey("time_on_predict")) {
            this.field_time_on_predict = contentValues.getAsLong("time_on_predict").longValue();
            if (z16) {
                this.f251507s = true;
            }
        }
        if (contentValues.containsKey("error_on_predict")) {
            this.field_error_on_predict = contentValues.getAsString("error_on_predict");
            if (z16) {
                this.f251508t = true;
            }
        }
        if (contentValues.containsKey("time_on_extract")) {
            this.field_time_on_extract = contentValues.getAsLong("time_on_extract").longValue();
            if (z16) {
                this.f251509u = true;
            }
        }
        if (contentValues.containsKey("time_on_extract_all_feature")) {
            this.field_time_on_extract_all_feature = contentValues.getAsLong("time_on_extract_all_feature").longValue();
            if (z16) {
                this.f251510v = true;
            }
        }
        if (contentValues.containsKey("error_on_extract_all_feature")) {
            this.field_error_on_extract_all_feature = contentValues.getAsString("error_on_extract_all_feature");
            if (z16) {
                this.f251511w = true;
            }
        }
        if (contentValues.containsKey("all_heaviest_features")) {
            this.field_all_heaviest_features = contentValues.getAsString("all_heaviest_features");
            if (z16) {
                this.f251512x = true;
            }
        }
        if (contentValues.containsKey("all_null_features")) {
            this.field_all_null_features = contentValues.getAsString("all_null_features");
            if (z16) {
                this.f251513y = true;
            }
        }
        if (contentValues.containsKey("model_heaviest_features")) {
            this.field_model_heaviest_features = contentValues.getAsString("model_heaviest_features");
            if (z16) {
                this.f251514z = true;
            }
        }
        if (contentValues.containsKey("model_null_features")) {
            this.field_model_null_features = contentValues.getAsString("model_null_features");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("predict_type")) {
            this.field_predict_type = contentValues.getAsInteger("predict_type").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
