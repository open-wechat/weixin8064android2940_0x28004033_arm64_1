package lt1;

import android.animation.Animator;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class e implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpringLuckyEggActivity f300316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f300317e;

    public e(SpringLuckyEggActivity springLuckyEggActivity, long j16) {
        this.f300316d = springLuckyEggActivity;
        this.f300317e = j16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        SpringLuckyEggActivity springLuckyEggActivity = this.f300316d;
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300389b.setVisibility(8);
        z zVar2 = springLuckyEggActivity.f92064g;
        if (zVar2 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar2.f300389b.y();
        z zVar3 = springLuckyEggActivity.f92064g;
        if (zVar3 != null) {
            zVar3.f300389b.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        String str;
        kotlin.jvm.internal.o.g(animation, "animation");
        SpringLuckyEggActivity springLuckyEggActivity = this.f300316d;
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300389b.setVisibility(8);
        z zVar2 = springLuckyEggActivity.f92064g;
        if (zVar2 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar2.f300389b.y();
        z zVar3 = springLuckyEggActivity.f92064g;
        if (zVar3 == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar3.f300389b.setVisibility(8);
        pp.n nVar = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
        if (nVar != null && (str = nVar.f329323o) != null) {
            if (str.length() > 0) {
                z zVar4 = springLuckyEggActivity.f92064g;
                if (zVar4 == null) {
                    kotlin.jvm.internal.o.o("viewBinding");
                    throw null;
                }
                zVar4.f300391d.setText(str);
            }
        }
        if (springLuckyEggActivity.P6().f300334o.getValue() != null) {
            z zVar5 = springLuckyEggActivity.f92064g;
            if (zVar5 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar5.f300390c.setVisibility(0);
        } else {
            z zVar6 = springLuckyEggActivity.f92064g;
            if (zVar6 == null) {
                kotlin.jvm.internal.o.o("viewBinding");
                throw null;
            }
            zVar6.f300390c.setVisibility(4);
        }
        pp.n nVar2 = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
        long j16 = nVar2 != null ? nVar2.f329329u : 0L;
        boolean z16 = x8.f182599a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, ht1.k.f264786e, "", 15, Long.valueOf(System.currentTimeMillis() - this.f300317e), "", "", "", "", ht1.k.f264788g, Long.valueOf(j16));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        z zVar = this.f300316d.f92064g;
        if (zVar != null) {
            zVar.f300399l.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
    }
}
