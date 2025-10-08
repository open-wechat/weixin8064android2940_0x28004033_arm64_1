package fe2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f228311e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(ViewGroup viewGroup, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        super(0);
        this.f228310d = viewGroup;
        this.f228311e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new com.tencent.mm.plugin.finder.live.plugin.t0(this.f228310d, this.f228311e);
    }
}
