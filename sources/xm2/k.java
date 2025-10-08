package xm2;

/* loaded from: classes14.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f425012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f425013e;

    public k(o oVar, boolean z16) {
        this.f425012d = oVar;
        this.f425013e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        super/*com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy*/.setLoop(this.f425013e);
    }
}
