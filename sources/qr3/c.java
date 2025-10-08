package qr3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.Objects;
import js3.n;
import mx3.z0;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public int f339378a;

    /* renamed from: b, reason: collision with root package name */
    public Context f339379b;

    /* renamed from: c, reason: collision with root package name */
    public View f339380c;

    /* renamed from: d, reason: collision with root package name */
    public View f339381d;

    /* renamed from: e, reason: collision with root package name */
    public View f339382e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f339383f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f339384g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f339385h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f339386i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f339387j;

    /* renamed from: k, reason: collision with root package name */
    public nx3.b f339388k;

    /* renamed from: l, reason: collision with root package name */
    public View f339389l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f339390m;

    /* renamed from: n, reason: collision with root package name */
    public View f339391n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f339392o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f339393p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f339394q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f339395r;

    /* renamed from: s, reason: collision with root package name */
    public WeImageView f339396s;

    /* renamed from: t, reason: collision with root package name */
    public View f339397t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f339398u;

    /* renamed from: v, reason: collision with root package name */
    public GradientDrawable f339399v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f339400w;

    public static c g(Context context, ViewGroup viewGroup, int i16) {
        SnsMethodCalculate.markStartTimeMs("inflateCard", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        View viewInflate = i16 == 1 ? LayoutInflater.from(context).inflate(R.layout.cpm, viewGroup, false) : i16 == 2 ? LayoutInflater.from(context).inflate(R.layout.cpn, viewGroup, false) : null;
        if (viewInflate == null) {
            SnsMethodCalculate.markEndTimeMs("inflateCard", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            return null;
        }
        c cVar = new c();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        cVar.f339379b = context;
        cVar.f339378a = i16;
        cVar.f339380c = viewInflate;
        cVar.f339382e = viewInflate.findViewById(R.id.cgi);
        cVar.f339381d = viewInflate.findViewById(R.id.mqh);
        cVar.f339383f = (TextView) viewInflate.findViewById(R.id.gzm);
        cVar.f339384g = (TextView) viewInflate.findViewById(R.id.odh);
        cVar.f339385h = (TextView) viewInflate.findViewById(R.id.cuv);
        cVar.f339386i = (ImageView) viewInflate.findViewById(R.id.gxc);
        cVar.f339387j = (FrameLayout) viewInflate.findViewById(R.id.gxf);
        TextView textView = (TextView) viewInflate.findViewById(R.id.azj);
        cVar.f339390m = textView;
        if (i16 == 1) {
            cVar.f339389l = textView;
        } else {
            cVar.f339389l = viewInflate.findViewById(R.id.b0r);
        }
        cVar.f339391n = viewInflate.findViewById(R.id.mm_);
        cVar.f339392o = (TextView) viewInflate.findViewById(R.id.mma);
        cVar.f339393p = (ImageView) viewInflate.findViewById(R.id.mm9);
        cVar.f339394q = (TextView) viewInflate.findViewById(R.id.mmb);
        cVar.f339398u = (TextView) viewInflate.findViewById(R.id.crf);
        cVar.f339396s = (WeImageView) viewInflate.findViewById(R.id.f41809hf3);
        cVar.f339395r = (TextView) viewInflate.findViewById(R.id.f41811hf5);
        cVar.f339397t = viewInflate.findViewById(R.id.f41810hf4);
        try {
            oj.o0(cVar.f339384g.getPaint(), 0.8f);
            cVar.a(i16);
            cVar.b();
        } catch (Throwable th6) {
            m2.e("HBCardViewWrapper", "adapter oldMode exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        SnsMethodCalculate.markEndTimeMs("inflateCard", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        return cVar;
    }

    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("adapterFontSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        m(this.f339383f, 14);
        if (i16 == 1) {
            m(this.f339384g, 20);
            m(this.f339385h, 14);
            m(this.f339395r, 14);
        } else {
            m(this.f339392o, 16);
            m(this.f339394q, 14);
            m(this.f339398u, 12);
            m(this.f339384g, 20);
            m(this.f339385h, 14);
        }
        m(this.f339390m, 17);
        SnsMethodCalculate.markEndTimeMs("adapterFontSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("adapterLayoutSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        n(this.f339386i, 174, 222);
        n(this.f339387j, 174, 222);
        n(this.f339389l, 184, 48);
        n(this.f339396s, 18, 18);
        TextView textView = this.f339395r;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = f(2);
                this.f339395r.setLayoutParams(layoutParams);
            }
        }
        int i16 = this.f339378a;
        if (i16 == 1) {
            o(this.f339383f, 0);
            o(this.f339384g, 32);
            o(this.f339385h, 10);
            o(this.f339386i, 0);
            o(this.f339387j, 0);
            o(this.f339389l, 19);
            o(this.f339397t, 15);
            if (this.f339397t != null) {
                int iF = f(5);
                this.f339397t.setPadding(iF, iF, iF, iF);
            }
        } else if (i16 == 2) {
            o(this.f339383f, 32);
            o(this.f339391n, 32);
            o(this.f339384g, 10);
            o(this.f339380c.findViewById(R.id.gxd), 0);
            n(this.f339398u, 152, 39);
            o(this.f339389l, 19);
            o(this.f339385h, 16);
        }
        SnsMethodCalculate.markEndTimeMs("adapterLayoutSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("cardAppeared", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        this.f339380c.getVisibility();
        Objects.toString(this.f339388k);
        nx3.b bVar = this.f339388k;
        if (bVar != null) {
            bVar.G();
        }
        SnsMethodCalculate.markEndTimeMs("cardAppeared", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("cardWillAppear", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        this.f339380c.getVisibility();
        Objects.toString(this.f339388k);
        nx3.b bVar = this.f339388k;
        if (bVar != null) {
            bVar.H();
        }
        SnsMethodCalculate.markEndTimeMs("cardWillAppear", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("cardWillDisappear", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        this.f339380c.getVisibility();
        Objects.toString(this.f339388k);
        nx3.b bVar = this.f339388k;
        if (bVar != null) {
            bVar.K();
        }
        SnsMethodCalculate.markEndTimeMs("cardWillDisappear", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public int f(int i16) {
        SnsMethodCalculate.markStartTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        int iN = (int) z0.n(i16, 375);
        SnsMethodCalculate.markEndTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        return iN;
    }

    public void h(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setBtnEnabled", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        if (z16) {
            this.f339399v.setAlpha(255);
            this.f339389l.setBackground(this.f339399v);
            this.f339389l.setEnabled(true);
        } else {
            this.f339399v.setAlpha(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
            this.f339389l.setBackground(this.f339399v);
            this.f339389l.setEnabled(false);
        }
        SnsMethodCalculate.markEndTimeMs("setBtnEnabled", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void i(int i16) {
        TextView textView;
        Drawable drawable;
        SnsMethodCalculate.markStartTimeMs("setBtnIconVisibility", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        if (this.f339378a != 2 || (textView = this.f339390m) == null) {
            SnsMethodCalculate.markEndTimeMs("setBtnIconVisibility", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            return;
        }
        if (i16 != 0 || (drawable = this.f339400w) == null) {
            textView.setCompoundDrawables(null, null, null, null);
            this.f339390m.setCompoundDrawablePadding(0);
        } else {
            textView.setCompoundDrawables(drawable, null, null, null);
            this.f339390m.setCompoundDrawablePadding(is4.a.b(this.f339379b, 4));
        }
        SnsMethodCalculate.markEndTimeMs("setBtnIconVisibility", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void j(String str) {
        SnsMethodCalculate.markStartTimeMs("setBtnText", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        this.f339390m.setText(str);
        SnsMethodCalculate.markEndTimeMs("setBtnText", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public void k(n nVar) {
        SnsMethodCalculate.markStartTimeMs("setCardInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        this.f339383f.setText(nVar.f283970a);
        this.f339385h.setText(nVar.f283971b);
        j(nVar.f283973d);
        h(true);
        this.f339380c.setRotation(0.0f);
        TextView textView = this.f339398u;
        if (textView != null) {
            textView.setText(nVar.f283972c);
        }
        SnsMethodCalculate.markEndTimeMs("setCardInfo", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(js3.o r20) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qr3.c.l(js3.o):void");
    }

    public void m(TextView textView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setRelativeFontSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("setRelativeFontSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        } else {
            textView.setTextSize(0, f(i16));
            SnsMethodCalculate.markEndTimeMs("setRelativeFontSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        }
    }

    public final void n(View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setViewLayoutSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setViewLayoutSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            return;
        }
        int iF = f(i16);
        int iF2 = f(i17);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width != iF || layoutParams.height != iF2) {
            layoutParams.width = iF;
            layoutParams.height = iF2;
            view.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setViewLayoutSize", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }

    public final void o(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("setViewMarginTop", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("setViewMarginTop", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
            return;
        }
        int iF = f(i16);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams.topMargin != iF) {
                marginLayoutParams.topMargin = iF;
                view.setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setViewMarginTop", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.HBCardViewWrapper");
    }
}
