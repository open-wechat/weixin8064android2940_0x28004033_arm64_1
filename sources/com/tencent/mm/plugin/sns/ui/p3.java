package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class p3 extends LinearLayout implements r4, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final b4 f160162d;

    /* renamed from: e, reason: collision with root package name */
    public Context f160163e;

    /* renamed from: f, reason: collision with root package name */
    public SnsInfo f160164f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f160165g;

    /* renamed from: h, reason: collision with root package name */
    public a4 f160166h;

    /* renamed from: i, reason: collision with root package name */
    public int f160167i;

    /* renamed from: m, reason: collision with root package name */
    public String f160168m;

    /* renamed from: n, reason: collision with root package name */
    public int f160169n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f160170o;

    /* renamed from: p, reason: collision with root package name */
    public String f160171p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f160172q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f160173r;

    /* renamed from: s, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f160174s;

    /* renamed from: t, reason: collision with root package name */
    public final Runnable f160175t;

    public p3(Context context, int i16, boolean z16) {
        super(context);
        this.f160162d = new b4(this);
        this.f160164f = null;
        this.f160165g = false;
        this.f160167i = 0;
        this.f160168m = "";
        this.f160170o = false;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f160171p = "";
        this.f160172q = true;
        this.f160173r = false;
        this.f160174s = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f160175t = new r3(this);
        this.f160167i = i16;
        this.f160170o = z16;
        e(context);
    }

    public static /* synthetic */ SnsInfo c(p3 p3Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        SnsInfo snsInfo = p3Var.f160164f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        return snsInfo;
    }

    public static /* synthetic */ a4 d(p3 p3Var) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        a4 a4Var = p3Var.f160166h;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        return a4Var;
    }

    private int getLayoutInflateId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutInflateId", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_GALLERY_FOOTER_V3_INT_SYNC, 0);
        if (iR == 1) {
            SnsMethodCalculate.markEndTimeMs("getLayoutInflateId", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return R.layout.cru;
        }
        if (iR == 2) {
            SnsMethodCalculate.markEndTimeMs("getLayoutInflateId", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return R.layout.ddj;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_gallery_footer_v3, true)) {
            SnsMethodCalculate.markEndTimeMs("getLayoutInflateId", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return R.layout.ddj;
        }
        SnsMethodCalculate.markEndTimeMs("getLayoutInflateId", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        return R.layout.cru;
    }

    @Override // com.tencent.mm.plugin.sns.ui.r4
    public void a(final tz3.x0 x0Var) {
        SnsMethodCalculate.markStartTimeMs("getFooterH", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160162d.f158076n.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.p3$$a
            @Override // java.lang.Runnable
            public final void run() {
                p3 p3Var = this.f160176d;
                p3Var.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$getFooterH$0", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
                com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(p3Var.f160163e);
                int[] iArr = new int[2];
                b4 b4Var = p3Var.f160162d;
                if (b4Var.f158081s.getVisibility() == 0) {
                    b4Var.f158075m.getLocationOnScreen(iArr);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "dec tv location: x: %d, y: %d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                } else {
                    b4Var.f158064b.getLocationOnScreen(iArr);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "stateLL location: x: %d, y: %d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                }
                ((tz3.q) x0Var).a((pgVarA.f196355b - iArr[1]) - com.tencent.mm.ui.nk.c(p3Var.getContext()));
                SnsMethodCalculate.markEndTimeMs("lambda$getFooterH$0", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            }
        });
        SnsMethodCalculate.markEndTimeMs("getFooterH", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    @Override // com.tencent.mm.plugin.sns.ui.r4
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onFooterIdChange", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        setFooter(str);
        SnsMethodCalculate.markEndTimeMs("onFooterIdChange", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void e(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160163e = context;
        if (this.f160167i == -1) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return;
        }
        this.f160171p = nt0.w1.s();
        View viewInflate = LayoutInflater.from(context).inflate(getLayoutInflateId(), (ViewGroup) this, true);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.nh_);
        b4 b4Var = this.f160162d;
        b4Var.f158064b = linearLayout;
        b4Var.f158076n = (LinearLayout) viewInflate.findViewById(R.id.p1m);
        b4Var.f158067e = (LinearLayout) viewInflate.findViewById(R.id.i1v);
        b4Var.f158068f = (WeImageView) viewInflate.findViewById(R.id.haj);
        b4Var.f158073k = (TextView) viewInflate.findViewById(R.id.gx5);
        b4Var.f158067e.setOnTouchListener(new s3(this, context));
        ((WeImageView) viewInflate.findViewById(R.id.n7z)).setIconColor(context.getResources().getColor(R.color.f35393an));
        b4Var.f158071i = (LinearLayout) viewInflate.findViewById(R.id.c7h);
        b4Var.f158070h = (WeImageView) viewInflate.findViewById(R.id.hai);
        b4Var.f158070h.setIconColor(context.getResources().getColor(R.color.f35393an));
        b4Var.f158074l = (TextView) viewInflate.findViewById(R.id.f41684gx1);
        b4Var.f158071i.setOnTouchListener(new t3(this, context));
        b4Var.f158072j = (LinearLayout) viewInflate.findViewById(R.id.chc);
        b4Var.f158065c = (TextView) viewInflate.findViewById(R.id.mnb);
        b4Var.f158066d = (LinearLayout) viewInflate.findViewById(R.id.mnd);
        b4Var.f158075m = (TextView) viewInflate.findViewById(R.id.n7v);
        b4Var.f158081s = (LinearLayout) viewInflate.findViewById(R.id.hcs);
        b4Var.f158077o = (ImageView) viewInflate.findViewById(R.id.a_r);
        b4Var.f158078p = (WeImageView) viewInflate.findViewById(R.id.f42105io3);
        b4Var.f158078p.setIconColor(context.getResources().getColor(R.color.f35393an));
        b4Var.f158079q = (ImageView) viewInflate.findViewById(R.id.dhf);
        b4Var.f158080r = (LinearLayout) viewInflate.findViewById(R.id.cs6);
        b4Var.f158082t = (TextView) viewInflate.findViewById(R.id.csd);
        int i16 = this.f160167i;
        if (i16 == 2) {
            b4Var.f158076n.setVisibility(8);
            b4Var.f158080r.setVisibility(8);
            b4Var.f158066d.setVisibility(0);
        } else if (i16 == 3) {
            b4Var.f158076n.setVisibility(8);
            b4Var.f158066d.setVisibility(8);
            b4Var.f158080r.setVisibility(0);
        } else {
            b4Var.f158076n.setVisibility(0);
            b4Var.f158066d.setVisibility(8);
            b4Var.f158080r.setVisibility(8);
        }
        b4Var.f158067e.setOnClickListener(new u3(this));
        b4Var.f158071i.setOnClickListener(new v3(this, context));
        b4Var.f158072j.setOnTouchListener(new w3(this, context));
        b4Var.f158072j.setOnClickListener(new x3(this, context));
        b4Var.f158065c.setOnClickListener(new y3(this));
        b4Var.f158082t.setOnClickListener(new z3(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.p3.f():void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        if (n1Var.getType() == 213 || n1Var.getType() == 682) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "onSceneEnd, errType:%d, errCode:%d, scene:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(n1Var.getType()));
            rg0.j1.i();
            rg0.j1.n().f345592b.s(213, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.i1.CTRL_INDEX, this);
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f160174s;
            Runnable runnable = this.f160175t;
            q3Var.removeCallbacks(runnable);
            q3Var.post(runnable);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void setCallBack(a4 a4Var) {
        SnsMethodCalculate.markStartTimeMs("setCallBack", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160166h = a4Var;
        SnsMethodCalculate.markEndTimeMs("setCallBack", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void setFooter(String str) {
        SnsMethodCalculate.markStartTimeMs("setFooter", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "setFooter:" + str, null);
        this.f160168m = str;
        f();
        SnsMethodCalculate.markEndTimeMs("setFooter", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void setIsFromStarList(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsFromStarList", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160173r = z16;
        SnsMethodCalculate.markEndTimeMs("setIsFromStarList", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void setSnsSource(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsSource", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160169n = i16;
        SnsMethodCalculate.markEndTimeMs("setSnsSource", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    public void setType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setType", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        this.f160167i = i16;
        e(this.f160163e);
        SnsMethodCalculate.markEndTimeMs("setType", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
        int i17 = this.f160167i;
        if (i17 == 2 || i17 == 3) {
            super.setVisibility(i16);
            this.f160172q = i16 != 8;
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return;
        }
        SnsInfo snsInfo = this.f160164f;
        if (snsInfo != null && !pw3.d1.f331405a.j(snsInfo)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "setVisibility: non bidir friend", null);
            SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryFooterNew", "setVisibility: %s", Integer.valueOf(i16));
        b4 b4Var = this.f160162d;
        if (i16 == 8) {
            b4Var.f158064b.setVisibility(8);
            this.f160172q = false;
        } else if (i16 == 0) {
            b4Var.f158064b.setVisibility(0);
            this.f160172q = true;
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew");
    }
}
