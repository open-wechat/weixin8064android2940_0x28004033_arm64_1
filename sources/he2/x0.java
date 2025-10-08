package he2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f260911a;

    /* renamed from: b, reason: collision with root package name */
    public final vf f260912b;

    /* renamed from: c, reason: collision with root package name */
    public final String f260913c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f260914d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f260915e;

    /* renamed from: f, reason: collision with root package name */
    public final long f260916f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer[] f260917g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f260918h;

    /* renamed from: i, reason: collision with root package name */
    public final ObjectAnimator f260919i;

    /* renamed from: j, reason: collision with root package name */
    public final ObjectAnimator f260920j;

    /* renamed from: k, reason: collision with root package name */
    public final ObjectAnimator f260921k;

    /* renamed from: l, reason: collision with root package name */
    public final List f260922l;

    /* renamed from: m, reason: collision with root package name */
    public q2 f260923m;

    /* renamed from: n, reason: collision with root package name */
    public final AnimatorSet f260924n;

    public x0(ViewGroup bullet, vf plugin) {
        kotlin.jvm.internal.o.g(bullet, "bullet");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f260911a = bullet;
        this.f260912b = plugin;
        this.f260913c = "FinderLiveHotCommentWidget";
        this.f260914d = oh5.h.a(new s0(this));
        this.f260915e = oh5.h.a(new r0(this));
        this.f260916f = 8L;
        this.f260917g = new Integer[]{89, 64, Integer.valueOf(x61.j0.CTRL_INDEX)};
        this.f260918h = oh5.h.a(new u0(this));
        ObjectAnimator duration = ObjectAnimator.ofFloat(c(), "scaleX", 0.0f, 1.1f).setDuration(125L);
        kotlin.jvm.internal.o.f(duration, "setDuration(...)");
        this.f260919i = duration;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(c(), "scaleY", 0.0f, 1.1f).setDuration(125L);
        kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
        this.f260920j = duration2;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(c(), "alpha", 0.0f, 1.0f).setDuration(208L);
        kotlin.jvm.internal.o.f(duration3, "setDuration(...)");
        this.f260921k = duration3;
        this.f260922l = Collections.synchronizedList(new ArrayList());
        oh5.g gVarA = oh5.h.a(new q0(this));
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(c(), "scaleX", 1.1f, 1.0f).setDuration(83L);
        kotlin.jvm.internal.o.f(duration4, "setDuration(...)");
        duration4.setStartDelay(125L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(c(), "scaleY", 1.1f, 1.0f).setDuration(83L);
        kotlin.jvm.internal.o.f(duration5, "setDuration(...)");
        duration5.setStartDelay(125L);
        c().setPivotX(0.0f);
        c().setPivotY(c().getMeasuredHeight());
        animatorSet.playTogether(duration, duration2, duration4, duration5, duration3);
        animatorSet.addListener((p0) ((oh5.n) gVarA).getValue());
        this.f260924n = animatorSet;
    }

    public static final void a(x0 x0Var) {
        List cntQueue = x0Var.f260922l;
        kotlin.jvm.internal.o.f(cntQueue, "cntQueue");
        if (!cntQueue.isEmpty()) {
            x0Var.f260924n.start();
            return;
        }
        q2 q2Var = x0Var.f260923m;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        x0Var.f260923m = ld2.u.n(x0Var.f260912b, null, null, new v0(x0Var, null), 3, null);
    }

    public final void b(int i16, int i17) {
        List list = this.f260922l;
        if (i16 <= i17) {
            while (true) {
                if (!ph5.z.E(this.f260917g, Integer.valueOf(i16))) {
                    list.add(Integer.valueOf(i16));
                }
                if (i16 == i17) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        Long lValueOf = Long.valueOf(list.size() - this.f260916f);
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            for (long j16 = 0; j16 < jLongValue; j16++) {
                int i18 = ji5.p.i(ji5.p.l(1, list.size() - 1), hi5.e.f262034d);
                list.size();
                list.remove(i18);
            }
        }
    }

    public final FinderLiveGiftTextView c() {
        return (FinderLiveGiftTextView) this.f260915e.getValue();
    }

    public final void d() {
        oh5.g gVar = this.f260918h;
        if (((ObjectAnimator) ((oh5.n) gVar).getValue()).isRunning()) {
            ((ObjectAnimator) ((oh5.n) gVar).getValue()).cancel();
        }
        AnimatorSet animatorSet = this.f260924n;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.f260922l.clear();
        this.f260911a.setVisibility(8);
        q2 q2Var = this.f260923m;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }
}
