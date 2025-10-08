package rn0;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes7.dex */
public class a extends h {
    public int A;
    public String B;
    public String C;
    public un4.v N;
    public boolean O;

    /* renamed from: b */
    public boolean f347162b;

    /* renamed from: c */
    public String f347163c;

    /* renamed from: d */
    public int f347164d;

    /* renamed from: e */
    public boolean f347165e;

    /* renamed from: f */
    public String f347166f;

    /* renamed from: g */
    public String f347167g;

    /* renamed from: h */
    public String f347168h;

    /* renamed from: i */
    public String f347169i;

    /* renamed from: j */
    public String f347170j;

    /* renamed from: k */
    public String f347171k;

    /* renamed from: l */
    public int f347172l;

    /* renamed from: m */
    public int f347173m;

    /* renamed from: q */
    public boolean f347177q;

    /* renamed from: t */
    public String f347180t;

    /* renamed from: u */
    public String f347181u;

    /* renamed from: w */
    public boolean f347183w;

    /* renamed from: x */
    public String f347184x;

    /* renamed from: y */
    public boolean f347185y;

    /* renamed from: z */
    public int f347186z;

    /* renamed from: n */
    public int f347174n = 0;

    /* renamed from: o */
    public int f347175o = 0;

    /* renamed from: p */
    public int f347176p = 0;

    /* renamed from: r */
    public int f347178r = 0;

    /* renamed from: s */
    public int f347179s = 0;

    /* renamed from: v */
    public int f347182v = 0;
    public int D = 0;
    public String E = "";
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";

    /* renamed from: J */
    public String f347161J = "";
    public boolean K = false;
    public int L = -1;
    public int M = 0;
    public String P = "";

    @Override // rn0.h
    public h a() {
        a aVar = new a();
        aVar.f347162b = this.f347162b;
        aVar.f347163c = this.f347163c;
        aVar.f347164d = this.f347164d;
        aVar.f347165e = this.f347165e;
        aVar.f347166f = this.f347166f;
        aVar.f347167g = this.f347167g;
        aVar.f347168h = this.f347168h;
        aVar.f347169i = this.f347169i;
        aVar.f347170j = this.f347170j;
        aVar.f347172l = this.f347172l;
        aVar.f347173m = this.f347173m;
        aVar.f347174n = this.f347174n;
        aVar.f347181u = this.f347181u;
        aVar.f347182v = this.f347182v;
        aVar.A = this.A;
        aVar.f347186z = this.f347186z;
        aVar.B = this.B;
        aVar.C = this.C;
        aVar.D = this.D;
        aVar.E = this.E;
        aVar.G = this.G;
        aVar.H = this.H;
        aVar.I = this.I;
        aVar.f347161J = this.f347161J;
        aVar.f347175o = this.f347175o;
        aVar.f347176p = this.f347176p;
        aVar.f347177q = this.f347177q;
        aVar.f347178r = this.f347178r;
        aVar.f347179s = this.f347179s;
        aVar.K = this.K;
        aVar.f347184x = this.f347184x;
        aVar.L = this.L;
        aVar.N = this.N;
        aVar.P = this.P;
        aVar.O = this.O;
        aVar.M = this.M;
        return aVar;
    }

