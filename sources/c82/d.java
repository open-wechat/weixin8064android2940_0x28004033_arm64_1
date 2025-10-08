package c82;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends z72.a {

    /* renamed from: d */
    public final /* synthetic */ e f20834d;

    /* renamed from: e */
    public final /* synthetic */ l f20835e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f20836f;

    public d(e eVar, l lVar, di5.a aVar) {
        this.f20834d = eVar;
        this.f20835e = lVar;
        this.f20836f = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        e eVar = this.f20834d;
        m2.j(eVar.f13022e, "switchInLiveRoom switch view success.", null);
        eVar.f20838w = true;
        eVar.D("onAnimationEnd1", this.f20835e, this.f20836f);
    }
}
