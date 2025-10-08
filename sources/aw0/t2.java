package aw0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.Map;
import wq4.e74;
import wq4.mm6;
import wq4.u26;

/* loaded from: classes7.dex */
public class t2 {
    public long K;
    public String L;
    public String M;
    public String N;
    public String O;
    public mm6 Q;
    public String S;
    public int T;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0 */
    public boolean f9962a0;

    /* renamed from: b0 */
    public boolean f9964b0;

    /* renamed from: c0 */
    public boolean f9966c0;

    /* renamed from: r */
    public String f9981r;
    public String B = "";
    public String C = "";
    public String D = "";
    public boolean P = false;
    public String R = "";
    public int U = -1;

    /* renamed from: a */
    public String f9961a = "";

    /* renamed from: b */
    public String f9963b = "";

    /* renamed from: c */
    public long f9965c = 0;

    /* renamed from: d */
    public int f9967d = 0;

    /* renamed from: e */
    public int f9968e = 0;

    /* renamed from: f */
    public int f9969f = 0;

    /* renamed from: g */
    public int f9970g = 0;

    /* renamed from: h */
    public int f9971h = 0;

    /* renamed from: i */
    public int f9972i = 0;

    /* renamed from: j */
    public long f9973j = 0;

    /* renamed from: k */
    public long f9974k = 0;

    /* renamed from: l */
    public long f9975l = 0;

    /* renamed from: m */
    public int f9976m = 0;

    /* renamed from: n */
    public long f9977n = 0;

    /* renamed from: o */
    public int f9978o = 0;

    /* renamed from: p */
    public int f9979p = 0;

    /* renamed from: q */
    public String f9980q = "";

    /* renamed from: s */
    public String f9982s = "";

    /* renamed from: t */
    public int f9983t = 0;

    /* renamed from: u */
    public int f9984u = 0;

    /* renamed from: v */
    public String f9985v = "";

    /* renamed from: w */
    public String f9986w = "";

    /* renamed from: x */
    public int f9987x = 0;

    /* renamed from: y */
    public long f9988y = 0;

    /* renamed from: z */
    public String f9989z = "";
    public String A = "";
    public u26 E = new u26();
    public String F = "";
    public int G = 0;
    public e74 H = new e74();
    public int I = 0;

    /* renamed from: J */
    public int f9960J = 0;

    public t2() {
        this.Q = null;
        this.Q = null;
    }

