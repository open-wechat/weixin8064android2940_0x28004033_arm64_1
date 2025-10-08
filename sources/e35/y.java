package e35;

import hl.i1;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f218354d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f218354d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new i1(this.f218354d.getRootView());
    }
}
