package of1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e implements jf1.b {

    /* renamed from: a */
    public final /* synthetic */ Continuation f319264a;

    public e(Continuation continuation) {
        this.f319264a = continuation;
    }

    @Override // jf1.b
    public void a() {
        j.C3(this.f319264a, false);
    }

    @Override // jf1.b
    public void onAnimationEnd() {
        j.C3(this.f319264a, true);
    }

    @Override // jf1.b
    public void onAnimationStart() {
    }
}
