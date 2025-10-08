package mt3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class b0 {
    public final String H;

    /* renamed from: b, reason: collision with root package name */
    public final int f306614b;

    /* renamed from: c, reason: collision with root package name */
    public final SnsObject f306615c;

    /* renamed from: d, reason: collision with root package name */
    public final View f306616d;

    /* renamed from: e, reason: collision with root package name */
    public final View f306617e;

    /* renamed from: i, reason: collision with root package name */
    public int f306621i;

    /* renamed from: j, reason: collision with root package name */
    public final View f306622j;

    /* renamed from: k, reason: collision with root package name */
    public final int f306623k;

    /* renamed from: l, reason: collision with root package name */
    public int f306624l;

    /* renamed from: m, reason: collision with root package name */
    public final String f306625m;

    /* renamed from: n, reason: collision with root package name */
    public final long f306626n;

    /* renamed from: o, reason: collision with root package name */
    public final ADXml f306627o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f306613a = false;

    /* renamed from: f, reason: collision with root package name */
    public int f306618f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f306619g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f306620h = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f306628p = -10086;

    /* renamed from: q, reason: collision with root package name */
    public int f306629q = -10086;

    /* renamed from: r, reason: collision with root package name */
    public int f306630r = -10086;

    /* renamed from: s, reason: collision with root package name */
    public long f306631s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f306632t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f306633u = -10086;

    /* renamed from: v, reason: collision with root package name */
    public long f306634v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f306635w = -10086;

    /* renamed from: x, reason: collision with root package name */
    public long f306636x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f306637y = 0;

    /* renamed from: z, reason: collision with root package name */
    public long f306638z = 0;
    public int A = 0;
    public int B = -1;
    public int C = -1;
    public int D = 0;
    public int E = 0;
    public boolean F = false;
    public int G = 0;
    public boolean I = false;

    public b0(ADInfo aDInfo, String str, long j16, View view, int i16, View view2, int i17, int i18, SnsObject snsObject, int i19, ADXml aDXml) {
        this.f306614b = 0;
        this.f306623k = 0;
        String str2 = "";
        this.f306625m = "";
        this.f306626n = 0L;
        this.H = "";
        this.f306614b = i19;
        this.f306616d = view;
        this.f306615c = snsObject;
        this.f306627o = aDXml;
        if (aDInfo != null) {
            boolean z16 = x8.f182599a;
        }
        if (aDInfo != null) {
            String str3 = aDInfo.uxInfo;
            boolean z17 = x8.f182599a;
            if (str3 != null) {
                str2 = str3;
            }
        }
        this.f306625m = str2;
        this.H = str;
        this.f306626n = j16;
        this.f306621i = i16;
        this.f306622j = view2;
        this.f306623k = i17;
        if (view != null) {
            this.f306617e = view.findViewById(R.id.f39612qh);
        }
        c();
    }

    public void a(boolean z16) {
        boolean z17;
        boolean z18;
        boolean z19;
        SnsMethodCalculate.markStartTimeMs("calc", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        View view = this.f306616d;
        if (view != null) {
            c();
            boolean z26 = this.F;
            int i16 = this.f306619g;
            if (z26 || i16 <= 0) {
                SnsMethodCalculate.markEndTimeMs("calc", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                return;
            }
            boolean z27 = true;
            this.f306613a = true;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i17 = (iArr[1] - this.f306624l) - this.f306623k;
            int i18 = this.f306619g;
            int i19 = i17 + i18;
            if (i17 < 0 || i19 < 0 || i19 > this.f306621i) {
                this.G = 0;
            } else {
                this.G = 1;
            }
            if (this.f306628p == -10086 && this.f306629q == -10086) {
                this.f306628p = i17;
                this.f306629q = i19;
            }
            this.f306630r = i17;
            int i26 = this.f306620h;
            if (i17 < 0) {
                int i27 = i18 - i19;
                if (i19 < i26 || this.f306633u != -10086) {
                    z18 = true;
                } else {
                    this.f306633u = i17;
                    this.f306634v = System.currentTimeMillis();
                    z18 = false;
                }
                if (i27 >= this.f306620h && this.f306635w == -10086 && z18 && this.f306634v > 0) {
                    this.f306635w = i17;
                    this.f306636x = System.currentTimeMillis();
                }
                SnsMethodCalculate.markStartTimeMs("calcHalfVisibleState", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                int i28 = this.f306620h;
                if (i19 >= i28) {
                    this.I = true;
                    z19 = false;
                } else {
                    z19 = true;
                }
                if (i27 >= i28 && z19) {
                    this.I = false;
                }
                SnsMethodCalculate.markEndTimeMs("calcHalfVisibleState", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            }
            int i29 = this.f306621i;
            if (i19 > i29) {
                int i36 = i19 - i29;
                int i37 = this.f306619g - i36;
                if (i37 < this.f306620h || this.f306633u != -10086) {
                    z17 = true;
                } else {
                    this.f306633u = i17;
                    this.f306634v = System.currentTimeMillis();
                    z17 = false;
                }
                if (i36 >= this.f306620h && this.f306635w == -10086 && z17 && this.f306634v > 0) {
                    this.f306635w = i17;
                    this.f306636x = System.currentTimeMillis();
                }
                SnsMethodCalculate.markStartTimeMs("calcHalfVisibleState", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                int i38 = this.f306620h;
                if (i37 >= i38) {
                    this.I = true;
                    z27 = false;
                }
                if (i36 >= i38 && z27) {
                    this.I = false;
                }
                SnsMethodCalculate.markEndTimeMs("calcHalfVisibleState", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
            }
            if (i17 < 0 || i19 > this.f306621i) {
                if (this.f306638z == 0 && this.f306637y != 0) {
                    this.f306638z = System.currentTimeMillis();
                }
            } else if (this.f306637y == 0) {
                this.f306637y = System.currentTimeMillis();
            }
            if (i17 < 0) {
                int i39 = -i17;
                int i46 = this.B;
                if (i46 == -1 || i46 > i39) {
                    this.B = i39;
                }
            } else {
                this.B = 0;
            }
            int i47 = this.f306621i;
            if (i19 > i47) {
                int i48 = i19 - i47;
                int i49 = this.C;
                if (i49 == -1 || i49 > i48) {
                    this.C = i48;
                }
            } else {
                this.C = 0;
            }
            int i56 = this.f306619g;
            if (i17 < 0) {
                i56 += i17;
            }
            if (i19 > i47) {
                i56 -= i19 - i47;
            }
            int i57 = this.A;
            if (i57 == -1 || i57 < i56) {
                this.A = i56;
            }
        }
        SnsMethodCalculate.markEndTimeMs("calc", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.c3 b() {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt3.b0.b():wq4.c3");
    }

    public final void c() {
        View view;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
        if (this.f306619g == 0 && (view = this.f306616d) != null) {
            this.f306619g = view.getHeight();
            View view2 = this.f306617e;
            if (view2 != null && view2.getVisibility() == 0) {
                this.f306618f = view2.getHeight();
            }
            if (this.f306619g == 0) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
                return;
            }
            this.f306624l = 0;
            View view3 = this.f306622j;
            if (view3 != null) {
                this.f306624l = view3.getHeight();
            }
            int i16 = this.f306619g - this.f306618f;
            this.f306619g = i16;
            this.f306620h = i16 / 2;
            int i17 = this.f306621i - this.f306624l;
            int i18 = this.f306623k;
            this.f306621i = i17 - i18;
            m2.j("MicroMsg.AdViewStatic", "viewHeight " + this.f306619g + " SCREEN_HEIGHT: " + this.f306621i + " abottom: " + this.f306624l + " stHeight: " + i18 + " commentViewHeight:" + this.f306618f, null);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.model.AdViewStatic");
    }
}