    @Override // rn0.h
    public void b(dm.l lVar, q qVar) {
        if (qVar.f347435i == 48 && x8.K0(this.I) && !x8.K0(this.E)) {
            lVar.field_appType = 213;
            lVar.field_fullpath = this.E;
            lVar.field_filemd5 = this.F;
            lVar.field_fileType = CdnLogic.kMediaTypeAppVideo;
            lVar.field_totalLen = (int) w6.l(r4);
            lVar.field_needStorage = true;
            lVar.field_isStreamMedia = false;
            lVar.field_force_aeskeycdn = false;
            lVar.field_trysafecdn = true;
            lVar.field_bzScene = 2;
        }
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<weappinfo>");
        if (!x8.K0(qVar.f347426f2)) {
            sb6.append("<pagepath>" + q.g(qVar.f347426f2) + "</pagepath>");
        }
        sb6.append("<username>" + x8.p(qVar.f347430g2) + "</username>");
        sb6.append("<appid>" + x8.p(qVar.f347434h2) + "</appid>");
        if (qVar.f347498x2 != 0) {
            sb6.append("<version>" + qVar.f347498x2 + "</version>");
        }
        if (qVar.f347438i2 != 0) {
            sb6.append("<type>" + qVar.f347438i2 + "</type>");
        }
        if (!x8.K0(qVar.f347502y2)) {
            sb6.append("<weappiconurl>" + q.g(qVar.f347502y2) + "</weappiconurl>");
        }
        if (!x8.K0(this.f347184x)) {
            sb6.append("<weapppagethumbrawurl>" + q.g(this.f347184x) + "</weapppagethumbrawurl>");
        }
        if (!x8.K0(qVar.f347446k2)) {
            sb6.append("<shareId>" + q.g(qVar.f347446k2) + "</shareId>");
        }
        int i18 = qVar.f347494w2;
        if (i18 == 1 || i18 == 2) {
            sb6.append("<pkginfo>");
            sb6.append("<type>");
            sb6.append(qVar.f347494w2);
            sb6.append("</type>");
            sb6.append("<md5>");
            sb6.append(qVar.f347442j2);
            sb6.append("</md5>");
            sb6.append("</pkginfo>");
        }
        if (!x8.K0(qVar.f347450l2)) {
            sb6.append("<sharekey>" + q.g(qVar.f347450l2) + "</sharekey>");
        }
        if (!x8.K0(this.f347181u)) {
            sb6.append("<messageextradata>");
            sb6.append(q.g(this.f347181u));
            sb6.append("</messageextradata>");
        }
        if (this.f347162b) {
            sb6.append("<wadynamicpageinfo>");
            sb6.append("<shouldUseDynamicPage>1</shouldUseDynamicPage>");
            sb6.append("<cacheKey>");
            sb6.append(q.g(this.f347163c));
            sb6.append("</cacheKey>");
            sb6.append("</wadynamicpageinfo>");
        }
        if (this.f347165e || this.O) {
            sb6.append("<waupdatablemsginfov3>");
            if (this.f347165e) {
                sb6.append("<shoulduseupdatablemsg>1</shoulduseupdatablemsg>");
            } else {
                sb6.append("<shoulduseupdatablemsg>0</shoulduseupdatablemsg>");
            }
            if (this.O) {
                sb6.append("<shouldusechattoolmsg>1</shouldusechattoolmsg>");
            } else {
                sb6.append("<shouldusechattoolmsg>0</shouldusechattoolmsg>");
            }
            sb6.append("<updatablemsgperiod>");
            sb6.append(this.f347172l);
            sb6.append("</updatablemsgperiod>");
            sb6.append("<updatablemsgstate>");
            sb6.append(this.f347173m);
            sb6.append("</updatablemsgstate>");
            sb6.append("<updatablemsgcontent>");
            sb6.append(q.g(this.f347166f));
            sb6.append("</updatablemsgcontent>");
            sb6.append("<updatablemsgcontentcolor>");
            sb6.append(q.g(this.f347167g));
            sb6.append("</updatablemsgcontentcolor>");
            sb6.append("<subscribeentrycontent>");
            sb6.append(q.g(this.f347168h));
            sb6.append("</subscribeentrycontent>");
            sb6.append("<subscribeentrybuttonwording>");
            sb6.append(q.g(this.f347169i));
            sb6.append("</subscribeentrybuttonwording>");
            sb6.append("<subscribeconfirmedcontent>");
            sb6.append(q.g(this.f347170j));
            sb6.append("</subscribeconfirmedcontent>");
            sb6.append("<expiredsubscribewording>");
            sb6.append(q.g(this.f347171k));
            sb6.append("</expiredsubscribewording>");
            sb6.append("<updatablemsgtype>");
            sb6.append(this.f347174n);
            sb6.append("</updatablemsgtype>");
            sb6.append("</waupdatablemsginfov3>");
        }
        sb6.append("<appservicetype>" + this.f347164d + "</appservicetype>");
        if (qVar.f347462o2 != 0) {
            sb6.append("<disableforward>" + qVar.f347462o2 + "</disableforward>");
        }
        sb6.append("<secflagforsinglepagemode>" + qVar.f347474r2 + "</secflagforsinglepagemode>");
        if (qVar.r(true)) {
            sb6.append("<nativeappinfo>");
            sb6.append("<type>" + qVar.f347454m2 + "</type>");
            sb6.append("<appnamemultilanguagekey>" + q.g(qVar.f347458n2) + "</appnamemultilanguagekey>");
            sb6.append("<sourcename>" + q.g(qVar.f347466p2) + "</sourcename>");
            sb6.append("<sourceiconurl>" + q.g(qVar.f347470q2) + "</sourceiconurl>");
            sb6.append("</nativeappinfo>");
        }
        sb6.append("<videopageinfo>");
        StringBuilder sb7 = new StringBuilder("<thumbwidth>");
        if (i16 == 0) {
            i16 = this.f347186z;
        }
        sb7.append(i16);
        sb7.append("</thumbwidth>");
        sb6.append(sb7.toString());
        StringBuilder sb8 = new StringBuilder("<thumbheight>");
        if (i17 == 0) {
            i17 = this.A;
        }
        sb8.append(i17);
        sb8.append("</thumbheight>");
        sb6.append(sb8.toString());
        if (!x8.K0(this.B)) {
            sb6.append("<videosource>" + q.g(this.B) + "</videosource>");
        }
        if (!x8.K0(this.C)) {
            sb6.append("<appthumburl>" + q.g(this.C) + "</appthumburl>");
        }
        sb6.append("<fromopensdk>" + this.D + "</fromopensdk>");
        sb6.append("</videopageinfo>");
        if (!x8.K0(this.G) || !x8.K0(this.E)) {
            sb6.append("<screenvideoinfo>");
            sb6.append("<videobuttontext>");
            sb6.append(q.g(this.H));
            sb6.append("</videobuttontext>");
            if (gVar != null && !x8.K0(gVar.field_fileUrl)) {
                w6.h(this.E);
                this.G = gVar.field_fileUrl;
                this.F = gVar.field_filemd5;
                this.I = gVar.field_thumbUrl;
            }
            if (x8.K0(this.G)) {
                sb6.append("<videotemplocalpath>");
                sb6.append(q.g(this.E));
                sb6.append("</videotemplocalpath>");
            }
            sb6.append("<videomd5>");
            sb6.append(q.g(this.F));
            sb6.append("</videomd5>");
            sb6.append("<videoremoteurl>");
            sb6.append(q.g(this.G));
            sb6.append("</videoremoteurl>");
            sb6.append("<videothumburl>");
            sb6.append(q.g(this.I));
            sb6.append("</videothumburl>");
            sb6.append("<videoplaydesc>");
            sb6.append(q.g(this.f347161J));
            sb6.append("</videoplaydesc>");
            sb6.append("</screenvideoinfo>");
        }
        if (this.f347175o != 0) {
            sb6.append("<tradingguaranteeflag>");
            sb6.append(this.f347175o);
            sb6.append("</tradingguaranteeflag>");
        }
        if (this.f347176p != 0) {
            sb6.append("<showRelievedBuyFlag>");
            sb6.append(this.f347176p);
            sb6.append("</showRelievedBuyFlag>");
        }
        if (this.f347177q) {
            sb6.append("<hasRelievedBuyPlugin>1</hasRelievedBuyPlugin>");
        }
        if (this.f347178r != 0) {
            sb6.append("<showFlagshipFlag>");
            sb6.append(this.f347178r);
            sb6.append("</showFlagshipFlag>");
        }
        if (this.f347179s != 0) {
            sb6.append("<showFinancialLicenseFlag>");
            sb6.append(this.f347179s);
            sb6.append("</showFinancialLicenseFlag>");
        }
        if (this.f347182v != 0) {
            sb6.append("<subType>");
            sb6.append(this.f347182v);
            sb6.append("</subType>");
        }
        if (this.L >= 0) {
            sb6.append("<wxaTradeCommentScore>");
            sb6.append(this.L);
            sb6.append("</wxaTradeCommentScore>");
        }
        if (this.M > 0) {
            sb6.append("<launchscene>");
            sb6.append(this.M);
            sb6.append("</launchscene>");
        }
        if (!TextUtils.isEmpty(this.f347180t)) {
            sb6.append("<todoactivityid>");
            sb6.append(q.g(this.f347180t));
            sb6.append("</todoactivityid>");
        }
        sb6.append("</weappinfo>");
        if (this.K) {
            sb6.append("<roomtoolsflag>1</roomtoolsflag>");
        }
        if (this.f347183w) {
            sb6.append("<isprivatemessage>1</isprivatemessage>");
        }
        un4.v vVar = this.N;
        if (vVar != null) {
            sb6.append(vVar.toXml(true));
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f347162b = x8.O((String) map.get(".msg.appmsg.weappinfo.wadynamicpageinfo.shouldUseDynamicPage"), 0) == 1;
        this.f347163c = (String) map.get(".msg.appmsg.weappinfo.wadynamicpageinfo.cacheKey");
        this.f347164d = x8.O((String) map.get(".msg.appmsg.weappinfo.appservicetype"), this.f347164d);
        this.f347181u = (String) map.get(".msg.appmsg.weappinfo.messageextradata");
        this.f347182v = x8.O((String) map.get(".msg.appmsg.weappinfo.subType"), this.f347182v);
        this.f347165e = x8.O((String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.shoulduseupdatablemsg"), 0) == 1;
        this.O = x8.O((String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.shouldusechattoolmsg"), 0) == 1;
        this.f347166f = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.updatablemsgcontent");
        this.f347167g = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.updatablemsgcontentcolor");
        this.f347168h = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.subscribeentrycontent");
        this.f347169i = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.subscribeentrybuttonwording");
        this.f347170j = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.subscribeconfirmedcontent");
        this.f347171k = (String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.expiredsubscribewording");
        this.f347173m = x8.O((String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.updatablemsgstate"), 1);
        this.f347172l = (int) x8.U((String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.updatablemsgperiod"), 10L);
        this.f347174n = x8.O((String) map.get(".msg.appmsg.weappinfo.waupdatablemsginfov3.updatablemsgtype"), 0);
        this.f347186z = x8.O((String) map.get(".msg.appmsg.weappinfo.videopageinfo.thumbwidth"), 0);
        this.A = x8.O((String) map.get(".msg.appmsg.weappinfo.videopageinfo.thumbheight"), 0);
        this.B = (String) map.get(".msg.appmsg.weappinfo.videopageinfo.videosource");
        this.C = (String) map.get(".msg.appmsg.weappinfo.videopageinfo.appthumburl");
        this.D = x8.O((String) map.get(".msg.appmsg.weappinfo.videopageinfo.fromopensdk"), 0);
        this.E = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videotemplocalpath");
        this.F = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videomd5");
        this.G = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videoremoteurl");
        this.H = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videobuttontext");
        this.I = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videothumburl");
        this.f347161J = (String) map.get(".msg.appmsg.weappinfo.screenvideoinfo.videoplaydesc");
        this.f347175o = x8.O((String) map.get(".msg.appmsg.weappinfo.tradingguaranteeflag"), 0);
        this.f347176p = x8.O((String) map.get(".msg.appmsg.weappinfo.showRelievedBuyFlag"), 0);
        this.f347177q = x8.O((String) map.get(".msg.appmsg.weappinfo.hasRelievedBuyPlugin"), 0) == 1;
        this.f347178r = x8.O((String) map.get(".msg.appmsg.weappinfo.showFlagshipFlag"), 0);
        this.f347179s = x8.O((String) map.get(".msg.appmsg.weappinfo.showFinancialLicenseFlag"), 0);
        this.L = x8.O((String) map.get(".msg.appmsg.weappinfo.wxaTradeCommentScore"), -1);
        this.f347180t = (String) map.get(".msg.appmsg.weappinfo.todoactivityid");
        this.K = x8.O((String) map.get(".msg.appmsg.roomtoolsflag"), 0) == 1;
        this.f347183w = x8.O((String) map.get(".msg.appmsg.weappinfo.isprivatemessage"), 0) == 1;
        this.f347184x = (String) map.get(".msg.appmsg.weappinfo.weapppagethumbrawurl");
        String str = (String) map.get(".msg.appmsg.wxaInfo.appId");
        this.M = x8.O((String) map.get(".msg.appmsg.weappinfo.launchscene"), 0);
        if (x8.K0(str)) {
            return;
        }
        un4.v vVar = new un4.v();
        this.N = vVar;
        vVar.r(str);
        this.N.w((String) map.get(".msg.appmsg.wxaInfo.nickname"));
        this.N.u((String) map.get(".msg.appmsg.wxaInfo.iconUrl"));
        this.N.s((String) map.get(".msg.appmsg.wxaInfo.enterPath"));
        this.N.t((String) map.get(".msg.appmsg.wxaInfo.forwardSceneNote"));
        this.N.x(x8.O((String) map.get(".msg.appmsg.wxaInfo.showSourceView"), 0));
        this.N.y(x8.O((String) map.get(".msg.appmsg.wxaInfo.versionType"), 0));
    }

    @Override // rn0.h
    public void e(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (qVar == null || qVar.f347435i != 48) {
            return;
        }
        String str2 = qVar.f347434h2;
        if (gVar == null || x8.K0(str2) || x8.K0(gVar.field_fileUrl) || x8.K0(gVar.field_thumbUrl)) {
            return;
        }
        try {
            String str3 = "https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/minigame/video/index.html?url=%s&cover=%s&appid=%s&extWording=%s&btnWording=%s&shareTitle=%s";
            Object[] objArr = new Object[6];
            objArr[0] = eo.r0.b(gVar.field_fileUrl, ProtocolPackage.ServerEncoding);
            objArr[1] = eo.r0.b(gVar.field_thumbUrl, ProtocolPackage.ServerEncoding);
            objArr[2] = eo.r0.b(str2, ProtocolPackage.ServerEncoding);
            objArr[3] = !x8.K0(qVar.f347427g) ? eo.r0.b(qVar.f347427g, ProtocolPackage.ServerEncoding) : "";
            objArr[4] = !x8.K0(this.H) ? eo.r0.b(this.H, ProtocolPackage.ServerEncoding) : "";
            objArr[5] = x8.K0(qVar.f347423f) ? "" : eo.r0.b(qVar.f347423f, ProtocolPackage.ServerEncoding);
            String str4 = String.format(str3, objArr);
            m2.j("MicroMsg.AppContentAppBrandPiece", "hy: formatted url is %s", str4);
            qVar.f347439j = str4;
            String str5 = gVar.field_thumbUrl;
            qVar.f347499y = str5;
            qVar.L = str5;
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.AppContentAppBrandPiece", e16, "hy: not support utf-8!", new Object[0]);
        }
    }
}
