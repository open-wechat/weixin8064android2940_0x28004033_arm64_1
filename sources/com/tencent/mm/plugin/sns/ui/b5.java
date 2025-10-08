package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.util.Map;
import wq4.m52;
import wq4.om2;
import wq4.sv5;
import wq4.ux6;

/* loaded from: classes4.dex */
public class b5 extends n1 {
    public String A;
    public String A0;
    public String B;
    public int B0;
    public boolean C;
    public int C0;
    public boolean D;
    public int D0;
    public WXMediaMessage E;
    public String E0;
    public String F;
    public sv5 F0;
    public String G;
    public String H;
    public String I;

    /* renamed from: J */
    public String f158083J;
    public String K;
    public int L;
    public tv0.w M;
    public tv0.w N;
    public int O;
    public String P;
    public String Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public String V;
    public int W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: a0 */
    public String f158084a0;

    /* renamed from: b0 */
    public boolean f158085b0;

    /* renamed from: c0 */
    public int f158086c0;

    /* renamed from: d0 */
    public String f158087d0;

    /* renamed from: e0 */
    public String f158088e0;

    /* renamed from: f0 */
    public String f158089f0;

    /* renamed from: g */
    public String f158090g;

    /* renamed from: g0 */
    public String f158091g0;

    /* renamed from: h */
    public String f158092h;

    /* renamed from: h0 */
    public String f158093h0;

    /* renamed from: i */
    public String f158094i;

    /* renamed from: i0 */
    public ux6 f158095i0;

    /* renamed from: j */
    public byte[] f158096j;

    /* renamed from: j0 */
    public tv0.k f158097j0;

    /* renamed from: k */
    public boolean f158098k;

    /* renamed from: k0 */
    public tv0.n f158099k0;

    /* renamed from: l */
    public Bitmap f158100l;

    /* renamed from: l0 */
    public tv0.e f158101l0;

    /* renamed from: m */
    public String f158102m;

    /* renamed from: m0 */
    public tv0.j f158103m0;

    /* renamed from: n */
    public String f158104n;

    /* renamed from: n0 */
    public tv0.v f158105n0;

    /* renamed from: o */
    public int f158106o;

    /* renamed from: o0 */
    public tv0.h f158107o0;

    /* renamed from: p */
    public int f158108p;

    /* renamed from: p0 */
    public tv0.f f158109p0;

    /* renamed from: q */
    public String f158110q;

    /* renamed from: q0 */
    public tv0.i f158111q0;

    /* renamed from: r */
    public View f158112r;

    /* renamed from: r0 */
    public tv0.p f158113r0;

    /* renamed from: s */
    public CdnImageView f158114s;

    /* renamed from: s0 */
    public tv0.l f158115s0;

    /* renamed from: t */
    public TextView f158116t;

    /* renamed from: t0 */
    public tv0.m f158117t0;

    /* renamed from: u */
    public TextView f158118u;

    /* renamed from: u0 */
    public tv0.g f158119u0;

    /* renamed from: v */
    public boolean f158120v;

    /* renamed from: v0 */
    public String f158121v0;

    /* renamed from: w */
    public boolean f158122w;

    /* renamed from: w0 */
    public int f158123w0;

    /* renamed from: x */
    public boolean f158124x;

    /* renamed from: x0 */
    public String f158125x0;

    /* renamed from: y */
    public boolean f158126y;

    /* renamed from: y0 */
    public int f158127y0;

    /* renamed from: z */
    public boolean f158128z;

    /* renamed from: z0 */
    public String f158129z0;

