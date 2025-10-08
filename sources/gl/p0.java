package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p0 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final int J1;
    public static final int K1;
    public static final int L1;
    public static final int M1;
    public static final int N1;
    public static final int O1;
    public static final int P1;
    public static final int Q1;
    public static final lt4.i0 R;
    public static final int R1;
    public static final lt4.a S;
    public static final int S1;
    public static final lt4.a T;
    public static final ht4.e0 T1;
    public static final lt4.a U;
    public static final kt4.e U1;
    public static final lt4.a V;
    public static final String[] W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f251620l1;

    /* renamed from: p0 */
    public static final int f251621p0;

    /* renamed from: p1 */
    public static final int f251622p1;

    /* renamed from: q1 */
    public static final int f251623q1;

    /* renamed from: r1 */
    public static final int f251624r1;

    /* renamed from: s1 */
    public static final int f251625s1;

    /* renamed from: t1 */
    public static final int f251626t1;

    /* renamed from: u1 */
    public static final int f251627u1;

    /* renamed from: v1 */
    public static final int f251628v1;

    /* renamed from: w1 */
    public static final int f251629w1;

    /* renamed from: x0 */
    public static final int f251630x0;

    /* renamed from: x1 */
    public static final int f251631x1;

    /* renamed from: y0 */
    public static final int f251632y0;

    /* renamed from: y1 */
    public static final int f251633y1;

    /* renamed from: z1 */
    public static final int f251634z1;
    public int field_aba_target_bitrate;
    public byte[] field_composition_info;
    public long field_confirm_publish_video_time_stamp;
    public long field_confirm_remux_time_stamp;
    public int field_encode_frame_rate;
    public int field_encode_qp_switch;
    public int field_encode_target_height;
    public int field_encode_target_width;
    public int field_encode_video_bitrate;
    public int field_export_video_duration_ms;
    public boolean field_is_capture_video;
    public boolean field_is_change;
    public int field_is_killed_process_restart;
    public boolean field_is_sava_to_sys_album_if_media_edited;
    public boolean field_is_save_source_media;
    public int field_is_sns_double_check;
    public String field_music_path;
    public String field_output_thumb_path;
    public String field_output_thumb_temp_path;
    public String field_output_video_path;
    public String field_output_video_temp_path;
    public String field_post_session_id;
    public long field_remux_success_time_stamp;
    public int field_sns_create_time;
    public byte[] field_sns_ext_info;
    public int field_sns_local_id;
    public String field_source_video_path;
    public int field_source_video_rotate;
    public long field_start_remux_time_stamp;
    public int field_tec_enter_scene;
    public byte[] field_video_param;
    public int field_video_param_preset_index;
    public int field_video_param_profile_index;
    public int field_work_code;
    public String field_work_id;
    public int field_work_type;

    /* renamed from: d */
    public boolean f251636d = true;

    /* renamed from: e */
    public boolean f251637e = true;

    /* renamed from: f */
    public boolean f251638f = true;

    /* renamed from: g */
    public boolean f251639g = true;

    /* renamed from: h */
    public boolean f251640h = true;

    /* renamed from: i */
    public boolean f251641i = true;

    /* renamed from: m */
    public boolean f251642m = true;

    /* renamed from: n */
    public boolean f251643n = true;

    /* renamed from: o */
    public boolean f251644o = true;

    /* renamed from: p */
    public boolean f251645p = true;

    /* renamed from: q */
    public boolean f251646q = true;

    /* renamed from: r */
    public boolean f251647r = true;

    /* renamed from: s */
    public boolean f251648s = true;

    /* renamed from: t */
    public boolean f251649t = true;

    /* renamed from: u */
    public boolean f251650u = true;

    /* renamed from: v */
    public boolean f251651v = true;

    /* renamed from: w */
    public boolean f251652w = true;

    /* renamed from: x */
    public boolean f251653x = true;

    /* renamed from: y */
    public boolean f251654y = true;

    /* renamed from: z */
    public boolean f251655z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J */
    public boolean f251635J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;
    public boolean N = true;
    public boolean P = true;
    public boolean Q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BackgroundVideoInfo");
        R = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        S = new lt4.a("work_id", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        T = new lt4.a("work_code", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        U = new lt4.a("remux_success_time_stamp", "long", tableName, "");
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
        V = new lt4.a("sns_ext_info", "byte[]", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        W = new String[]{"CREATE INDEX IF NOT EXISTS BackgroundVideoInfo_Work_Id ON BackgroundVideoInfo(work_id)", "CREATE INDEX IF NOT EXISTS BackgroundVideoInfo_Local_Id ON BackgroundVideoInfo(sns_local_id)"};
        X = 1525155081;
        Y = 1090536360;
        Z = 1090019931;
        f251621p0 = -124461209;
        f251630x0 = -223059220;
        f251632y0 = -691471347;
        f251620l1 = 230841262;
        f251622p1 = -53394615;
        f251623q1 = -780124673;
        f251624r1 = -560290766;
        f251625s1 = -832703409;
        f251626t1 = -1301840176;
        f251627u1 = -899871772;
        f251628v1 = 1026670573;
        f251629w1 = -897597339;
        f251631x1 = 2031810157;
        f251633y1 = -1115574927;
        f251634z1 = 1354144894;
        A1 = 1286150979;
        B1 = 1209340193;
        C1 = -1598154452;
        D1 = -1800454848;
        E1 = -742865349;
        F1 = 376269419;
        G1 = -571827160;
        H1 = -2034730810;
        I1 = -1669165533;
        J1 = 1382287305;
        K1 = -996812045;
        L1 = -1564413610;
        M1 = -748076810;
        N1 = -940324046;
        O1 = 55350200;
        P1 = -2073036701;
        Q1 = 1295667177;
        R1 = -525478238;
        S1 = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[36];
        String[] strArr = new String[37];
        e0Var.f264827c = strArr;
        strArr[0] = "work_id";
        e0Var.f264828d.put("work_id", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "work_id";
        e0Var.f264827c[1] = "work_type";
        e0Var.f264828d.put("work_type", "INTEGER");
        e0Var.f264827c[2] = "work_code";
        e0Var.f264828d.put("work_code", "INTEGER default '-1' ");
        e0Var.f264827c[3] = "output_video_path";
        e0Var.f264828d.put("output_video_path", "TEXT");
        e0Var.f264827c[4] = "output_thumb_path";
        e0Var.f264828d.put("output_thumb_path", "TEXT");
        e0Var.f264827c[5] = "source_video_path";
        e0Var.f264828d.put("source_video_path", "TEXT");
        e0Var.f264827c[6] = "output_video_temp_path";
        e0Var.f264828d.put("output_video_temp_path", "TEXT");
        e0Var.f264827c[7] = "output_thumb_temp_path";
        e0Var.f264828d.put("output_thumb_temp_path", "TEXT");
        e0Var.f264827c[8] = "music_path";
        e0Var.f264828d.put("music_path", "TEXT default '' ");
        e0Var.f264827c[9] = "confirm_remux_time_stamp";
        e0Var.f264828d.put("confirm_remux_time_stamp", "LONG default '0' ");
        e0Var.f264827c[10] = "remux_success_time_stamp";
        e0Var.f264828d.put("remux_success_time_stamp", "LONG default '0' ");
        e0Var.f264827c[11] = "start_remux_time_stamp";
        e0Var.f264828d.put("start_remux_time_stamp", "LONG default '0' ");
        e0Var.f264827c[12] = "confirm_publish_video_time_stamp";
        e0Var.f264828d.put("confirm_publish_video_time_stamp", "LONG default '0' ");
        e0Var.f264827c[13] = "is_capture_video";
        e0Var.f264828d.put("is_capture_video", "INTEGER");
        e0Var.f264827c[14] = "is_change";
        e0Var.f264828d.put("is_change", "INTEGER");
        e0Var.f264827c[15] = "is_save_source_media";
        e0Var.f264828d.put("is_save_source_media", "INTEGER");
        e0Var.f264827c[16] = "is_sava_to_sys_album_if_media_edited";
        e0Var.f264828d.put("is_sava_to_sys_album_if_media_edited", "INTEGER");
        e0Var.f264827c[17] = "aba_target_bitrate";
        e0Var.f264828d.put("aba_target_bitrate", "INTEGER");
        e0Var.f264827c[18] = "source_video_rotate";
        e0Var.f264828d.put("source_video_rotate", "INTEGER");
        e0Var.f264827c[19] = "encode_target_width";
        e0Var.f264828d.put("encode_target_width", "INTEGER");
        e0Var.f264827c[20] = "encode_target_height";
        e0Var.f264828d.put("encode_target_height", "INTEGER");
        e0Var.f264827c[21] = "encode_video_bitrate";
        e0Var.f264828d.put("encode_video_bitrate", "INTEGER");
        e0Var.f264827c[22] = "encode_frame_rate";
        e0Var.f264828d.put("encode_frame_rate", "INTEGER");
        e0Var.f264827c[23] = "encode_qp_switch";
        e0Var.f264828d.put("encode_qp_switch", "INTEGER");
        e0Var.f264827c[24] = "video_param_preset_index";
        e0Var.f264828d.put("video_param_preset_index", "INTEGER");
        e0Var.f264827c[25] = "video_param_profile_index";
        e0Var.f264828d.put("video_param_profile_index", "INTEGER");
        e0Var.f264827c[26] = "composition_info";
        e0Var.f264828d.put("composition_info", "BLOB");
        e0Var.f264827c[27] = "video_param";
        e0Var.f264828d.put("video_param", "BLOB");
        e0Var.f264827c[28] = "sns_ext_info";
        e0Var.f264828d.put("sns_ext_info", "BLOB");
        e0Var.f264827c[29] = "sns_local_id";
        e0Var.f264828d.put("sns_local_id", "INTEGER default '-1' ");
        e0Var.f264827c[30] = "is_sns_double_check";
        e0Var.f264828d.put("is_sns_double_check", "INTEGER default '0' ");
        e0Var.f264827c[31] = "is_killed_process_restart";
        e0Var.f264828d.put("is_killed_process_restart", "INTEGER default '0' ");
        e0Var.f264827c[32] = "tec_enter_scene";
        e0Var.f264828d.put("tec_enter_scene", "INTEGER default '0' ");
        e0Var.f264827c[33] = "post_session_id";
        e0Var.f264828d.put("post_session_id", "TEXT default '' ");
        e0Var.f264827c[34] = "sns_create_time";
        e0Var.f264828d.put("sns_create_time", "INTEGER default '0' ");
        e0Var.f264827c[35] = "export_video_duration_ms";
        e0Var.f264828d.put("export_video_duration_ms", "INTEGER default '0' ");
        e0Var.f264827c[36] = "rowid";
        e0Var.f264829e = " work_id TEXT default ''  PRIMARY KEY ,  work_type INTEGER,  work_code INTEGER default '-1' ,  output_video_path TEXT,  output_thumb_path TEXT,  source_video_path TEXT,  output_video_temp_path TEXT,  output_thumb_temp_path TEXT,  music_path TEXT default '' ,  confirm_remux_time_stamp LONG default '0' ,  remux_success_time_stamp LONG default '0' ,  start_remux_time_stamp LONG default '0' ,  confirm_publish_video_time_stamp LONG default '0' ,  is_capture_video INTEGER,  is_change INTEGER,  is_save_source_media INTEGER,  is_sava_to_sys_album_if_media_edited INTEGER,  aba_target_bitrate INTEGER,  source_video_rotate INTEGER,  encode_target_width INTEGER,  encode_target_height INTEGER,  encode_video_bitrate INTEGER,  encode_frame_rate INTEGER,  encode_qp_switch INTEGER,  video_param_preset_index INTEGER,  video_param_profile_index INTEGER,  composition_info BLOB,  video_param BLOB,  sns_ext_info BLOB,  sns_local_id INTEGER default '-1' ,  is_sns_double_check INTEGER default '0' ,  is_killed_process_restart INTEGER default '0' ,  tec_enter_scene INTEGER default '0' ,  post_session_id TEXT default '' ,  sns_create_time INTEGER default '0' ,  export_video_duration_ms INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        T1 = e0Var;
        U1 = new kt4.e();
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
            if (X == iHashCode) {
                try {
                    this.field_work_id = cursor.getString(i16);
                    this.f251636d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_work_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_work_code = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251621p0 == iHashCode) {
                try {
                    this.field_output_video_path = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251630x0 == iHashCode) {
                try {
                    this.field_output_thumb_path = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251632y0 == iHashCode) {
                try {
                    this.field_source_video_path = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251620l1 == iHashCode) {
                try {
                    this.field_output_video_temp_path = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251622p1 == iHashCode) {
                try {
                    this.field_output_thumb_temp_path = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251623q1 == iHashCode) {
                try {
                    this.field_music_path = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251624r1 == iHashCode) {
                try {
                    this.field_confirm_remux_time_stamp = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251625s1 == iHashCode) {
                try {
                    this.field_remux_success_time_stamp = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251626t1 == iHashCode) {
                try {
                    this.field_start_remux_time_stamp = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251627u1 == iHashCode) {
                try {
                    this.field_confirm_publish_video_time_stamp = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251628v1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_capture_video = z16;
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251629w1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_change = z16;
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251631x1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_save_source_media = z16;
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251633y1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_sava_to_sys_album_if_media_edited = z16;
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251634z1 == iHashCode) {
                try {
                    this.field_aba_target_bitrate = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_source_video_rotate = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_encode_target_width = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_encode_target_height = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_encode_video_bitrate = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_encode_frame_rate = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_encode_qp_switch = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_video_param_preset_index = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_video_param_profile_index = cursor.getInt(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_composition_info = cursor.getBlob(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_video_param = cursor.getBlob(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_sns_ext_info = cursor.getBlob(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_sns_local_id = cursor.getInt(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_is_sns_double_check = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_is_killed_process_restart = cursor.getInt(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_tec_enter_scene = cursor.getInt(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_post_session_id = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_sns_create_time = cursor.getInt(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_export_video_duration_ms = cursor.getInt(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackgroundVideoInfo", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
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
        if (this.f251636d) {
            contentValues.put("work_id", this.field_work_id);
        }
        if (this.f251637e) {
            contentValues.put("work_type", Integer.valueOf(this.field_work_type));
        }
        if (this.f251638f) {
            contentValues.put("work_code", Integer.valueOf(this.field_work_code));
        }
        if (this.f251639g) {
            contentValues.put("output_video_path", this.field_output_video_path);
        }
        if (this.f251640h) {
            contentValues.put("output_thumb_path", this.field_output_thumb_path);
        }
        if (this.f251641i) {
            contentValues.put("source_video_path", this.field_source_video_path);
        }
        if (this.f251642m) {
            contentValues.put("output_video_temp_path", this.field_output_video_temp_path);
        }
        if (this.f251643n) {
            contentValues.put("output_thumb_temp_path", this.field_output_thumb_temp_path);
        }
        if (this.field_music_path == null) {
            this.field_music_path = "";
        }
        if (this.f251644o) {
            contentValues.put("music_path", this.field_music_path);
        }
        if (this.f251645p) {
            contentValues.put("confirm_remux_time_stamp", Long.valueOf(this.field_confirm_remux_time_stamp));
        }
        if (this.f251646q) {
            contentValues.put("remux_success_time_stamp", Long.valueOf(this.field_remux_success_time_stamp));
        }
        if (this.f251647r) {
            contentValues.put("start_remux_time_stamp", Long.valueOf(this.field_start_remux_time_stamp));
        }
        if (this.f251648s) {
            contentValues.put("confirm_publish_video_time_stamp", Long.valueOf(this.field_confirm_publish_video_time_stamp));
        }
        if (this.f251649t) {
            if (this.field_is_capture_video) {
                contentValues.put("is_capture_video", (Integer) 1);
            } else {
                contentValues.put("is_capture_video", (Integer) 0);
            }
        }
        if (this.f251650u) {
            if (this.field_is_change) {
                contentValues.put("is_change", (Integer) 1);
            } else {
                contentValues.put("is_change", (Integer) 0);
            }
        }
        if (this.f251651v) {
            if (this.field_is_save_source_media) {
                contentValues.put("is_save_source_media", (Integer) 1);
            } else {
                contentValues.put("is_save_source_media", (Integer) 0);
            }
        }
        if (this.f251652w) {
            if (this.field_is_sava_to_sys_album_if_media_edited) {
                contentValues.put("is_sava_to_sys_album_if_media_edited", (Integer) 1);
            } else {
                contentValues.put("is_sava_to_sys_album_if_media_edited", (Integer) 0);
            }
        }
        if (this.f251653x) {
            contentValues.put("aba_target_bitrate", Integer.valueOf(this.field_aba_target_bitrate));
        }
        if (this.f251654y) {
            contentValues.put("source_video_rotate", Integer.valueOf(this.field_source_video_rotate));
        }
        if (this.f251655z) {
            contentValues.put("encode_target_width", Integer.valueOf(this.field_encode_target_width));
        }
        if (this.A) {
            contentValues.put("encode_target_height", Integer.valueOf(this.field_encode_target_height));
        }
        if (this.B) {
            contentValues.put("encode_video_bitrate", Integer.valueOf(this.field_encode_video_bitrate));
        }
        if (this.C) {
            contentValues.put("encode_frame_rate", Integer.valueOf(this.field_encode_frame_rate));
        }
        if (this.D) {
            contentValues.put("encode_qp_switch", Integer.valueOf(this.field_encode_qp_switch));
        }
        if (this.E) {
            contentValues.put("video_param_preset_index", Integer.valueOf(this.field_video_param_preset_index));
        }
        if (this.F) {
            contentValues.put("video_param_profile_index", Integer.valueOf(this.field_video_param_profile_index));
        }
        if (this.G) {
            contentValues.put("composition_info", this.field_composition_info);
        }
        if (this.H) {
            contentValues.put("video_param", this.field_video_param);
        }
        if (this.I) {
            contentValues.put("sns_ext_info", this.field_sns_ext_info);
        }
        if (this.f251635J) {
            contentValues.put("sns_local_id", Integer.valueOf(this.field_sns_local_id));
        }
        if (this.K) {
            contentValues.put("is_sns_double_check", Integer.valueOf(this.field_is_sns_double_check));
        }
        if (this.L) {
            contentValues.put("is_killed_process_restart", Integer.valueOf(this.field_is_killed_process_restart));
        }
        if (this.M) {
            contentValues.put("tec_enter_scene", Integer.valueOf(this.field_tec_enter_scene));
        }
        if (this.field_post_session_id == null) {
            this.field_post_session_id = "";
        }
        if (this.N) {
            contentValues.put("post_session_id", this.field_post_session_id);
        }
        if (this.P) {
            contentValues.put("sns_create_time", Integer.valueOf(this.field_sns_create_time));
        }
        if (this.Q) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackgroundVideoInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BackgroundVideoInfo ( ");
        ht4.e0 e0Var = T1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : W) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackgroundVideoInfo", "createTableSql %s", str2);
            i0Var.i("BackgroundVideoInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BackgroundVideoInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackgroundVideoInfo", "updateTableSql %s", str3);
            i0Var.i("BackgroundVideoInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackgroundVideoInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return T1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return U1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_work_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return R;
    }

    @Override // ht4.f0
    public String getTableName() {
        return R.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("work_id")) {
            this.field_work_id = contentValues.getAsString("work_id");
            if (z16) {
                this.f251636d = true;
            }
        }
        if (contentValues.containsKey("work_type")) {
            this.field_work_type = contentValues.getAsInteger("work_type").intValue();
            if (z16) {
                this.f251637e = true;
            }
        }
        if (contentValues.containsKey("work_code")) {
            this.field_work_code = contentValues.getAsInteger("work_code").intValue();
            if (z16) {
                this.f251638f = true;
            }
        }
        if (contentValues.containsKey("output_video_path")) {
            this.field_output_video_path = contentValues.getAsString("output_video_path");
            if (z16) {
                this.f251639g = true;
            }
        }
        if (contentValues.containsKey("output_thumb_path")) {
            this.field_output_thumb_path = contentValues.getAsString("output_thumb_path");
            if (z16) {
                this.f251640h = true;
            }
        }
        if (contentValues.containsKey("source_video_path")) {
            this.field_source_video_path = contentValues.getAsString("source_video_path");
            if (z16) {
                this.f251641i = true;
            }
        }
        if (contentValues.containsKey("output_video_temp_path")) {
            this.field_output_video_temp_path = contentValues.getAsString("output_video_temp_path");
            if (z16) {
                this.f251642m = true;
            }
        }
        if (contentValues.containsKey("output_thumb_temp_path")) {
            this.field_output_thumb_temp_path = contentValues.getAsString("output_thumb_temp_path");
            if (z16) {
                this.f251643n = true;
            }
        }
        if (contentValues.containsKey("music_path")) {
            this.field_music_path = contentValues.getAsString("music_path");
            if (z16) {
                this.f251644o = true;
            }
        }
        if (contentValues.containsKey("confirm_remux_time_stamp")) {
            this.field_confirm_remux_time_stamp = contentValues.getAsLong("confirm_remux_time_stamp").longValue();
            if (z16) {
                this.f251645p = true;
            }
        }
        if (contentValues.containsKey("remux_success_time_stamp")) {
            this.field_remux_success_time_stamp = contentValues.getAsLong("remux_success_time_stamp").longValue();
            if (z16) {
                this.f251646q = true;
            }
        }
        if (contentValues.containsKey("start_remux_time_stamp")) {
            this.field_start_remux_time_stamp = contentValues.getAsLong("start_remux_time_stamp").longValue();
            if (z16) {
                this.f251647r = true;
            }
        }
        if (contentValues.containsKey("confirm_publish_video_time_stamp")) {
            this.field_confirm_publish_video_time_stamp = contentValues.getAsLong("confirm_publish_video_time_stamp").longValue();
            if (z16) {
                this.f251648s = true;
            }
        }
        if (contentValues.containsKey("is_capture_video")) {
            this.field_is_capture_video = contentValues.getAsInteger("is_capture_video").intValue() != 0;
            if (z16) {
                this.f251649t = true;
            }
        }
        if (contentValues.containsKey("is_change")) {
            this.field_is_change = contentValues.getAsInteger("is_change").intValue() != 0;
            if (z16) {
                this.f251650u = true;
            }
        }
        if (contentValues.containsKey("is_save_source_media")) {
            this.field_is_save_source_media = contentValues.getAsInteger("is_save_source_media").intValue() != 0;
            if (z16) {
                this.f251651v = true;
            }
        }
        if (contentValues.containsKey("is_sava_to_sys_album_if_media_edited")) {
            this.field_is_sava_to_sys_album_if_media_edited = contentValues.getAsInteger("is_sava_to_sys_album_if_media_edited").intValue() != 0;
            if (z16) {
                this.f251652w = true;
            }
        }
        if (contentValues.containsKey("aba_target_bitrate")) {
            this.field_aba_target_bitrate = contentValues.getAsInteger("aba_target_bitrate").intValue();
            if (z16) {
                this.f251653x = true;
            }
        }
        if (contentValues.containsKey("source_video_rotate")) {
            this.field_source_video_rotate = contentValues.getAsInteger("source_video_rotate").intValue();
            if (z16) {
                this.f251654y = true;
            }
        }
        if (contentValues.containsKey("encode_target_width")) {
            this.field_encode_target_width = contentValues.getAsInteger("encode_target_width").intValue();
            if (z16) {
                this.f251655z = true;
            }
        }
        if (contentValues.containsKey("encode_target_height")) {
            this.field_encode_target_height = contentValues.getAsInteger("encode_target_height").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("encode_video_bitrate")) {
            this.field_encode_video_bitrate = contentValues.getAsInteger("encode_video_bitrate").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("encode_frame_rate")) {
            this.field_encode_frame_rate = contentValues.getAsInteger("encode_frame_rate").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("encode_qp_switch")) {
            this.field_encode_qp_switch = contentValues.getAsInteger("encode_qp_switch").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("video_param_preset_index")) {
            this.field_video_param_preset_index = contentValues.getAsInteger("video_param_preset_index").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("video_param_profile_index")) {
            this.field_video_param_profile_index = contentValues.getAsInteger("video_param_profile_index").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("composition_info")) {
            this.field_composition_info = contentValues.getAsByteArray("composition_info");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("video_param")) {
            this.field_video_param = contentValues.getAsByteArray("video_param");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("sns_ext_info")) {
            this.field_sns_ext_info = contentValues.getAsByteArray("sns_ext_info");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("sns_local_id")) {
            this.field_sns_local_id = contentValues.getAsInteger("sns_local_id").intValue();
            if (z16) {
                this.f251635J = true;
            }
        }
        if (contentValues.containsKey("is_sns_double_check")) {
            this.field_is_sns_double_check = contentValues.getAsInteger("is_sns_double_check").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("is_killed_process_restart")) {
            this.field_is_killed_process_restart = contentValues.getAsInteger("is_killed_process_restart").intValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("tec_enter_scene")) {
            this.field_tec_enter_scene = contentValues.getAsInteger("tec_enter_scene").intValue();
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("post_session_id")) {
            this.field_post_session_id = contentValues.getAsString("post_session_id");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("sns_create_time")) {
            this.field_sns_create_time = contentValues.getAsInteger("sns_create_time").intValue();
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("export_video_duration_ms")) {
            this.field_export_video_duration_ms = contentValues.getAsInteger("export_video_duration_ms").intValue();
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
