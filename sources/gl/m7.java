package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class m7 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final ht4.e0 H1;
    public static final kt4.e I1;
    public static final lt4.i0 M;
    public static final String[] N;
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
    public static final int f250945l1;

    /* renamed from: p0 */
    public static final int f250946p0;

    /* renamed from: p1 */
    public static final int f250947p1;

    /* renamed from: q1 */
    public static final int f250948q1;

    /* renamed from: r1 */
    public static final int f250949r1;

    /* renamed from: s1 */
    public static final int f250950s1;

    /* renamed from: t1 */
    public static final int f250951t1;

    /* renamed from: u1 */
    public static final int f250952u1;

    /* renamed from: v1 */
    public static final int f250953v1;

    /* renamed from: w1 */
    public static final int f250954w1;

    /* renamed from: x0 */
    public static final int f250955x0;

    /* renamed from: x1 */
    public static final int f250956x1;

    /* renamed from: y0 */
    public static final int f250957y0;

    /* renamed from: y1 */
    public static final int f250958y1;

    /* renamed from: z1 */
    public static final int f250959z1;
    public String field_action_app_nickname;
    public String field_action_app_username;
    public String field_action_before_jump_text;
    public String field_action_dark_icon_url;
    public int field_action_emotion_designer_uin;
    public String field_action_jump_text;
    public String field_action_normal_icon_url;
    public int field_action_type;
    public String field_action_url;
    public String field_corp_name;
    public String field_description;
    public String field_detail_atmosphere_pag_url;
    public String field_detail_dynamic_url;
    public String field_detail_image_url;
    public String field_detail_image_url_md5;
    public String field_ecs_jump_info_str;
    public String field_joint_label_text;
    public String field_logo_md5;
    public String field_logo_url;
    public String field_outer_jump_action_app_username;
    public int field_outer_jump_action_jump_newlife;
    public String field_outer_jump_action_jump_text;
    public int field_outer_jump_action_type;
    public String field_packet_id;
    public String field_same_receive_link;
    public int field_subtype_id;
    public String field_title;
    public long field_update_time;
    public String field_wxapp_info_app_name;
    public String field_wxapp_info_app_path;
    public String field_wxapp_info_icon_url;
    public String field_wxapp_info_wording;

    /* renamed from: d */
    public boolean f250961d = true;

    /* renamed from: e */
    public boolean f250962e = true;

    /* renamed from: f */
    public boolean f250963f = true;

    /* renamed from: g */
    public boolean f250964g = true;

    /* renamed from: h */
    public boolean f250965h = true;

    /* renamed from: i */
    public boolean f250966i = true;

    /* renamed from: m */
    public boolean f250967m = true;

    /* renamed from: n */
    public boolean f250968n = true;

    /* renamed from: o */
    public boolean f250969o = true;

    /* renamed from: p */
    public boolean f250970p = true;

    /* renamed from: q */
    public boolean f250971q = true;

    /* renamed from: r */
    public boolean f250972r = true;

    /* renamed from: s */
    public boolean f250973s = true;

    /* renamed from: t */
    public boolean f250974t = true;

    /* renamed from: u */
    public boolean f250975u = true;

    /* renamed from: v */
    public boolean f250976v = true;

    /* renamed from: w */
    public boolean f250977w = true;

    /* renamed from: x */
    public boolean f250978x = true;

    /* renamed from: y */
    public boolean f250979y = true;

    /* renamed from: z */
    public boolean f250980z = true;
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
    public boolean f250960J = true;
    public boolean K = true;
    public boolean L = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LocalRedPacketStoryInfo");
        M = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        N = new String[]{"CREATE INDEX IF NOT EXISTS LocalRedPacketStoryInfoPacketIdIndex ON LocalRedPacketStoryInfo(packet_id)"};
        P = 110371416;
        Q = 2027875547;
        R = 2027867370;
        S = -1724546052;
        T = -1272136192;
        U = 1583758243;
        V = 1852205030;
        W = 1843611805;
        X = -2114951115;
        Y = 1806137394;
        Z = -573446013;
        f250946p0 = 295606784;
        f250955x0 = -1534620461;
        f250957y0 = -2067848235;
        f250945l1 = -673617299;
        f250947p1 = 1746815759;
        f250948q1 = -318659967;
        f250949r1 = -1647381305;
        f250950s1 = 485096696;
        f250951t1 = 138923273;
        f250952u1 = -870841349;
        f250953v1 = -870781547;
        f250954w1 = -203369402;
        f250956x1 = 1518889659;
        f250958y1 = 940715735;
        f250959z1 = -1275651555;
        A1 = 1352636508;
        B1 = -583819178;
        C1 = 337884930;
        D1 = 921061968;
        E1 = 1790462631;
        F1 = -649835289;
        G1 = 108705909;
        H1 = initAutoDBInfo(m7.class);
        I1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[32];
        String[] strArr = new String[33];
        e0Var.f264827c = strArr;
        strArr[0] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[1] = "logo_url";
        e0Var.f264828d.put("logo_url", "TEXT");
        e0Var.f264827c[2] = "logo_md5";
        e0Var.f264828d.put("logo_md5", "TEXT");
        e0Var.f264827c[3] = "description";
        e0Var.f264828d.put("description", "TEXT");
        e0Var.f264827c[4] = "corp_name";
        e0Var.f264828d.put("corp_name", "TEXT");
        e0Var.f264827c[5] = "action_type";
        e0Var.f264828d.put("action_type", "INTEGER");
        e0Var.f264827c[6] = "action_url";
        e0Var.f264828d.put("action_url", "TEXT");
        e0Var.f264827c[7] = "action_app_username";
        e0Var.f264828d.put("action_app_username", "TEXT");
        e0Var.f264827c[8] = "action_app_nickname";
        e0Var.f264828d.put("action_app_nickname", "TEXT");
        e0Var.f264827c[9] = "packet_id";
        e0Var.f264828d.put("packet_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "packet_id";
        e0Var.f264827c[10] = "update_time";
        e0Var.f264828d.put("update_time", "LONG");
        e0Var.f264827c[11] = "subtype_id";
        e0Var.f264828d.put("subtype_id", "INTEGER");
        e0Var.f264827c[12] = "action_emotion_designer_uin";
        e0Var.f264828d.put("action_emotion_designer_uin", "INTEGER");
        e0Var.f264827c[13] = "action_jump_text";
        e0Var.f264828d.put("action_jump_text", "TEXT");
        e0Var.f264827c[14] = "joint_label_text";
        e0Var.f264828d.put("joint_label_text", "TEXT");
        e0Var.f264827c[15] = "same_receive_link";
        e0Var.f264828d.put("same_receive_link", "TEXT");
        e0Var.f264827c[16] = "detail_dynamic_url";
        e0Var.f264828d.put("detail_dynamic_url", "TEXT");
        e0Var.f264827c[17] = "action_before_jump_text";
        e0Var.f264828d.put("action_before_jump_text", "TEXT");
        e0Var.f264827c[18] = "action_normal_icon_url";
        e0Var.f264828d.put("action_normal_icon_url", "TEXT");
        e0Var.f264827c[19] = "action_dark_icon_url";
        e0Var.f264828d.put("action_dark_icon_url", "TEXT");
        e0Var.f264827c[20] = "wxapp_info_app_name";
        e0Var.f264828d.put("wxapp_info_app_name", "TEXT");
        e0Var.f264827c[21] = "wxapp_info_app_path";
        e0Var.f264828d.put("wxapp_info_app_path", "TEXT");
        e0Var.f264827c[22] = "wxapp_info_wording";
        e0Var.f264828d.put("wxapp_info_wording", "TEXT");
        e0Var.f264827c[23] = "wxapp_info_icon_url";
        e0Var.f264828d.put("wxapp_info_icon_url", "TEXT");
        e0Var.f264827c[24] = "detail_atmosphere_pag_url";
        e0Var.f264828d.put("detail_atmosphere_pag_url", "TEXT");
        e0Var.f264827c[25] = "detail_image_url";
        e0Var.f264828d.put("detail_image_url", "TEXT");
        e0Var.f264827c[26] = "detail_image_url_md5";
        e0Var.f264828d.put("detail_image_url_md5", "TEXT");
        e0Var.f264827c[27] = "outer_jump_action_type";
        e0Var.f264828d.put("outer_jump_action_type", "INTEGER");
        e0Var.f264827c[28] = "outer_jump_action_jump_text";
        e0Var.f264828d.put("outer_jump_action_jump_text", "TEXT");
        e0Var.f264827c[29] = "outer_jump_action_app_username";
        e0Var.f264828d.put("outer_jump_action_app_username", "TEXT");
        e0Var.f264827c[30] = "outer_jump_action_jump_newlife";
        e0Var.f264828d.put("outer_jump_action_jump_newlife", "INTEGER");
        e0Var.f264827c[31] = "ecs_jump_info_str";
        e0Var.f264828d.put("ecs_jump_info_str", "TEXT");
        e0Var.f264827c[32] = "rowid";
        e0Var.f264829e = " title TEXT,  logo_url TEXT,  logo_md5 TEXT,  description TEXT,  corp_name TEXT,  action_type INTEGER,  action_url TEXT,  action_app_username TEXT,  action_app_nickname TEXT,  packet_id TEXT PRIMARY KEY ,  update_time LONG,  subtype_id INTEGER,  action_emotion_designer_uin INTEGER,  action_jump_text TEXT,  joint_label_text TEXT,  same_receive_link TEXT,  detail_dynamic_url TEXT,  action_before_jump_text TEXT,  action_normal_icon_url TEXT,  action_dark_icon_url TEXT,  wxapp_info_app_name TEXT,  wxapp_info_app_path TEXT,  wxapp_info_wording TEXT,  wxapp_info_icon_url TEXT,  detail_atmosphere_pag_url TEXT,  detail_image_url TEXT,  detail_image_url_md5 TEXT,  outer_jump_action_type INTEGER,  outer_jump_action_jump_text TEXT,  outer_jump_action_app_username TEXT,  outer_jump_action_jump_newlife INTEGER,  ecs_jump_info_str TEXT";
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
            if (P == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_logo_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_logo_md5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_corp_name = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_action_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_action_url = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_action_app_username = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_action_app_nickname = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_packet_id = cursor.getString(i16);
                    this.f250970p = true;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_update_time = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250946p0 == iHashCode) {
                try {
                    this.field_subtype_id = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250955x0 == iHashCode) {
                try {
                    this.field_action_emotion_designer_uin = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250957y0 == iHashCode) {
                try {
                    this.field_action_jump_text = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250945l1 == iHashCode) {
                try {
                    this.field_joint_label_text = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250947p1 == iHashCode) {
                try {
                    this.field_same_receive_link = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250948q1 == iHashCode) {
                try {
                    this.field_detail_dynamic_url = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250949r1 == iHashCode) {
                try {
                    this.field_action_before_jump_text = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250950s1 == iHashCode) {
                try {
                    this.field_action_normal_icon_url = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250951t1 == iHashCode) {
                try {
                    this.field_action_dark_icon_url = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250952u1 == iHashCode) {
                try {
                    this.field_wxapp_info_app_name = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250953v1 == iHashCode) {
                try {
                    this.field_wxapp_info_app_path = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250954w1 == iHashCode) {
                try {
                    this.field_wxapp_info_wording = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250956x1 == iHashCode) {
                try {
                    this.field_wxapp_info_icon_url = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250958y1 == iHashCode) {
                try {
                    this.field_detail_atmosphere_pag_url = cursor.getString(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250959z1 == iHashCode) {
                try {
                    this.field_detail_image_url = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_detail_image_url_md5 = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_outer_jump_action_type = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_outer_jump_action_jump_text = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_outer_jump_action_app_username = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_outer_jump_action_jump_newlife = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_ecs_jump_info_str = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250961d) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f250962e) {
            contentValues.put("logo_url", this.field_logo_url);
        }
        if (this.f250963f) {
            contentValues.put("logo_md5", this.field_logo_md5);
        }
        if (this.f250964g) {
            contentValues.put("description", this.field_description);
        }
        if (this.f250965h) {
            contentValues.put("corp_name", this.field_corp_name);
        }
        if (this.f250966i) {
            contentValues.put("action_type", Integer.valueOf(this.field_action_type));
        }
        if (this.f250967m) {
            contentValues.put("action_url", this.field_action_url);
        }
        if (this.f250968n) {
            contentValues.put("action_app_username", this.field_action_app_username);
        }
        if (this.f250969o) {
            contentValues.put("action_app_nickname", this.field_action_app_nickname);
        }
        if (this.f250970p) {
            contentValues.put("packet_id", this.field_packet_id);
        }
        if (this.f250971q) {
            contentValues.put("update_time", Long.valueOf(this.field_update_time));
        }
        if (this.f250972r) {
            contentValues.put("subtype_id", Integer.valueOf(this.field_subtype_id));
        }
        if (this.f250973s) {
            contentValues.put("action_emotion_designer_uin", Integer.valueOf(this.field_action_emotion_designer_uin));
        }
        if (this.f250974t) {
            contentValues.put("action_jump_text", this.field_action_jump_text);
        }
        if (this.f250975u) {
            contentValues.put("joint_label_text", this.field_joint_label_text);
        }
        if (this.f250976v) {
            contentValues.put("same_receive_link", this.field_same_receive_link);
        }
        if (this.f250977w) {
            contentValues.put("detail_dynamic_url", this.field_detail_dynamic_url);
        }
        if (this.f250978x) {
            contentValues.put("action_before_jump_text", this.field_action_before_jump_text);
        }
        if (this.f250979y) {
            contentValues.put("action_normal_icon_url", this.field_action_normal_icon_url);
        }
        if (this.f250980z) {
            contentValues.put("action_dark_icon_url", this.field_action_dark_icon_url);
        }
        if (this.A) {
            contentValues.put("wxapp_info_app_name", this.field_wxapp_info_app_name);
        }
        if (this.B) {
            contentValues.put("wxapp_info_app_path", this.field_wxapp_info_app_path);
        }
        if (this.C) {
            contentValues.put("wxapp_info_wording", this.field_wxapp_info_wording);
        }
        if (this.D) {
            contentValues.put("wxapp_info_icon_url", this.field_wxapp_info_icon_url);
        }
        if (this.E) {
            contentValues.put("detail_atmosphere_pag_url", this.field_detail_atmosphere_pag_url);
        }
        if (this.F) {
            contentValues.put("detail_image_url", this.field_detail_image_url);
        }
        if (this.G) {
            contentValues.put("detail_image_url_md5", this.field_detail_image_url_md5);
        }
        if (this.H) {
            contentValues.put("outer_jump_action_type", Integer.valueOf(this.field_outer_jump_action_type));
        }
        if (this.I) {
            contentValues.put("outer_jump_action_jump_text", this.field_outer_jump_action_jump_text);
        }
        if (this.f250960J) {
            contentValues.put("outer_jump_action_app_username", this.field_outer_jump_action_app_username);
        }
        if (this.K) {
            contentValues.put("outer_jump_action_jump_newlife", Integer.valueOf(this.field_outer_jump_action_jump_newlife));
        }
        if (this.L) {
            contentValues.put("ecs_jump_info_str", this.field_ecs_jump_info_str);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LocalRedPacketStoryInfo ( ");
        ht4.e0 e0Var = H1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : N) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", "createTableSql %s", str2);
            i0Var.i("LocalRedPacketStoryInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LocalRedPacketStoryInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", "updateTableSql %s", str3);
            i0Var.i("LocalRedPacketStoryInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLocalRedPacketStoryInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_packet_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return M;
    }

    @Override // ht4.f0
    public String getTableName() {
        return M.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f250961d = true;
            }
        }
        if (contentValues.containsKey("logo_url")) {
            this.field_logo_url = contentValues.getAsString("logo_url");
            if (z16) {
                this.f250962e = true;
            }
        }
        if (contentValues.containsKey("logo_md5")) {
            this.field_logo_md5 = contentValues.getAsString("logo_md5");
            if (z16) {
                this.f250963f = true;
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.f250964g = true;
            }
        }
        if (contentValues.containsKey("corp_name")) {
            this.field_corp_name = contentValues.getAsString("corp_name");
            if (z16) {
                this.f250965h = true;
            }
        }
        if (contentValues.containsKey("action_type")) {
            this.field_action_type = contentValues.getAsInteger("action_type").intValue();
            if (z16) {
                this.f250966i = true;
            }
        }
        if (contentValues.containsKey("action_url")) {
            this.field_action_url = contentValues.getAsString("action_url");
            if (z16) {
                this.f250967m = true;
            }
        }
        if (contentValues.containsKey("action_app_username")) {
            this.field_action_app_username = contentValues.getAsString("action_app_username");
            if (z16) {
                this.f250968n = true;
            }
        }
        if (contentValues.containsKey("action_app_nickname")) {
            this.field_action_app_nickname = contentValues.getAsString("action_app_nickname");
            if (z16) {
                this.f250969o = true;
            }
        }
        if (contentValues.containsKey("packet_id")) {
            this.field_packet_id = contentValues.getAsString("packet_id");
            if (z16) {
                this.f250970p = true;
            }
        }
        if (contentValues.containsKey("update_time")) {
            this.field_update_time = contentValues.getAsLong("update_time").longValue();
            if (z16) {
                this.f250971q = true;
            }
        }
        if (contentValues.containsKey("subtype_id")) {
            this.field_subtype_id = contentValues.getAsInteger("subtype_id").intValue();
            if (z16) {
                this.f250972r = true;
            }
        }
        if (contentValues.containsKey("action_emotion_designer_uin")) {
            this.field_action_emotion_designer_uin = contentValues.getAsInteger("action_emotion_designer_uin").intValue();
            if (z16) {
                this.f250973s = true;
            }
        }
        if (contentValues.containsKey("action_jump_text")) {
            this.field_action_jump_text = contentValues.getAsString("action_jump_text");
            if (z16) {
                this.f250974t = true;
            }
        }
        if (contentValues.containsKey("joint_label_text")) {
            this.field_joint_label_text = contentValues.getAsString("joint_label_text");
            if (z16) {
                this.f250975u = true;
            }
        }
        if (contentValues.containsKey("same_receive_link")) {
            this.field_same_receive_link = contentValues.getAsString("same_receive_link");
            if (z16) {
                this.f250976v = true;
            }
        }
        if (contentValues.containsKey("detail_dynamic_url")) {
            this.field_detail_dynamic_url = contentValues.getAsString("detail_dynamic_url");
            if (z16) {
                this.f250977w = true;
            }
        }
        if (contentValues.containsKey("action_before_jump_text")) {
            this.field_action_before_jump_text = contentValues.getAsString("action_before_jump_text");
            if (z16) {
                this.f250978x = true;
            }
        }
        if (contentValues.containsKey("action_normal_icon_url")) {
            this.field_action_normal_icon_url = contentValues.getAsString("action_normal_icon_url");
            if (z16) {
                this.f250979y = true;
            }
        }
        if (contentValues.containsKey("action_dark_icon_url")) {
            this.field_action_dark_icon_url = contentValues.getAsString("action_dark_icon_url");
            if (z16) {
                this.f250980z = true;
            }
        }
        if (contentValues.containsKey("wxapp_info_app_name")) {
            this.field_wxapp_info_app_name = contentValues.getAsString("wxapp_info_app_name");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("wxapp_info_app_path")) {
            this.field_wxapp_info_app_path = contentValues.getAsString("wxapp_info_app_path");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("wxapp_info_wording")) {
            this.field_wxapp_info_wording = contentValues.getAsString("wxapp_info_wording");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("wxapp_info_icon_url")) {
            this.field_wxapp_info_icon_url = contentValues.getAsString("wxapp_info_icon_url");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("detail_atmosphere_pag_url")) {
            this.field_detail_atmosphere_pag_url = contentValues.getAsString("detail_atmosphere_pag_url");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("detail_image_url")) {
            this.field_detail_image_url = contentValues.getAsString("detail_image_url");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("detail_image_url_md5")) {
            this.field_detail_image_url_md5 = contentValues.getAsString("detail_image_url_md5");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("outer_jump_action_type")) {
            this.field_outer_jump_action_type = contentValues.getAsInteger("outer_jump_action_type").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("outer_jump_action_jump_text")) {
            this.field_outer_jump_action_jump_text = contentValues.getAsString("outer_jump_action_jump_text");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("outer_jump_action_app_username")) {
            this.field_outer_jump_action_app_username = contentValues.getAsString("outer_jump_action_app_username");
            if (z16) {
                this.f250960J = true;
            }
        }
        if (contentValues.containsKey("outer_jump_action_jump_newlife")) {
            this.field_outer_jump_action_jump_newlife = contentValues.getAsInteger("outer_jump_action_jump_newlife").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("ecs_jump_info_str")) {
            this.field_ecs_jump_info_str = contentValues.getAsString("ecs_jump_info_str");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