    public b5(MMActivity mMActivity) {
        super(mMActivity);
        this.f158090g = "";
        this.f158092h = "";
        this.f158094i = "";
        this.f158096j = null;
        this.f158098k = false;
        this.f158100l = null;
        this.f158112r = null;
        this.f158114s = null;
        this.f158116t = null;
        this.f158118u = null;
        this.f158120v = false;
        this.f158122w = false;
        this.f158124x = false;
        this.f158126y = false;
        this.f158128z = false;
        this.C = false;
        this.D = false;
        this.E = null;
        this.F = "";
        this.L = 0;
        this.M = null;
        this.N = null;
        this.O = 0;
        this.P = "";
        this.Q = "";
        this.Y = "";
        this.Z = "";
        this.f158084a0 = "";
        this.f158085b0 = false;
        this.f158086c0 = 0;
        this.f158087d0 = "";
        this.f158088e0 = "";
        this.f158089f0 = "";
        this.f158091g0 = "";
        this.f158093h0 = "";
        this.f158095i0 = null;
        this.D0 = 1;
        this.E0 = "";
        this.F0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:312:0x00ce  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View b() {
        /*
            Method dump skipped, instructions count: 2319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.b5.b():android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0719  */
    @Override // com.tencent.mm.plugin.sns.ui.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(int r31, int r32, nn5.i r33, java.lang.String r34, java.util.List r35, wq4.i24 r36, java.util.LinkedList r37, int r38, boolean r39, java.util.List r40, com.tencent.mm.pointers.PInt r41, java.lang.String r42, int r43, int r44) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.b5.c(int, int, nn5.i, java.lang.String, java.util.List, wq4.i24, java.util.LinkedList, int, boolean, java.util.List, com.tencent.mm.pointers.PInt, java.lang.String, int, int):boolean");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public boolean e() {
        SnsMethodCalculate.markStartTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        super.e();
        Bitmap bitmap = this.f158100l;
        if (bitmap != null && !bitmap.isRecycled() && this.f158098k) {
            this.f158100l.recycle();
        }
        SnsMethodCalculate.markEndTimeMs("handleronDestroy", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean f() {
        SnsMethodCalculate.markStartTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("enableNext", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public void g(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("hanlerOnSave", "com.tencent.mm.plugin.sns.ui.LinkWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean h() {
        SnsMethodCalculate.markStartTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("beforeCommit", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n1, com.tencent.mm.plugin.sns.ui.z4
    public void i(Bundle bundle) {
        Map mapC;
        Map mapC2;
        Map mapC3;
        Map mapC4;
        Map mapC5;
        Map mapC6;
        Map mapC7;
        Map mapC8;
        Map mapC9;
        Map mapC10;
        Map mapC11;
        Map mapC12;
        WXMediaMessage wXMediaMessage;
        WXMediaMessage.IMediaObject iMediaObject;
        SnsMethodCalculate.markStartTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        super.i(bundle);
        MMActivity mMActivity = this.f159994d;
        this.M = tv0.w.f(mMActivity.getIntent());
        this.O = mMActivity.getIntent().getIntExtra("Ksnsupload_type", 0);
        this.f158086c0 = mMActivity.getIntent().getIntExtra("KSnsStreamVideoTotalTime", 0);
        String stringExtra = mMActivity.getIntent().getStringExtra("KSnsStreamVideoWroding");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f158087d0 = stringExtra;
        String stringExtra2 = mMActivity.getIntent().getStringExtra("KSnsStreamVideoWebUrl");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f158088e0 = stringExtra2;
        String stringExtra3 = mMActivity.getIntent().getStringExtra("KSnsStreamVideoAduxInfo");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f158089f0 = stringExtra3;
        String stringExtra4 = mMActivity.getIntent().getStringExtra("KSnsStreamVideoPublishId");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f158091g0 = stringExtra4;
        mMActivity.getIntent().getIntExtra("Ksnsupload_width", -1);
        mMActivity.getIntent().getIntExtra("Ksnsupload_height", -1);
        this.f158108p = mMActivity.getIntent().getIntExtra("Ksnsupload_source", 0);
        String stringExtra5 = mMActivity.getIntent().getStringExtra("key_snsad_statextstr");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.f158110q = stringExtra5;
        String stringExtra6 = mMActivity.getIntent().getStringExtra("Ksnsupload_link");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        this.f158090g = stringExtra6;
        String stringExtra7 = mMActivity.getIntent().getStringExtra("Ksnsupload_title");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        this.f158092h = stringExtra7;
        String stringExtra8 = mMActivity.getIntent().getStringExtra("Ksnsupload_imgurl");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        this.f158094i = stringExtra8;
        this.f158096j = mMActivity.getIntent().getByteArrayExtra("Ksnsupload_imgbuf");
        String stringExtra9 = mMActivity.getIntent().getStringExtra("KsnsUpload_imgPath");
        if (this.f158096j == null && !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra9)) {
            this.f158096j = com.tencent.mm.vfs.w6.O(stringExtra9, 0, -1);
        }
        if (this.f158096j == null && (wXMediaMessage = this.E) != null && (iMediaObject = wXMediaMessage.mediaObject) != null && (iMediaObject instanceof WXImageObject)) {
            this.f158096j = ((WXImageObject) iMediaObject).imageData;
        }
        this.f158120v = mMActivity.getIntent().getBooleanExtra("ksnsis_video", false);
        this.f158122w = mMActivity.getIntent().getBooleanExtra("ksnsis_music", false);
        this.f158124x = mMActivity.getIntent().getBooleanExtra("ksnsis_appbrand", false);
        this.f158126y = mMActivity.getIntent().getBooleanExtra("ksnsis_liteapp", false);
        this.f158128z = mMActivity.getIntent().getBooleanExtra("ksnsis_gamesharecard", false);
        String stringExtra10 = mMActivity.getIntent().getStringExtra("src_username");
        if (stringExtra10 == null) {
            stringExtra10 = "";
        }
        this.f158102m = stringExtra10;
        String stringExtra11 = mMActivity.getIntent().getStringExtra("src_displayname");
        if (stringExtra11 == null) {
            stringExtra11 = "";
        }
        this.f158104n = stringExtra11;
        this.f158106o = mMActivity.getIntent().getIntExtra("public_brand_contact_type", 0);
        String stringExtra12 = mMActivity.getIntent().getStringExtra("Ksnsupload_appid");
        if (stringExtra12 == null) {
            stringExtra12 = "";
        }
        this.A = stringExtra12;
        String stringExtra13 = mMActivity.getIntent().getStringExtra("Ksnsupload_appname");
        if (stringExtra13 == null) {
            stringExtra13 = "";
        }
        this.B = stringExtra13;
        this.C = mMActivity.getIntent().getBooleanExtra("KThrid_app", false);
        this.D = mMActivity.getIntent().getBooleanExtra("KSnsAction", false);
        String stringExtra14 = mMActivity.getIntent().getStringExtra("ShareUrlOriginal");
        if (stringExtra14 == null) {
            stringExtra14 = "";
        }
        this.G = stringExtra14;
        String stringExtra15 = mMActivity.getIntent().getStringExtra("ShareUrlOpen");
        if (stringExtra15 == null) {
            stringExtra15 = "";
        }
        this.H = stringExtra15;
        String stringExtra16 = mMActivity.getIntent().getStringExtra("JsAppId");
        if (stringExtra16 == null) {
            stringExtra16 = "";
        }
        this.I = stringExtra16;
        String stringExtra17 = mMActivity.getIntent().getStringExtra("KPublisherId");
        if (stringExtra17 == null) {
            stringExtra17 = "";
        }
        this.f158083J = stringExtra17;
        String stringExtra18 = mMActivity.getIntent().getStringExtra("reportSessionId");
        if (stringExtra18 == null) {
            stringExtra18 = "";
        }
        this.K = stringExtra18;
        this.L = mMActivity.getIntent().getIntExtra("Ksnsupload_contentattribute", 0);
        this.f158093h0 = mMActivity.getIntent().getStringExtra("fav_note_xml");
        String stringExtra19 = mMActivity.getIntent().getStringExtra("KsnsUpload_BrandUsername");
        if (stringExtra19 == null) {
            stringExtra19 = "";
        }
        this.P = stringExtra19;
        String stringExtra20 = mMActivity.getIntent().getStringExtra("KsnsUpload_BrandPath");
        if (stringExtra20 == null) {
            stringExtra20 = "";
        }
        this.Q = stringExtra20;
        this.R = mMActivity.getIntent().getIntExtra("KsnsUpload_BrandVersion", 0);
        this.S = mMActivity.getIntent().getIntExtra("KsnsUpload_BrandVersionType", 0);
        String stringExtra21 = mMActivity.getIntent().getStringExtra("KsnsUpload_BrandShareActionId");
        if (stringExtra21 == null) {
            stringExtra21 = "";
        }
        this.T = stringExtra21;
        this.U = mMActivity.getIntent().getBooleanExtra("KsnsUpload_isGame", false);
        String stringExtra22 = mMActivity.getIntent().getStringExtra("KsnsUpload_MessageExtraData");
        if (stringExtra22 == null) {
            stringExtra22 = "";
        }
        this.V = stringExtra22;
        this.W = mMActivity.getIntent().getIntExtra("KsnsUpload_SubType", 0);
        String stringExtra23 = mMActivity.getIntent().getStringExtra("KsnsUpload_PreloadResouces");
        if (stringExtra23 == null) {
            stringExtra23 = "";
        }
        this.X = stringExtra23;
        this.f158128z = mMActivity.getIntent().getBooleanExtra("ksnsis_gamesharecard", false);
        String stringExtra24 = mMActivity.getIntent().getStringExtra("ksnsUpload_gameShareLiteGameInfo");
        if (stringExtra24 == null) {
            stringExtra24 = "";
        }
        this.f158121v0 = stringExtra24;
        this.f158123w0 = mMActivity.getIntent().getIntExtra("ksnsUpload_gameShareAppBrandPriority", -1);
        String stringExtra25 = mMActivity.getIntent().getStringExtra("ksnsUpload_gameShareLiteAppBizData");
        if (stringExtra25 == null) {
            stringExtra25 = "";
        }
        this.f158125x0 = stringExtra25;
        this.f158127y0 = mMActivity.getIntent().getIntExtra("ksnsUpload_gameShareLiteAppPriority", 0);
        String stringExtra26 = mMActivity.getIntent().getStringExtra("ksnsUpload_gameShareData");
        if (stringExtra26 == null) {
            stringExtra26 = "";
        }
        this.f158129z0 = stringExtra26;
        String stringExtra27 = mMActivity.getIntent().getStringExtra("ksnsUpload_gameShareId");
        if (stringExtra27 == null) {
            stringExtra27 = "";
        }
        this.A0 = stringExtra27;
        this.B0 = mMActivity.getIntent().getIntExtra("ksnsUpload_gameShareIsVideo", 0);
        this.C0 = mMActivity.getIntent().getIntExtra("ksnsUpload_gameShareDuration", 0);
        Intent intent = mMActivity.getIntent();
        SnsMethodCalculate.markStartTimeMs("initEcsInfo", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        byte[] bArrD = com.tencent.mm.sdk.platformtools.c2.d(intent, "sns_ecs_info");
        if (bArrD == null || bArrD.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LinkWidget", "initEcsInfo invalid ecs info", null);
            SnsMethodCalculate.markEndTimeMs("initEcsInfo", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        } else {
            try {
                sv5 sv5Var = new sv5();
                sv5Var.parseFrom(bArrD);
                this.F0 = sv5Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LinkWidget", e16, "initSnsMediaEcsInfoByIntent", new Object[0]);
            }
            SnsMethodCalculate.markEndTimeMs("initEcsInfo", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        }
        if (this.f158126y || this.f158128z) {
            String stringExtra28 = mMActivity.getIntent().getStringExtra("KsnsUpload_LiteAppId");
            if (stringExtra28 == null) {
                stringExtra28 = "";
            }
            this.Y = stringExtra28;
            String stringExtra29 = mMActivity.getIntent().getStringExtra("KsnsUpload_LiteAppPath");
            if (stringExtra29 == null) {
                stringExtra29 = "";
            }
            this.Z = stringExtra29;
            String stringExtra30 = mMActivity.getIntent().getStringExtra("KsnsUpload_LiteAppQuery");
            if (stringExtra30 == null) {
                stringExtra30 = "";
            }
            this.f158084a0 = stringExtra30;
            this.f158085b0 = mMActivity.getIntent().getBooleanExtra("KsnsUpload_LiteAppTransparent", false);
        }
        Bundle bundleExtra = mMActivity.getIntent().getBundleExtra("Ksnsupload_timeline");
        if (bundleExtra != null) {
            this.E = new SendMessageToWX.Req(bundleExtra).message;
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f158092h)) {
                this.f158092h = this.E.title;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.F)) {
                this.F = this.E.description;
            }
            if (com.tencent.mm.sdk.platformtools.x8.M0(this.f158096j)) {
                this.f158096j = this.E.thumbData;
            }
        }
        byte[] byteArrayExtra = mMActivity.getIntent().getByteArrayExtra("KWebSearchInfo");
        if (byteArrayExtra != null) {
            ux6 ux6Var = new ux6();
            this.f158095i0 = ux6Var;
            try {
                ux6Var.parseFrom(byteArrayExtra);
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LinkWidget", e17, "parse web search info failed", new Object[0]);
                this.f158095i0 = null;
            }
        }
        String stringExtra31 = mMActivity.getIntent().getStringExtra("KSnsStrId");
        String stringExtra32 = mMActivity.getIntent().getStringExtra("KSnsLocalId");
        if (stringExtra32 == null) {
            stringExtra32 = "";
        }
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(stringExtra32);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra31)) {
            this.N = tv0.w.d(706);
            System.currentTimeMillis();
            tv0.w wVar = this.N;
            int i16 = wVar.f367142e;
            if (snsInfoJ1 != null) {
                snsInfoJ1.isAd();
                wVar.getClass();
                snsInfoJ1.getUxinfo();
            }
            com.tencent.mm.plugin.sns.statistics.r0.f155246b.a(this.N);
        }
        if (mMActivity.getIntent().getBooleanExtra("SendAppMessageWrapper_TokenValid", true)) {
            this.D0 = 1;
        } else {
            this.D0 = 0;
        }
        String stringExtra33 = mMActivity.getIntent().getStringExtra("SendAppMessageWrapper_PkgName");
        if (stringExtra33 == null) {
            stringExtra33 = "";
        }
        this.E0 = stringExtra33;
        String stringExtra34 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_object_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra34) && (mapC12 = com.tencent.mm.sdk.platformtools.da.c(stringExtra34, "finderFeed", null)) != null) {
            tv0.k kVar = new tv0.k();
            this.f158097j0 = kVar;
            kVar.f367127a = pp2.h4.k("", mapC12);
        }
        String stringExtra35 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_topic_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra35) && (mapC11 = com.tencent.mm.sdk.platformtools.da.c(stringExtra35, "finderTopic", null)) != null) {
            tv0.n nVar = new tv0.n();
            this.f158099k0 = nVar;
            nVar.f367130a = pp2.h4.p("", mapC11);
        }
        String stringExtra36 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_activity_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra36) && (mapC10 = com.tencent.mm.sdk.platformtools.da.c(stringExtra36, "finderTopic", null)) != null) {
            tv0.e eVar = new tv0.e();
            this.f158101l0 = eVar;
            eVar.f367120a = pp2.h4.p("", mapC10);
        }
        String stringExtra37 = mMActivity.getIntent().getStringExtra("Ksnsupload_ting_album_share_object_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra37) && (mapC9 = com.tencent.mm.sdk.platformtools.da.c(stringExtra37, "tingCategoryItem", null)) != null) {
            tv0.v vVar = new tv0.v();
            this.f158105n0 = vVar;
            vVar.f367136a = ((pa0.m4) ((vj.k9) bv4.n0.c(vj.k9.class))).Ia("", mapC9);
        }
        String stringExtra38 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_music_topic_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra38) && (mapC8 = com.tencent.mm.sdk.platformtools.da.c(stringExtra38, "finderTopic", null)) != null) {
            tv0.j jVar = new tv0.j();
            this.f158103m0 = jVar;
            jVar.f367126b = pp2.h4.p("", mapC8);
        }
        String stringExtra39 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_template_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra39) && (mapC7 = com.tencent.mm.sdk.platformtools.da.c(stringExtra39, "finderTopic", null)) != null) {
            tv0.m mVar = new tv0.m();
            this.f158117t0 = mVar;
            mVar.f367129a = pp2.h4.p("", mapC7);
        }
        String stringExtra40 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_album_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra40) && (mapC6 = com.tencent.mm.sdk.platformtools.da.c(stringExtra40, "finderColumn", null)) != null) {
            tv0.f fVar = new tv0.f();
            this.f158109p0 = fVar;
            fVar.f367121a = pp2.h4.l("", mapC6);
        }
        String stringExtra41 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_live_theme_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra41) && (mapC5 = com.tencent.mm.sdk.platformtools.da.c(stringExtra41, "finderThemeLiveStream", null)) != null) {
            tv0.i iVar = new tv0.i();
            this.f158111q0 = iVar;
            SnsMethodCalculate.markStartTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            m52 m52VarS = pp2.h4.s("", mapC5);
            SnsMethodCalculate.markStartTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            iVar.f367124a = m52VarS;
            SnsMethodCalculate.markEndTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            SnsMethodCalculate.markEndTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
        }
        String stringExtra42 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_live_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra42) && (mapC4 = com.tencent.mm.sdk.platformtools.da.c(stringExtra42, "finderLive", null)) != null) {
            tv0.h hVar = new tv0.h();
            this.f158107o0 = hVar;
            hVar.d("", mapC4);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(mMActivity.getIntent().getStringExtra("ksnsupload_mega_video_object_xml")) && (mapC3 = com.tencent.mm.sdk.platformtools.da.c(stringExtra34, "finderMegaVideo", null)) != null) {
            tv0.p pVar = new tv0.p();
            this.f158113r0 = pVar;
            pVar.f367132a = pp2.h4.t("", mapC3);
        }
        String stringExtra43 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_poi_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra43) && (mapC2 = com.tencent.mm.sdk.platformtools.da.c(stringExtra43, "finder", null)) != null) {
            tv0.l lVar = new tv0.l();
            this.f158115s0 = lVar;
            lVar.f367128a = pp2.h4.n(".finder.detail", mapC2);
        }
        String stringExtra44 = mMActivity.getIntent().getStringExtra("ksnsupload_finder_collection_xml");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra44) && (mapC = com.tencent.mm.sdk.platformtools.da.c(stringExtra44, "finder", null)) != null) {
            tv0.g gVar = new tv0.g();
            this.f158119u0 = gVar;
            SnsMethodCalculate.markStartTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            om2 om2VarO = pp2.h4.o("", mapC);
            SnsMethodCalculate.markStartTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            gVar.f367122a = om2VarO;
            SnsMethodCalculate.markEndTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            SnsMethodCalculate.markEndTimeMs("parseContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
        }
        SnsMethodCalculate.markEndTimeMs("handlerOnCreate", "com.tencent.mm.plugin.sns.ui.LinkWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("needAutoDraft", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        return true;
    }

    public void o(com.tencent.mm.plugin.sns.model.h8 h8Var) {
        SnsMethodCalculate.markStartTimeMs("subCommit", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("subCommit", "com.tencent.mm.plugin.sns.ui.LinkWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.z4
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.LinkWidget");
        return false;
    }
}
