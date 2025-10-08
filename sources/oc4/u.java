package oc4;

/* loaded from: classes4.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f317908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317909e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f317910f;

    public u(String str, int i16, int i17) {
        this.f317908d = str;
        this.f317909e = i16;
        this.f317910f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qc4.g.f335536a.a(7, this.f317908d, this.f317909e, this.f317910f);
    }
}
