package lr3;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bv3.t0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatButton;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes4.dex */
public abstract class j {

    /* renamed from: a */
    public final Context f299348a;

    /* renamed from: b */
    public MMRoundCornerImageView f299349b;

    /* renamed from: c */
    public AdAppCompatTextView f299350c;

    /* renamed from: d */
    public RoundProgressBtn f299351d;

    /* renamed from: e */
    public WeImageView f299352e;

    /* renamed from: f */
    public AdAppCompatButton f299353f;

    /* renamed from: g */
    public AdAppCompatTextView f299354g;

    /* renamed from: h */
    public AdAppCompatTextView f299355h;

    /* renamed from: i */
    public AdAppCompatTextView f299356i;

    /* renamed from: j */
    public AdAppCompatTextView f299357j;

    /* renamed from: k */
    public AdAppCompatTextView f299358k;

    /* renamed from: l */
    public AdAppCompatTextView f299359l;

    /* renamed from: m */
    public MMRoundCornerImageView f299360m;

    /* renamed from: n */
    public AdAppCompatTextView f299361n;

    /* renamed from: o */
    public AdAppCompatTextView f299362o;

    /* renamed from: p */
    public AdAppCompatButton f299363p;

    /* renamed from: q */
    public AdAppCompatButton f299364q;

    /* renamed from: r */
    public View f299365r;

    /* renamed from: s */
    public View f299366s;

    /* renamed from: t */
    public jr3.a f299367t;

    /* renamed from: u */
    public a f299368u;

    /* renamed from: v */
    public pw3.c f299369v;

    /* renamed from: w */
    public long f299370w;

    /* renamed from: x */
    public int f299371x;

    /* renamed from: y */
    public AdAppCompatTextView f299372y;

    /* renamed from: z */
    public AdAppCompatTextView f299373z;

    public j(Context context) {
        this.f299348a = context;
    }

