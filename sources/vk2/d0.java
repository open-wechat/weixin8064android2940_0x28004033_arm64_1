package vk2;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383739e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(l1 l1Var, int i16) {
        super(0);
        this.f383738d = l1Var;
        this.f383739e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f383738d.notifyItemChanged(this.f383739e);
        return oh5.f0.f319900a;
    }
}
