package ss3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import mx3.z0;
import rd5.t0;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public int f358759a;

    /* renamed from: b, reason: collision with root package name */
    public int f358760b;

    /* renamed from: c, reason: collision with root package name */
    public int f358761c;

    /* renamed from: d, reason: collision with root package name */
    public int f358762d;

    /* renamed from: e, reason: collision with root package name */
    public int f358763e;

    /* renamed from: f, reason: collision with root package name */
    public int f358764f;

    /* renamed from: g, reason: collision with root package name */
    public int f358765g;

    /* renamed from: h, reason: collision with root package name */
    public int f358766h;

    /* renamed from: i, reason: collision with root package name */
    public int f358767i;

    /* renamed from: j, reason: collision with root package name */
    public int f358768j;

    /* renamed from: k, reason: collision with root package name */
    public int f358769k;

    /* renamed from: l, reason: collision with root package name */
    public int f358770l;

    public d a(List list, String str) {
        int i16;
        int i17;
        int i18;
        int i19;
        SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder");
        if (list == null || list.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder");
            return this;
        }
        this.f358763e = list.size();
        try {
            Iterator it = list.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                a2 a2Var = (a2) it.next();
                if (a2Var != null) {
                    int iL = a2Var.l();
                    if (a2Var.m() != null) {
                        i17 = a2Var.m().D;
                        i16 = a2Var.m().E;
                    } else {
                        i16 = -1;
                        i17 = 0;
                    }
                    int i26 = 1;
                    if (i16 == 0) {
                        this.f358769k++;
                    }
                    if (!z0.s(iL)) {
                        this.f358764f++;
                        if (i16 == 0) {
                            this.f358770l++;
                        }
                    }
                    boolean z17 = z16;
                    if (iL == 41 || iL == 44 || iL == 45) {
                        this.f358759a++;
                        if (i16 == 0) {
                            this.f358765g++;
                        }
                        if (i17 > 0) {
                            int i27 = g.f358784a;
                            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            SnsMethodCalculate.markStartTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            if (i17 < 20480) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            } else if (i17 < 51200) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 2;
                            } else if (i17 < 102400) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 3;
                            } else if (i17 < 204800) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 4;
                            } else if (i17 < 512000) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 5;
                            } else if (i17 < 1048576) {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 6;
                            } else {
                                SnsMethodCalculate.markEndTimeMs("getImageFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i26 = 7;
                            }
                            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            g.a(1675L, i26);
                        } else {
                            g.a(1675L, 19L);
                            z16 = true;
                        }
                    } else if (iL == 61) {
                        this.f358760b++;
                        if (i16 == 0) {
                            this.f358766h++;
                        }
                        if (i17 > 0) {
                            int i28 = g.f358784a;
                            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            SnsMethodCalculate.markStartTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            if (i17 < 1048576) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 8;
                            } else if (i17 < 2097152) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 9;
                            } else if (i17 < 3145728) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 10;
                            } else if (i17 < 4194304) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 11;
                            } else if (i17 < 5242880) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 12;
                            } else if (i17 < 10485760) {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 13;
                            } else {
                                SnsMethodCalculate.markEndTimeMs("getSightVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i19 = 14;
                            }
                            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            g.a(1675L, i19);
                        } else {
                            g.a(1675L, 20L);
                        }
                    } else if (iL == 62) {
                        this.f358761c++;
                        if (i16 == 0) {
                            this.f358767i++;
                        }
                        if (i17 > 0) {
                            int i29 = g.f358784a;
                            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            SnsMethodCalculate.markStartTimeMs("getStreamVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            if (i17 < 3145728) {
                                SnsMethodCalculate.markEndTimeMs("getStreamVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i18 = 15;
                            } else if (i17 < 5242880) {
                                SnsMethodCalculate.markEndTimeMs("getStreamVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i18 = 16;
                            } else if (i17 < 10485760) {
                                SnsMethodCalculate.markEndTimeMs("getStreamVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i18 = 17;
                            } else {
                                SnsMethodCalculate.markEndTimeMs("getStreamVideoFileSizeRange", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                                i18 = 18;
                            }
                            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper");
                            g.a(1675L, i18);
                        } else {
                            g.a(1675L, 21L);
                        }
                    } else if (iL == 142) {
                        this.f358762d++;
                        if (i16 == 0) {
                            this.f358768j++;
                        }
                    }
                    z16 = z17;
                }
            }
            SnsMethodCalculate.markStartTimeMs("reportComponentListAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifReporter");
            ((t0) t0.f344539d).p(new or3.b(list));
            SnsMethodCalculate.markEndTimeMs("reportComponentListAvif", "com.tencent.mm.plugin.sns.ad.helper.avif.AdAvifReporter");
        } catch (Throwable th6) {
            m2.e("AdLandingPageStaticHelper.ComponentStaticBuilder", "build exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$ComponentStaticBuilder");
        return this;
    }
}