    public static /* synthetic */ void p(j jVar, Integer num, Integer num2, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("refreshBtnUI$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshBtnUI");
            SnsMethodCalculate.markEndTimeMs("refreshBtnUI$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            throw unsupportedOperationException;
        }
        if ((i16 & 2) != 0) {
            num2 = null;
        }
        jVar.o(num, num2);
        SnsMethodCalculate.markEndTimeMs("refreshBtnUI$default", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, Drawable drawable) {
        SnsMethodCalculate.markStartTimeMs("appendDivider", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        o04.d dVar = new o04.d(drawable, 2);
        spannableStringBuilder.append("  ");
        spannableStringBuilder.append("@");
        spannableStringBuilder.setSpan(dVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append("  ");
        SnsMethodCalculate.markEndTimeMs("appendDivider", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public final void b(int i16, int i17) {
        Integer numE;
        SnsMethodCalculate.markStartTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        jr3.a aVar = this.f299367t;
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            return;
        }
        kr3.a aVar2 = new kr3.a();
        String strG = aVar != null ? aVar.g() : null;
        jr3.a aVar3 = this.f299367t;
        String strI = aVar3 != null ? aVar3.i() : null;
        jr3.a aVar4 = this.f299367t;
        int iIntValue = (aVar4 == null || (numE = aVar4.e()) == null) ? 0 : numE.intValue();
        jr3.a aVar5 = this.f299367t;
        aVar2.c(strG, strI, iIntValue, aVar5 != null ? aVar5.a() : null, 0, i16, i17);
        t0.a(aVar2);
        SnsMethodCalculate.markEndTimeMs("doAdHalfScreenDownloadReport", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public abstract int c();

    public abstract int d();

    public final pw3.c e() {
        SnsMethodCalculate.markStartTimeMs("getMAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        pw3.c cVar = this.f299369v;
        SnsMethodCalculate.markEndTimeMs("getMAdConversionOnlineParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return cVar;
    }

    public final jr3.a f() {
        SnsMethodCalculate.markStartTimeMs("getMAdDownloadParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        jr3.a aVar = this.f299367t;
        SnsMethodCalculate.markEndTimeMs("getMAdDownloadParams", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return aVar;
    }

    public final View g() {
        SnsMethodCalculate.markStartTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        View view = this.f299365r;
        SnsMethodCalculate.markEndTimeMs("getMContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return view;
    }

    public final Context h() {
        SnsMethodCalculate.markStartTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("getMContext", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return this.f299348a;
    }

    public final View i() {
        SnsMethodCalculate.markStartTimeMs("getMDeleteApkDialogView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        View view = this.f299366s;
        SnsMethodCalculate.markEndTimeMs("getMDeleteApkDialogView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return view;
    }

    public final a j() {
        SnsMethodCalculate.markStartTimeMs("getMHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        a aVar = this.f299368u;
        SnsMethodCalculate.markEndTimeMs("getMHalfScreenBtnClick", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        return aVar;
    }

    public abstract String k();

    public abstract void l();

    public final void m() {
        SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        Context context = this.f299348a;
        View viewInflate = LayoutInflater.from(context).inflate(d(), (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        View viewInflate2 = LayoutInflater.from(context).inflate(c(), (ViewGroup) null);
        o.f(viewInflate2, "inflate(...)");
        this.f299349b = (MMRoundCornerImageView) viewInflate.findViewById(R.id.a15);
        this.f299350c = (AdAppCompatTextView) viewInflate.findViewById(R.id.a1o);
        this.f299351d = (RoundProgressBtn) viewInflate.findViewById(R.id.m83);
        this.f299352e = (WeImageView) viewInflate.findViewById(R.id.q9d);
        this.f299353f = (AdAppCompatButton) viewInflate.findViewById(R.id.d2z);
        this.f299354g = (AdAppCompatTextView) viewInflate.findViewById(R.id.cwr);
        this.f299373z = (AdAppCompatTextView) viewInflate.findViewById(R.id.em1);
        this.f299372y = (AdAppCompatTextView) viewInflate.findViewById(R.id.a8o);
        this.f299355h = (AdAppCompatTextView) viewInflate.findViewById(R.id.qw7);
        this.f299356i = (AdAppCompatTextView) viewInflate.findViewById(R.id.w3);
        this.f299357j = (AdAppCompatTextView) viewInflate.findViewById(R.id.vx);
        this.f299358k = (AdAppCompatTextView) viewInflate.findViewById(R.id.a0x);
        this.f299359l = (AdAppCompatTextView) viewInflate.findViewById(R.id.b5n);
        this.f299360m = (MMRoundCornerImageView) viewInflate2.findViewById(R.id.a16);
        this.f299361n = (AdAppCompatTextView) viewInflate2.findViewById(R.id.ctj);
        this.f299362o = (AdAppCompatTextView) viewInflate2.findViewById(R.id.q4d);
        this.f299363p = (AdAppCompatButton) viewInflate2.findViewById(R.id.q_c);
        this.f299364q = (AdAppCompatButton) viewInflate2.findViewById(R.id.ct6);
        this.f299365r = viewInflate;
        this.f299366s = viewInflate2;
        AdAppCompatButton adAppCompatButton = this.f299353f;
        if (adAppCompatButton != null) {
            adAppCompatButton.setOnClickListener(new b(this));
        }
        RoundProgressBtn roundProgressBtn = this.f299351d;
        if (roundProgressBtn != null) {
            roundProgressBtn.setOnClickListener(new c(this));
        }
        AdAppCompatTextView adAppCompatTextView = this.f299359l;
        if (adAppCompatTextView != null) {
            adAppCompatTextView.setOnClickListener(new d(this));
        }
        AdAppCompatTextView adAppCompatTextView2 = this.f299356i;
        if (adAppCompatTextView2 != null) {
            adAppCompatTextView2.setOnClickListener(new e(this));
        }
        AdAppCompatTextView adAppCompatTextView3 = this.f299357j;
        if (adAppCompatTextView3 != null) {
            adAppCompatTextView3.setOnClickListener(new f(this));
        }
        AdAppCompatTextView adAppCompatTextView4 = this.f299358k;
        if (adAppCompatTextView4 != null) {
            adAppCompatTextView4.setOnClickListener(new g(this));
        }
        AdAppCompatButton adAppCompatButton2 = this.f299363p;
        if (adAppCompatButton2 != null) {
            adAppCompatButton2.setOnClickListener(new h(this));
        }
        AdAppCompatButton adAppCompatButton3 = this.f299364q;
        if (adAppCompatButton3 != null) {
            adAppCompatButton3.setOnClickListener(new i(this));
        }
        SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public void n(String str) {
        SnsMethodCalculate.markStartTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        if (x8.K0(str)) {
            m2.e(k(), "openUrl but url is null", null);
            SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
            return;
        }
        l();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        l.j(this.f299348a, "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("openUrl", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public final void o(Integer num, Integer num2) {
        String string;
        mr3.f fVarC;
        SnsMethodCalculate.markStartTimeMs("refreshBtnUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        this.f299371x = num != null ? num.intValue() : 0;
        if (num != null && num.intValue() == 1) {
            WeImageView weImageView = this.f299352e;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            RoundProgressBtn roundProgressBtn = this.f299351d;
            if (roundProgressBtn != null) {
                roundProgressBtn.setHasPause(true);
            }
            r(8);
        } else {
            Context context = this.f299348a;
            if (num != null && num.intValue() == 3) {
                WeImageView weImageView2 = this.f299352e;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(8);
                }
                AdAppCompatButton adAppCompatButton = this.f299353f;
                if (adAppCompatButton != null) {
                    adAppCompatButton.setText(context != null ? context.getString(R.string.j63) : null);
                }
                r(0);
            } else if (num != null && num.intValue() == 2) {
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    SnsMethodCalculate.markStartTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
                    RoundProgressBtn roundProgressBtn2 = this.f299351d;
                    if (roundProgressBtn2 != null) {
                        roundProgressBtn2.setProgress(iIntValue);
                    }
                    SnsMethodCalculate.markEndTimeMs("setProgress", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
                }
                WeImageView weImageView3 = this.f299352e;
                if (weImageView3 != null) {
                    weImageView3.setVisibility(0);
                }
                RoundProgressBtn roundProgressBtn3 = this.f299351d;
                if (roundProgressBtn3 != null) {
                    roundProgressBtn3.setHasPause(false);
                }
                r(8);
            } else {
                WeImageView weImageView4 = this.f299352e;
                if (weImageView4 != null) {
                    weImageView4.setVisibility(8);
                }
                jr3.a aVar = this.f299367t;
                if (aVar == null || (fVarC = aVar.c()) == null) {
                    string = null;
                } else {
                    SnsMethodCalculate.markStartTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo");
                    SnsMethodCalculate.markEndTimeMs("getBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo");
                    string = fVarC.f306374b;
                }
                if (x8.K0(string)) {
                    string = context != null ? context.getString(R.string.j68) : null;
                }
                AdAppCompatButton adAppCompatButton2 = this.f299353f;
                if (adAppCompatButton2 != null) {
                    adAppCompatButton2.setText(string);
                }
                r(0);
            }
        }
        SnsMethodCalculate.markStartTimeMs("setApkCancelDownloadBtnUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == 2)) {
            AdAppCompatTextView adAppCompatTextView = this.f299359l;
            if (adAppCompatTextView != null) {
                adAppCompatTextView.setVisibility(0);
            }
        } else {
            AdAppCompatTextView adAppCompatTextView2 = this.f299359l;
            if (adAppCompatTextView2 != null) {
                adAppCompatTextView2.setVisibility(4);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setApkCancelDownloadBtnUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("refreshBtnUI", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:366:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lr3.j.q():void");
    }

    public void r(int i16) {
        SnsMethodCalculate.markStartTimeMs("setBtnOrProgressBarVisible", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
        if (i16 == 0) {
            RoundProgressBtn roundProgressBtn = this.f299351d;
            if (roundProgressBtn != null) {
                roundProgressBtn.setVisibility(8);
            }
            AdAppCompatButton adAppCompatButton = this.f299353f;
            if (adAppCompatButton != null) {
                adAppCompatButton.setVisibility(0);
            }
        } else {
            RoundProgressBtn roundProgressBtn2 = this.f299351d;
            if (roundProgressBtn2 != null) {
                roundProgressBtn2.setVisibility(0);
            }
            AdAppCompatButton adAppCompatButton2 = this.f299353f;
            if (adAppCompatButton2 != null) {
                adAppCompatButton2.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setBtnOrProgressBarVisible", "com.tencent.mm.plugin.sns.ad.halfscreen.service.HalfScreenDownloadHelper");
    }

    public abstract void s(int i16, int i17);

    public abstract void t(View view);
}
