package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ab extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final lt4.a C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f248291J;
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
    public static final ht4.e0 Y;
    public static final kt4.e Z;

    /* renamed from: y */
    public static final lt4.i0 f248292y;

    /* renamed from: z */
    public static final lt4.a f248293z;
    public String field_clip_bundle_id;
    public String field_clip_bundle_local_path;
    public long field_confirm_publish_video_time_stamp;
    public long field_confirm_remux_time_stamp;
    public int field_export_video_duration_ms;
    public int field_is_killed_process_restart;
    public String field_output_thumb_path;
    public String field_output_video_path;
    public String field_post_session_id;
    public long field_remux_success_time_stamp;
    public int field_sns_create_time;
    public byte[] field_sns_ext_info;
    public int field_sns_local_id;
    public long field_start_remux_time_stamp;
    public int field_tec_enter_scene;
    public int field_work_code;
    public String field_work_id;
    public int field_work_type;

    /* renamed from: d */
    public boolean f248294d = true;

    /* renamed from: e */
    public boolean f248295e = true;

    /* renamed from: f */
    public boolean f248296f = true;

    /* renamed from: g */
    public boolean f248297g = true;

    /* renamed from: h */
    public boolean f248298h = true;

    /* renamed from: i */
    public boolean f248299i = true;

    /* renamed from: m */
    public boolean f248300m = true;

    /* renamed from: n */
    public boolean f248301n = true;

    /* renamed from: o */
    public boolean f248302o = true;

    /* renamed from: p */
    public boolean f248303p = true;

    /* renamed from: q */
    public boolean f248304q = true;

    /* renamed from: r */
    public boolean f248305r = true;

    /* renamed from: s */
    public boolean f248306s = true;

    /* renamed from: t */
    public boolean f248307t = true;

    /* renamed from: u */
    public boolean f248308u = true;

    /* renamed from: v */
    public boolean f248309v = true;

    /* renamed from: w */
    public boolean f248310w = true;

    /* renamed from: x */
    public boolean f248311x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("TemplateBackgroundVideoInfo");
        f248292y = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248293z = new lt4.a("work_id", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("work_code", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        B = new lt4.a("remux_success_time_stamp", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        C = new lt4.a("sns_ext_info", "byte[]", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new String[]{"CREATE INDEX IF NOT EXISTS TemplateBackgroundVideoInfo_Work_Id ON TemplateBackgroundVideoInfo(work_id)", "CREATE INDEX IF NOT EXISTS TemplateBackgroundVideoInfo_ClipBundle_Id ON TemplateBackgroundVideoInfo(clip_bundle_id)", "CREATE INDEX IF NOT EXISTS TemplateBackgroundVideoInfo_Local_Id ON TemplateBackgroundVideoInfo(sns_local_id)"};
        E = 1525155081;
        F = 1090536360;
        G = 1090019931;
        H = -1828252727;
        I = 1255645479;
        f248291J = -124461209;
        K = -223059220;
        L = -560290766;
        M = -832703409;
        N = -1301840176;
        P = -899871772;
        Q = -996812045;
        R = -1564413610;
        S = -940324046;
        T = 55350200;
        U = -2073036701;
        V = 1295667177;
        W = -525478238;
        X = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "work_id";
        e0Var.f264828d.put("work_id", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "work_id";
        e0Var.f264827c[1] = "work_type";
        e0Var.f264828d.put("work_type", "INTEGER");
        e0Var.f264827c[2] = "work_code";
        e0Var.f264828d.put("work_code", "INTEGER default '-1' ");
        e0Var.f264827c[3] = "clip_bundle_id";
        e0Var.f264828d.put("clip_bundle_id", "TEXT default '' ");
        e0Var.f264827c[4] = "clip_bundle_local_path";
        e0Var.f264828d.put("clip_bundle_local_path", "TEXT default '' ");
        e0Var.f264827c[5] = "output_video_path";
        e0Var.f264828d.put("output_video_path", "TEXT");
        e0Var.f264827c[6] = "output_thumb_path";
        e0Var.f264828d.put("output_thumb_path", "TEXT");
        e0Var.f264827c[7] = "confirm_remux_time_stamp";
        e0Var.f264828d.put("confirm_remux_time_stamp", "LONG default '0' ");
        e0Var.f264827c[8] = "remux_success_time_stamp";
        e0Var.f264828d.put("remux_success_time_stamp", "LONG default '0' ");
        e0Var.f264827c[9] = "start_remux_time_stamp";
        e0Var.f264828d.put("start_remux_time_stamp", "LONG default '0' ");
        e0Var.f264827c[10] = "confirm_publish_video_time_stamp";
        e0Var.f264828d.put("confirm_publish_video_time_stamp", "LONG default '0' ");
        e0Var.f264827c[11] = "sns_ext_info";
        e0Var.f264828d.put("sns_ext_info", "BLOB");
        e0Var.f264827c[12] = "sns_local_id";
        e0Var.f264828d.put("sns_local_id", "INTEGER default '-1' ");
        e0Var.f264827c[13] = "is_killed_process_restart";
        e0Var.f264828d.put("is_killed_process_restart", "INTEGER default '0' ");
        e0Var.f264827c[14] = "tec_enter_scene";
        e0Var.f264828d.put("tec_enter_scene", "INTEGER default '0' ");
        e0Var.f264827c[15] = "post_session_id";
        e0Var.f264828d.put("post_session_id", "TEXT default '' ");
        e0Var.f264827c[16] = "sns_create_time";
        e0Var.f264828d.put("sns_create_time", "INTEGER default '0' ");
        e0Var.f264827c[17] = "export_video_duration_ms";
        e0Var.f264828d.put("export_video_duration_ms", "INTEGER default '0' ");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " work_id TEXT default ''  PRIMARY KEY ,  work_type INTEGER,  work_code INTEGER default '-1' ,  clip_bundle_id TEXT default '' ,  clip_bundle_local_path TEXT default '' ,  output_video_path TEXT,  output_thumb_path TEXT,  confirm_remux_time_stamp LONG default '0' ,  remux_success_time_stamp LONG default '0' ,  start_remux_time_stamp LONG default '0' ,  confirm_publish_video_time_stamp LONG default '0' ,  sns_ext_info BLOB,  sns_local_id INTEGER default '-1' ,  is_killed_process_restart INTEGER default '0' ,  tec_enter_scene INTEGER default '0' ,  post_session_id TEXT default '' ,  sns_create_time INTEGER default '0' ,  export_video_duration_ms INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        Y = e0Var;
        Z = new kt4.e();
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
            if (E == iHashCode) {
                try {
                    this.field_work_id = cursor.getString(i16);
                    this.f248294d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_work_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_work_code = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_clip_bundle_id = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_clip_bundle_local_path = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248291J == iHashCode) {
                try {
                    this.field_output_video_path = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_output_thumb_path = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_confirm_remux_time_stamp = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_remux_success_time_stamp = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_start_remux_time_stamp = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_confirm_publish_video_time_stamp = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_sns_ext_info = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_sns_local_id = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_is_killed_process_restart = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_tec_enter_scene = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_post_session_id = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_sns_create_time = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_export_video_duration_ms = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_work_id == null) {
            this.field_work_id = "";
        }
        if (this.f248294d) {
            contentValues.put("work_id", this.field_work_id);
        }
        if (this.f248295e) {
            contentValues.put("work_type", Integer.valueOf(this.field_work_type));
        }
        if (this.f248296f) {
            contentValues.put("work_code", Integer.valueOf(this.field_work_code));
        }
        if (this.field_clip_bundle_id == null) {
            this.field_clip_bundle_id = "";
        }
        if (this.f248297g) {
            contentValues.put("clip_bundle_id", this.field_clip_bundle_id);
        }
        if (this.field_clip_bundle_local_path == null) {
            this.field_clip_bundle_local_path = "";
        }
        if (this.f248298h) {
            contentValues.put("clip_bundle_local_path", this.field_clip_bundle_local_path);
        }
        if (this.f248299i) {
            contentValues.put("output_video_path", this.field_output_video_path);
        }
        if (this.f248300m) {
            contentValues.put("output_thumb_path", this.field_output_thumb_path);
        }
        if (this.f248301n) {
            contentValues.put("confirm_remux_time_stamp", Long.valueOf(this.field_confirm_remux_time_stamp));
        }
        if (this.f248302o) {
            contentValues.put("remux_success_time_stamp", Long.valueOf(this.field_remux_success_time_stamp));
        }
        if (this.f248303p) {
            contentValues.put("start_remux_time_stamp", Long.valueOf(this.field_start_remux_time_stamp));
        }
        if (this.f248304q) {
            contentValues.put("confirm_publish_video_time_stamp", Long.valueOf(this.field_confirm_publish_video_time_stamp));
        }
        if (this.f248305r) {
            contentValues.put("sns_ext_info", this.field_sns_ext_info);
        }
        if (this.f248306s) {
            contentValues.put("sns_local_id", Integer.valueOf(this.field_sns_local_id));
        }
        if (this.f248307t) {
            contentValues.put("is_killed_process_restart", Integer.valueOf(this.field_is_killed_process_restart));
        }
        if (this.f248308u) {
            contentValues.put("tec_enter_scene", Integer.valueOf(this.field_tec_enter_scene));
        }
        if (this.field_post_session_id == null) {
            this.field_post_session_id = "";
        }
        if (this.f248309v) {
            contentValues.put("post_session_id", this.field_post_session_id);
        }
        if (this.f248310w) {
            contentValues.put("sns_create_time", Integer.valueOf(this.field_sns_create_time));
        }
        if (this.f248311x) {
            contentValues.put("export_video_duration_ms", Integer.valueOf(this.field_export_video_duration_ms));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TemplateBackgroundVideoInfo ( ");
        ht4.e0 e0Var = Y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", "createTableSql %s", str2);
            i0Var.i("TemplateBackgroundVideoInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "TemplateBackgroundVideoInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", "updateTableSql %s", str3);
            i0Var.i("TemplateBackgroundVideoInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTemplateBackgroundVideoInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_work_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248292y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248292y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("work_id")) {
            this.field_work_id = contentValues.getAsString("work_id");
            if (z16) {
                this.f248294d = true;
            }
        }
        if (contentValues.containsKey("work_type")) {
            this.field_work_type = contentValues.getAsInteger("work_type").intValue();
            if (z16) {
                this.f248295e = true;
            }
        }
        if (contentValues.containsKey("work_code")) {
            this.field_work_code = contentValues.getAsInteger("work_code").intValue();
            if (z16) {
                this.f248296f = true;
            }
        }
        if (contentValues.containsKey("clip_bundle_id")) {
            this.field_clip_bundle_id = contentValues.getAsString("clip_bundle_id");
            if (z16) {
                this.f248297g = true;
            }
        }
        if (contentValues.containsKey("clip_bundle_local_path")) {
            this.field_clip_bundle_local_path = contentValues.getAsString("clip_bundle_local_path");
            if (z16) {
                this.f248298h = true;
            }
        }
        if (contentValues.containsKey("output_video_path")) {
            this.field_output_video_path = contentValues.getAsString("output_video_path");
            if (z16) {
                this.f248299i = true;
            }
        }
        if (contentValues.containsKey("output_thumb_path")) {
            this.field_output_thumb_path = contentValues.getAsString("output_thumb_path");
            if (z16) {
                this.f248300m = true;
            }
        }
        if (contentValues.containsKey("confirm_remux_time_stamp")) {
            this.field_confirm_remux_time_stamp = contentValues.getAsLong("confirm_remux_time_stamp").longValue();
            if (z16) {
                this.f248301n = true;
            }
        }
        if (contentValues.containsKey("remux_success_time_stamp")) {
            this.field_remux_success_time_stamp = contentValues.getAsLong("remux_success_time_stamp").longValue();
            if (z16) {
                this.f248302o = true;
            }
        }
        if (contentValues.containsKey("start_remux_time_stamp")) {
            this.field_start_remux_time_stamp = contentValues.getAsLong("start_remux_time_stamp").longValue();
            if (z16) {
                this.f248303p = true;
            }
        }
        if (contentValues.containsKey("confirm_publish_video_time_stamp")) {
            this.field_confirm_publish_video_time_stamp = contentValues.getAsLong("confirm_publish_video_time_stamp").longValue();
            if (z16) {
                this.f248304q = true;
            }
        }
        if (contentValues.containsKey("sns_ext_info")) {
            this.field_sns_ext_info = contentValues.getAsByteArray("sns_ext_info");
            if (z16) {
                this.f248305r = true;
            }
        }
        if (contentValues.containsKey("sns_local_id")) {
            this.field_sns_local_id = contentValues.getAsInteger("sns_local_id").intValue();
            if (z16) {
                this.f248306s = true;
            }
        }
        if (contentValues.containsKey("is_killed_process_restart")) {
            this.field_is_killed_process_restart = contentValues.getAsInteger("is_killed_process_restart").intValue();
            if (z16) {
                this.f248307t = true;
            }
        }
        if (contentValues.containsKey("tec_enter_scene")) {
            this.field_tec_enter_scene = contentValues.getAsInteger("tec_enter_scene").intValue();
            if (z16) {
                this.f248308u = true;
            }
        }
        if (contentValues.containsKey("post_session_id")) {
            this.field_post_session_id = contentValues.getAsString("post_session_id");
            if (z16) {
                this.f248309v = true;
            }
        }
        if (contentValues.containsKey("sns_create_time")) {
            this.field_sns_create_time = contentValues.getAsInteger("sns_create_time").intValue();
            if (z16) {
                this.f248310w = true;
            }
        }
        if (contentValues.containsKey("export_video_duration_ms")) {
            this.field_export_video_duration_ms = contentValues.getAsInteger("export_video_duration_ms").intValue();
            if (z16) {
                this.f248311x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
