package aj2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f3994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f3995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3997g;

    public k(l lVar, LinkedList linkedList, int i16, int i17) {
        this.f3994d = lVar;
        this.f3995e = linkedList;
        this.f3996f = i16;
        this.f3997g = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a(this.f3994d, this.f3995e, this.f3996f, this.f3997g);
    }
}
