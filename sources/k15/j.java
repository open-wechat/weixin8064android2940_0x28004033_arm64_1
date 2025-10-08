package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchDraggableLayout;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f285664d;

    /* renamed from: e */
    public final /* synthetic */ int f285665e;

    /* renamed from: f */
    public final /* synthetic */ long f285666f;

    /* renamed from: g */
    public final /* synthetic */ CircleToSearchDraggableLayout f285667g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f285668h;

    /* renamed from: i */
    public final /* synthetic */ di5.a f285669i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16, int i17, long j16, CircleToSearchDraggableLayout circleToSearchDraggableLayout, di5.l lVar, di5.a aVar) {
        super(0);
        this.f285664d = i16;
        this.f285665e = i17;
        this.f285666f = j16;
        this.f285667g = circleToSearchDraggableLayout;
        this.f285668h = lVar;
        this.f285669i = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f285664d, this.f285665e);
        valueAnimatorOfInt.setDuration(this.f285666f);
        i iVar = new i(this.f285667g, this.f285668h);
        h hVar = new h(this.f285669i, valueAnimatorOfInt, iVar);
        valueAnimatorOfInt.addUpdateListener(iVar);
        valueAnimatorOfInt.addListener(hVar);
        valueAnimatorOfInt.start();
        return oh5.f0.f319900a;
    }
}