    public static String c(String str) {
        try {
            Map mapC = da.c(str, "msg", null);
            return mapC != null ? (String) mapC.get(".msg.videomsg.$cdnvideourl") : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public void a(Cursor cursor) {
        this.f9961a = cursor.getString(0);
        this.f9963b = cursor.getString(1);
        this.f9965c = cursor.getLong(2);
        this.f9967d = cursor.getInt(3);
        this.f9968e = cursor.getInt(4);
        this.f9969f = cursor.getInt(5);
        this.f9970g = cursor.getInt(6);
        this.f9971h = cursor.getInt(7);
        p(cursor.getInt(8));
        this.f9973j = cursor.getLong(9);
        this.f9974k = cursor.getLong(10);
        this.f9975l = cursor.getLong(11);
        this.f9976m = cursor.getInt(12);
        this.f9977n = cursor.getLong(13);
        this.f9978o = cursor.getInt(14);
        this.f9979p = cursor.getInt(15);
        this.f9980q = cursor.getString(16);
        this.f9982s = cursor.getString(17);
        this.f9983t = cursor.getInt(18);
        this.f9984u = cursor.getInt(19);
        this.f9985v = cursor.getString(20);
        this.f9986w = cursor.getString(21);
        this.f9987x = cursor.getInt(22);
        this.f9988y = cursor.getLong(23);
        this.f9989z = cursor.getString(24);
        this.A = cursor.getString(25);
        byte[] blob = cursor.getBlob(26);
        u26 u26Var = new u26();
        this.E = u26Var;
        try {
            u26Var.parseFrom(blob);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfo", e16, "", new Object[0]);
        }
        this.F = cursor.getString(27);
        this.G = cursor.getInt(28);
        byte[] blob2 = cursor.getBlob(29);
        e74 e74Var = new e74();
        this.H = e74Var;
        try {
            e74Var.parseFrom(blob2);
        } catch (Exception unused) {
        }
        this.I = cursor.getInt(30);
        this.f9960J = cursor.getInt(31);
        this.K = cursor.getInt(32);
        this.M = cursor.getString(33);
        this.N = cursor.getString(34);
        this.S = cursor.getString(35);
        this.T = cursor.getInt(36);
        this.O = cursor.getString(37);
        this.B = cursor.getString(38);
        this.C = cursor.getString(39);
        this.D = cursor.getString(40);
        byte[] blob3 = cursor.getBlob(41);
        mm6 mm6Var = new mm6();
        this.Q = mm6Var;
        try {
            mm6Var.parseFrom(blob3);
        } catch (Exception unused2) {
        }
        this.R = cursor.getString(42);
        this.f9981r = cursor.getString(43);
        this.L = cursor.getString(44);
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.U & 1) != 0) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, d());
        }
        if ((this.U & 2) != 0) {
            String str = this.f9963b;
            if (str == null) {
                str = "";
            }
            contentValues.put("clientid", str);
        }
        if ((this.U & 4) != 0) {
            contentValues.put("msgsvrid", Long.valueOf(this.f9965c));
        }
        if ((this.U & 8) != 0) {
            contentValues.put("netoffset", Integer.valueOf(this.f9967d));
        }
        if ((this.U & 16) != 0) {
            contentValues.put("filenowsize", Integer.valueOf(this.f9968e));
        }
        if ((this.U & 32) != 0) {
            contentValues.put("totallen", Integer.valueOf(this.f9969f));
        }
        if ((this.U & 64) != 0) {
            contentValues.put("thumbnetoffset", Integer.valueOf(this.f9970g));
        }
        if ((this.U & 128) != 0) {
            contentValues.put("thumblen", Integer.valueOf(this.f9971h));
        }
        if ((this.U & 256) != 0) {
            contentValues.put("status", Integer.valueOf(this.f9972i));
        }
        if ((this.U & 512) != 0) {
            contentValues.put("createtime", Long.valueOf(this.f9973j));
        }
        if ((this.U & 1024) != 0) {
            contentValues.put("lastmodifytime", Long.valueOf(this.f9974k));
        }
        if ((this.U & 2048) != 0) {
            contentValues.put("downloadtime", Long.valueOf(this.f9975l));
        }
        if ((this.U & 4096) != 0) {
            contentValues.put("videolength", Integer.valueOf(this.f9976m));
        }
        if ((this.U & 8192) != 0) {
            contentValues.put("msglocalid", Long.valueOf(this.f9977n));
        }
        if ((this.U & 16384) != 0) {
            contentValues.put("nettimes", Integer.valueOf(this.f9978o));
        }
        if ((this.U & 32768) != 0) {
            contentValues.put("cameratype", Integer.valueOf(this.f9979p));
        }
        if ((this.U & 65536) != 0) {
            contentValues.put("user", h());
        }
        if ((this.U & 131072) != 0) {
            contentValues.put("human", e());
        }
        if ((this.U & 262144) != 0) {
            contentValues.put("reserved1", Integer.valueOf(this.f9983t));
        }
        if ((this.U & 524288) != 0) {
            contentValues.put("reserved2", Integer.valueOf(this.f9984u));
        }
        if ((this.U & 1048576) != 0) {
            contentValues.put("reserved3", f());
        }
        if ((this.U & 2097152) != 0) {
            contentValues.put("reserved4", g());
        }
        if ((this.U & 4194304) != 0) {
            contentValues.put("videofuncflag", Integer.valueOf(this.f9987x));
        }
        if ((this.U & 8388608) != 0) {
            contentValues.put("masssendid", Long.valueOf(this.f9988y));
        }
        if ((this.U & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0) {
            contentValues.put("masssendlist", this.f9989z);
        }
        if ((this.U & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0) {
            contentValues.put("videomd5", this.A);
        }
        if ((this.U & 67108864) != 0) {
            byte[] byteArray = new byte[0];
            try {
                byteArray = this.E.toByteArray();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfo", e16, "", new Object[0]);
            }
            contentValues.put("streamvideo", byteArray);
        }
        if ((this.U & 134217728) != 0) {
            contentValues.put("statextstr", this.F);
        }
        if ((this.U & 268435456) != 0) {
            contentValues.put("downloadscene", Integer.valueOf(this.G));
        }
        if ((this.U & 536870912) != 0) {
            byte[] byteArray2 = new byte[0];
            try {
                byteArray2 = this.H.toByteArray();
            } catch (Exception unused) {
            }
            contentValues.put("mmsightextinfo", byteArray2);
        }
        if ((this.U & 1) != 0) {
            contentValues.put("preloadsize", Integer.valueOf(this.I));
        }
        if ((this.U & 2) != 0) {
            contentValues.put("videoformat", Integer.valueOf(this.f9960J));
        }
        if (this.V) {
            contentValues.put("forward_msg_local_id", Long.valueOf(this.K));
        }
        if (this.W) {
            contentValues.put("msg_uuid", this.M);
        }
        if (this.X) {
            contentValues.put("share_app_info", this.N);
        }
        if (this.Y) {
            contentValues.put("origin_file_name", this.S);
        }
        if (this.Z) {
            contentValues.put("had_clicked_video", Boolean.valueOf(this.T == 1));
        }
        if (this.P) {
            contentValues.put("media_id", this.O);
        }
        if (!TextUtils.isEmpty(this.B)) {
            contentValues.put("media_flag", this.B);
        }
        if (!TextUtils.isEmpty(this.C)) {
            contentValues.put("video_path", this.C);
        }
        if (!TextUtils.isEmpty(this.D)) {
            contentValues.put("media_cdnid", this.D);
        }
        mm6 mm6Var = this.Q;
        if (mm6Var != null) {
            byte[] byteArray3 = new byte[0];
            try {
                byteArray3 = mm6Var.toByteArray();
            } catch (Exception unused2) {
            }
            contentValues.put("video_wxa_info", byteArray3);
        }
        if (this.f9962a0) {
            contentValues.put("weapp_source_username", this.R);
        }
        if (this.f9964b0) {
            contentValues.put("msg_talker", this.f9981r);
        }
        if (this.f9966c0) {
            contentValues.put("forward_msg_talker", this.L);
        }
        return contentValues;
    }

    public String d() {
        String str = this.f9961a;
        return str == null ? "" : str;
    }

    public String e() {
        String str = this.f9982s;
        return str == null ? "" : str;
    }

    public String f() {
        String str = this.f9985v;
        return str == null ? "" : str;
    }

    public String g() {
        String str = this.f9986w;
        return str == null ? "" : str;
    }

    public String h() {
        String str = this.f9980q;
        return str == null ? "" : str;
    }

    public boolean i() {
        int i16 = this.f9972i;
        if (i16 != 199 && i16 != 199 && i16 != 143) {
            return false;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_video_info_error_repair, true) && !TextUtils.isEmpty(this.C) && !TextUtils.isEmpty(this.f9961a) && this.f9961a.contains("sns_table")) {
            if (w6.l(this.C) <= 0) {
                return false;
            }
            if (this.f9969f > 0 && w6.l(this.C) < this.f9969f) {
                return false;
            }
        }
        return true;
    }

    public boolean j() {
        int i16 = this.f9972i;
        return i16 == 121 || i16 == 122 || i16 == 120 || i16 == 123;
    }

    public boolean k() {
        int i16 = this.f9972i;
        return i16 == 140 || i16 == 141 || i16 == 142 || i16 == 144;
    }

    public void l(g73.a aVar) {
        if (aVar != null) {
            this.K = aVar.f236580a;
            this.V = true;
            this.L = aVar.a();
            this.f9966c0 = true;
        }
    }

    public void m(long j16) {
        this.f9977n = j16;
    }

    public void n(String str) {
        this.f9981r = str;
        this.f9964b0 = true;
    }

    public void o(String str) {
        this.S = str;
        this.Y = true;
    }

    public void p(int i16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.VideoInfo", "to:%d info:%s ", Integer.valueOf(i16), toString());
        this.f9972i = i16;
    }

    public void q(String str, int i16, String str2, String str3, String str4, String str5, String str6) {
        if (this.E == null) {
            this.E = new u26();
        }
        u26 u26Var = this.E;
        u26Var.f411253h = str2;
        u26Var.f411250e = i16;
        u26Var.f411249d = str;
        u26Var.f411251f = str3;
        u26Var.f411252g = str4;
        u26Var.f411255m = str5;
        u26Var.f411256n = str6;
    }

    public String toString() {
        return "VideoInfo{fileName='" + this.f9961a + "', clientId='" + this.f9963b + "', msgSvrId=" + this.f9965c + ", netOffset=" + this.f9967d + ", fileNowSize=" + this.f9968e + ", totalLen=" + this.f9969f + ", thumbNetOffset=" + this.f9970g + ", thumbLen=" + this.f9971h + ", status=" + this.f9972i + ", createTime=" + this.f9973j + ", lastModifyTime=" + this.f9974k + ", priorityTime=" + this.f9975l + ", videoLength=" + this.f9976m + ", msgLocalId=" + this.f9977n + ", netTimes=" + this.f9978o + ", cameraType=" + this.f9979p + ", user='" + this.f9980q + "', human='" + this.f9982s + "', msgTalker=" + this.f9981r + ", isExport=" + this.f9983t + ", isUseCdn=" + this.f9984u + ", importPath='" + this.f9985v + "', recvXml='" + this.f9986w + "', videoFuncFlag=" + this.f9987x + ", massSendId=" + this.f9988y + ", massSendList='" + this.f9989z + "', videoMD5='" + this.A + "', streamVideoProto=" + this.E + ", statextstr='" + this.F + "', downloadScene=" + this.G + ", mmSightExtInfo=" + this.H + ", preloadSize=" + this.I + ", videoFormat=" + this.f9960J + ", flag=" + this.U + ", mediaId=" + this.O + ", videoFlag=" + this.B + ", videoPath=" + this.C + ", cdnId=" + this.D + ", forwardMsgLocalId=" + this.K + ", forwardMsgTalker=" + this.L + ", extCommonInfoXml= null}";
    }
}
