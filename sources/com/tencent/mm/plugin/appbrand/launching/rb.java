package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public final class rb extends db implements p8 {
    public static final r8[] L = {r8.CMD_UPDATE_VERSION};
    public final String D;
    public boolean F;
    public final h21.m4 G;
    public final AppBrandLaunchFromNotifyReferrer H;
    public final String I;

    /* renamed from: J */
    public final int f80247J;
    public final boolean K;

    /* renamed from: h */
    public final String f80248h;

    /* renamed from: i */
    public String f80249i;

    /* renamed from: m */
    public String f80250m;

    /* renamed from: n */
    public boolean f80251n;

    /* renamed from: o */
    public boolean f80252o;

    /* renamed from: p */
    public h21.b5 f80253p;

    /* renamed from: q */
    public final int f80254q;

    /* renamed from: r */
    public final int f80255r;

    /* renamed from: s */
    public final int f80256s;

    /* renamed from: t */
    public final String f80257t;

    /* renamed from: u */
    public final AppBrandStatObject f80258u;

    /* renamed from: v */
    public final AppBrandLaunchReferrer f80259v;

    /* renamed from: w */
    public final com.tencent.luggage.sdk.launching.p f80260w;

    /* renamed from: x */
    public final AppBrandRuntimeReloadReportBundle f80261x;

    /* renamed from: y */
    public boolean f80262y;

    /* renamed from: z */
    public Boolean f80263z = null;
    public boolean A = false;
    public boolean B = false;
    public r8 C = r8.NONE;
    public int E = -1;

    public rb(String str, String str2, int i16, int i17, int i18, String str3, AppBrandStatObject appBrandStatObject, AppBrandLaunchReferrer appBrandLaunchReferrer, String str4, AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer, String str5, int i19, h21.m4 m4Var, com.tencent.luggage.sdk.launching.p pVar, AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle, boolean z16) {
        this.G = null;
        this.f80249i = str;
        this.f80250m = str2;
        this.f80254q = i16;
        this.f80255r = i17;
        this.f80256s = i18;
        this.f80257t = str3;
        this.f80258u = appBrandStatObject;
        this.f80259v = appBrandLaunchReferrer;
        this.D = str4;
        this.H = appBrandLaunchFromNotifyReferrer;
        this.I = str5;
        this.f80247J = i19;
        this.f80260w = pVar;
        this.f80261x = appBrandRuntimeReloadReportBundle;
        this.K = z16;
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f80248h = "MicroMsg.AppBrand.PrepareStepGetWxaAttrs[" + str2 + "]";
        } else {
            this.f80248h = "MicroMsg.AppBrand.PrepareStepGetWxaAttrs[" + str + "]";
        }
        this.G = m4Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long a() {
        return this.f79681d;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long b() {
        return this.f79682e;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public long c() {
        return this.f79683f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:328|330|(1:332)(8:333|(1:338)(1:337)|339|(1:344)(1:343)|345|(1:443)(3:347|(1:349)|(0)(2:352|(5:362|(1:364)|365|(1:367)(1:368)|(1:370)(2:371|(2:374|(4:379|(1:387)(1:386)|388|(4:392|(3:394|(1:396)|397)(4:398|(1:403)(1:402)|(2:405|(1:407)(2:408|431))(4:409|(1:415)(1:414)|416|(3:418|(1:424)(1:423)|(1:426)(2:427|431))(2:428|(2:430|431)(1:432)))|(2:435|(1:437))(2:438|(1:442)))|433|(0)(0))(2:433|(0)(0)))(1:378))))(1:360)))|444|(22:454|651|455|(4:457|(1:459)(1:460)|461|(3:469|(3:471|(2:475|482)|483)(2:476|(2:478|(1:480)(2:481|482))(1:483))|(2:488|489))(0))|492|(4:494|(1:496)|497|(1:502)(1:503))|504|(2:509|(6:511|(1:516)(1:515)|517|(4:519|(1:521)(1:522)|523|(1:526))|527|(1:529)(1:530))(1:531))(1:508)|532|(3:534|(1:536)(1:537)|538)(2:539|(1:541))|542|(2:544|(1:549)(1:548))|550|(2:552|553)(3:594|(0)(0)|598)|599|(1:604)(1:603)|605|(6:608|(1:614)(1:613)|615|(1:617)|(1:622)|(1:624))|625|(2:627|(1:629))(2:630|(1:632))|633|(3:642|(1:644)(1:645)|(1:655)(2:649|650))(4:637|(1:639)(1:640)|641|653))(2:452|453))|361|444|(0)|454|651|455|(0)|492|(0)|504|(3:506|509|(0)(0))(0)|532|(0)(0)|542|(0)|550|(0)(0)|599|(2:601|604)(0)|605|(2:608|(6:610|614|615|(0)|(2:619|622)|(0))(0))|625|(0)(0)|633|(1:635)|642|(0)(0)|(2:647|655)(1:654)) */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0370, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0371, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r26.f80248h, "getAttrs, check LaunchFallbackMinVersion for username:%s, appId:%s, get npe:%s", r26.f80249i, r26.f80250m, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:435:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x030e A[Catch: NullPointerException -> 0x0370, TryCatch #0 {NullPointerException -> 0x0370, blocks: (B:455:0x0306, B:457:0x030e, B:459:0x0312, B:461:0x0317, B:485:0x035d, B:488:0x036a, B:489:0x036f, B:464:0x031c, B:466:0x0328, B:469:0x0335, B:471:0x0339, B:476:0x0342, B:478:0x0346, B:480:0x034a, B:481:0x0352), top: B:651:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x078b  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() {
        /*
            Method dump skipped, instructions count: 2012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.rb.call():java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db, com.tencent.mm.plugin.appbrand.launching.z6
    public boolean d() {
        return this.f79684g && com.tencent.luggage.sdk.launching.p.PRE_RENDER != this.f80260w;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return this.f80248h;
    }

    public final h21.b5 i() {
        return !com.tencent.mm.sdk.platformtools.x8.K0(this.f80249i) ? com.tencent.mm.plugin.appbrand.app.h9.Pa().G1(this.f80249i, new String[0]) : com.tencent.mm.plugin.appbrand.app.h9.Pa().v1(this.f80250m, new String[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.p8
    public String name() {
        return "PrepareStepGetWxaAttrs";
    }
}
