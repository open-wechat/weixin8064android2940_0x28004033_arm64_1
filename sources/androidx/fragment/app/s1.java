package androidx.fragment.app;

/* loaded from: classes12.dex */
public class s1 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7146a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7147b;

    /* renamed from: c, reason: collision with root package name */
    public int f7148c;

    public s1(a aVar, boolean z16) {
        this.f7146a = z16;
        this.f7147b = aVar;
    }

    public void a() {
        boolean z16 = this.f7148c > 0;
        a aVar = this.f7147b;
        for (Fragment fragment : aVar.f6925q.getFragments()) {
            fragment.setOnStartEnterTransitionListener(null);
            if (z16 && fragment.isPostponed()) {
                fragment.startPostponedEnterTransition();
            }
        }
        aVar.f6925q.completeExecute(aVar, this.f7146a, !z16, true);
    }
}
