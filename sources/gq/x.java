package gq;

/* loaded from: classes10.dex */
public abstract class x implements dq.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final y f255286a;

    public x(y adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f255286a = adapter;
    }

    @Override // dq.l0
    public void a(int i16, int i17) {
        this.f255286a.notifyItemRangeChanged(i16, i17);
    }
}
