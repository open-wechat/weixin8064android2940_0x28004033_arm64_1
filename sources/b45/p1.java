package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class p1 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public boolean f12243d = false;

    /* renamed from: e, reason: collision with root package name */
    public dm.g f12244e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f12245f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f12246g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f12247h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f12248i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f12249m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12250n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12251o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f12252p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f12253q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f12254r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f12255s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f12256t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f12257u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f12258v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f12259w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ MsgRetransmitUI f12260x;

    public p1(MsgRetransmitUI msgRetransmitUI, String str, String str2, String str3, String str4, int i16, int i17, int i18, String str5, String str6, String str7, String str8, String str9, int i19, aw0.t2 t2Var) {
        this.f12260x = msgRetransmitUI;
        this.f12246g = str;
        this.f12247h = str2;
        this.f12248i = str3;
        this.f12249m = str4;
        this.f12250n = i16;
        this.f12251o = i17;
        this.f12252p = i18;
        this.f12253q = str5;
        this.f12254r = str6;
        this.f12255s = str7;
        this.f12256t = str8;
        this.f12257u = str9;
        this.f12258v = i19;
        this.f12259w = t2Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        String strA;
        dm.g gVar2;
        if (gVar == null) {
            return 0;
        }
        boolean z17 = gVar.field_exist_whencheck;
        MsgRetransmitUI msgRetransmitUI = this.f12260x;
        if (!z17) {
            if (!this.f12243d) {
                int i17 = MsgRetransmitUI.B1;
                msgRetransmitUI.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new l1(msgRetransmitUI), "MicroMsg.MsgRetransmitUI");
                msgRetransmitUI.finish();
                msgRetransmitUI.f197597t = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "not support second!! dealDownloadVideo", null);
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "origin video not support second!! dealDownloadVideo, go ahead normal video", null);
            if (this.f12244e == null || x8.K0(this.f12245f)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgRetransmitUI", "temp result is null, some thing wrong in process", null);
            } else {
                com.tencent.mm.modelimage.n2 n2VarJ = com.tencent.mm.modelimage.n2.j();
                n2VarJ.f66998o = this.f12245f;
                n2VarJ.f66999p = 0;
                n2VarJ.f67000q = this.f12244e;
                n2VarJ.f67001r = new o1(this);
                n2VarJ.f216438i = 4;
                n2VarJ.a().a();
            }
            msgRetransmitUI.finish();
            return 0;
        }
        boolean z18 = this.f12243d;
        String str2 = this.f12247h;
        String str3 = this.f12246g;
        gVar.field_fileId = z18 ? str3 : str2;
        String str4 = this.f12248i;
        String str5 = this.f12249m;
        gVar.field_aesKey = z18 ? str4 : str5;
        int i18 = this.f12250n;
        gVar.field_thumbimgLength = i18;
        int i19 = this.f12251o;
        int i26 = this.f12252p;
        gVar.field_fileLength = z18 ? i19 : i26;
        String str6 = this.f12253q;
        gVar.field_toUser = str6;
        String str7 = this.f12254r;
        gVar.field_filemd5 = z18 ? str7 : this.f12255s;
        gVar.field_mp4identifymd5 = this.f12256t;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "support second!! sceneResult: %s", gVar);
        if (this.f12243d) {
            strA = this.f12245f + oa.b.ORIGIN;
        } else {
            rj.l lVar = aw0.u2.f10015c;
            strA = aw0.a3.a(str6);
            this.f12245f = strA;
        }
        String str8 = strA;
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, str8, true);
        String strLb2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, msgRetransmitUI.f197582h, false);
        if (!this.f12243d) {
            com.tencent.mm.vfs.w6.c(strLb2, strLb);
        }
        String str9 = ((((((("<msg><videomsg aeskey=\"" + str5 + "\" cdnthumbaeskey=\"" + str5 + "\" cdnvideourl=\"" + str2 + "\" ") + "cdnthumburl=\"" + str2 + "\" ") + "length=\"" + i26 + "\" ") + "cdnrawvideourl=\"" + str3 + "\" ") + "cdnrawvideoaeskey=\"" + str4 + "\" ") + "originsourcemd5=\"" + this.f12257u + "\" ") + "rawlength=\"" + i19 + "\" ") + "cdnthumblength=\"" + i18 + "\"/></msg>";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgRetransmitUI", "cdn callback new build cdnInfo:%s", str9);
        boolean z19 = this.f12243d;
        aw0.t2 t2Var = this.f12259w;
        if (z19) {
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str10 = this.f12245f;
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(str10);
            if (t2VarG == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgRetransmitUI", "compress video info is null, pls check process", null);
                msgRetransmitUI.finish();
                return 0;
            }
            t2VarG.o(str8);
            aw0.b3.q(str8, null, this.f12258v, this.f12253q, null, 0, "", 43, null, "", null, null, null, true, t2VarG.f9977n, null, "");
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.m2.ya().A(t2VarG);
        } else {
            aw0.b3.r(str8, this.f12258v, this.f12253q, str9, 43, new g73.a(t2Var.f9977n, t2Var.f9981r), t2Var.Q, t2Var.R, this.f12252p);
        }
        if (!aw0.b3.s() || x8.K0(str3) || this.f12243d) {
            gVar2 = gVar;
        } else {
            dm.l lVar2 = new dm.l();
            lVar2.f214947d = "task_MsgRetransmitUI_3";
            lVar2.f214949f = this;
            lVar2.field_mediaId = hu0.x1.b("checkExist", System.currentTimeMillis(), str6, "" + msgRetransmitUI.f197581g);
            lVar2.field_fileId = str3;
            lVar2.field_aesKey = str4;
            lVar2.field_filemd5 = str7;
            lVar2.field_fileType = 4;
            lVar2.field_talker = str6;
            lVar2.field_priority = 2;
            lVar2.field_svr_signature = "";
            lVar2.field_onlycheckexist = true;
            lVar2.field_trysafecdn = true;
            t2Var.getClass();
            boolean zFa = ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar2);
            this.f12243d = zFa;
            gVar2 = gVar;
            this.f12244e = gVar2;
            if (zFa) {
                return 0;
            }
        }
        com.tencent.mm.modelimage.n2 n2VarJ2 = com.tencent.mm.modelimage.n2.j();
        n2VarJ2.f66998o = this.f12245f;
        boolean z26 = this.f12243d;
        n2VarJ2.f67002s = z26 ? gVar2 : null;
        n2VarJ2.f66999p = 0;
        if (z26) {
            gVar2 = this.f12244e;
        }
        n2VarJ2.f67000q = gVar2;
        n2VarJ2.f67001r = new n1(this);
        n2VarJ2.f216438i = 4;
        n2VarJ2.a().a();
        msgRetransmitUI.finish();
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
