package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import dh3.e1;
import dh3.g0;
import dh3.h0;
import dh3.i0;
import dh3.k0;
import dh3.l0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\b$\u0010%B!\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010'\u001a\u00020&\u00a2\u0006\u0004\b$\u0010(J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0010\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarTipsView;", "Landroid/widget/RelativeLayout;", "", "noMember", "Loh5/f0;", "setNoMember", "show", "setPressingDown", "Landroid/view/animation/Animation;", "e", "Loh5/g;", "getTipsFadeIn", "()Landroid/view/animation/Animation;", "tipsFadeIn", "f", "getTipsFadeOut", "tipsFadeOut", "Landroid/widget/TextView;", "g", "getTvTextTips", "()Landroid/widget/TextView;", "tvTextTips", "Landroid/view/View;", "h", "getTextTipsContainer", "()Landroid/view/View;", "textTipsContainer", "Landroid/widget/LinearLayout;", "i", "getNoviceEducationTips", "()Landroid/widget/LinearLayout;", "noviceEducationTips", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class RadarTipsView extends RelativeLayout {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f145802v = 0;

    /* renamed from: d, reason: collision with root package name */
    public final g0 f145803d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g tipsFadeIn;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g tipsFadeOut;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g tvTextTips;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g textTipsContainer;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g noviceEducationTips;

    /* renamed from: m, reason: collision with root package name */
    public final int f145809m;

    /* renamed from: n, reason: collision with root package name */
    public final int f145810n;

    /* renamed from: o, reason: collision with root package name */
    public final int f145811o;

    /* renamed from: p, reason: collision with root package name */
    public final int f145812p;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f145813q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f145814r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f145815s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f145816t;

    /* renamed from: u, reason: collision with root package name */
    public long f145817u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarTipsView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f145803d = new g0(this);
        this.tipsFadeIn = h.a(new i0(this));
        this.tipsFadeOut = h.a(new k0(this));
        this.tvTextTips = e1.a(this, R.id.lhp);
        this.textTipsContainer = e1.a(this, R.id.lhn);
        this.noviceEducationTips = e1.a(this, R.id.lhq);
        this.f145809m = 1;
        this.f145810n = 2;
        this.f145811o = 3;
        this.f145812p = 3;
        this.f145813q = new l0(this, Looper.getMainLooper());
        this.f145815s = true;
    }

    private final LinearLayout getNoviceEducationTips() {
        return (LinearLayout) this.noviceEducationTips.getValue();
    }

    private final View getTextTipsContainer() {
        return (View) this.textTipsContainer.getValue();
    }

    private final Animation getTipsFadeIn() {
        Object value = this.tipsFadeIn.getValue();
        o.f(value, "getValue(...)");
        return (Animation) value;
    }

    private final Animation getTipsFadeOut() {
        Object value = this.tipsFadeOut.getValue();
        o.f(value, "getValue(...)");
        return (Animation) value;
    }

    private final TextView getTvTextTips() {
        return (TextView) this.tvTextTips.getValue();
    }

    public final void a() {
        this.f145814r = false;
        this.f145813q.removeMessages(this.f145811o);
        if (getVisibility() == 0 && getNoviceEducationTips().getVisibility() == 0) {
            getNoviceEducationTips().clearAnimation();
            if (getTextTipsContainer().getAnimation() == getTipsFadeOut()) {
                getTextTipsContainer().clearAnimation();
            }
            getNoviceEducationTips().startAnimation(getTipsFadeOut());
        }
    }

    public final void b() {
        if (getVisibility() == 0 && getTextTipsContainer().getVisibility() == 0) {
            if (getNoviceEducationTips().getAnimation() == getTipsFadeOut()) {
                getNoviceEducationTips().clearAnimation();
            }
            getTextTipsContainer().clearAnimation();
            this.f145814r = false;
            getTextTipsContainer().startAnimation(getTipsFadeOut());
        }
    }

    public final void c() {
        getNoviceEducationTips().setOnClickListener(new h0(this));
    }

    public final void d(String msg) {
        o.g(msg, "msg");
        f(msg, 5000);
    }

    public final void e() {
        this.f145814r = true;
        View textTipsContainer = getTextTipsContainer();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(textTipsContainer, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarTipsView", "showNoviceEducation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textTipsContainer.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(textTipsContainer, "com/tencent/mm/plugin/radar/ui/RadarTipsView", "showNoviceEducation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getTextTipsContainer().clearAnimation();
        setVisibility(0);
        getNoviceEducationTips().setVisibility(0);
        getNoviceEducationTips().startAnimation(getTipsFadeIn());
        getNoviceEducationTips().requestFocus();
    }

    public final void f(String msg, int i16) {
        o.g(msg, "msg");
        this.f145814r = true;
        getNoviceEducationTips().setVisibility(8);
        getNoviceEducationTips().clearAnimation();
        getTvTextTips().setText(msg);
        setVisibility(0);
        View textTipsContainer = getTextTipsContainer();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(textTipsContainer, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarTipsView", "showRadarTips", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textTipsContainer.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(textTipsContainer, "com/tencent/mm/plugin/radar/ui/RadarTipsView", "showRadarTips", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getTextTipsContainer().startAnimation(getTipsFadeIn());
        l0 l0Var = this.f145813q;
        l0Var.removeMessages(0);
        l0Var.removeMessages(this.f145810n);
        if (i16 > 0) {
            l0Var.sendEmptyMessageDelayed(0, i16);
        }
    }

    public final void setNoMember(boolean z16) {
        this.f145815s = z16;
        if (z16) {
            return;
        }
        b();
        this.f145814r = false;
        l0 l0Var = this.f145813q;
        l0Var.removeMessages(this.f145809m);
        l0Var.removeMessages(this.f145810n);
        l0Var.removeMessages(this.f145811o);
        a();
    }

    public final void setPressingDown(boolean z16) {
        if (this.f145817u != 0) {
            this.f145814r = false;
            l0 l0Var = this.f145813q;
            l0Var.removeMessages(this.f145809m);
            l0Var.removeMessages(this.f145810n);
            l0Var.removeMessages(this.f145811o);
            b();
            View textTipsContainer = getTextTipsContainer();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(textTipsContainer, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarTipsView", "hideAll", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textTipsContainer.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(textTipsContainer, "com/tencent/mm/plugin/radar/ui/RadarTipsView", "hideAll", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getNoviceEducationTips().setVisibility(8);
            setVisibility(8);
        }
        this.f145816t = true;
        boolean z17 = x8.f182599a;
        this.f145817u = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarTipsView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f145803d = new g0(this);
        this.tipsFadeIn = h.a(new i0(this));
        this.tipsFadeOut = h.a(new k0(this));
        this.tvTextTips = e1.a(this, R.id.lhp);
        this.textTipsContainer = e1.a(this, R.id.lhn);
        this.noviceEducationTips = e1.a(this, R.id.lhq);
        this.f145809m = 1;
        this.f145810n = 2;
        this.f145811o = 3;
        this.f145812p = 3;
        this.f145813q = new l0(this, Looper.getMainLooper());
        this.f145815s = true;
    }
}
