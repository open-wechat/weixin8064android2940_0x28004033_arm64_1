package ug0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f372768d;

    /* renamed from: e */
    public final /* synthetic */ r f372769e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, r rVar) {
        super(0);
        this.f372768d = oVar;
        this.f372769e = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope(this.f372768d.getClass().getSimpleName() + "_scope_" + this.f372769e.hashCode(), this.f372768d, 0, 4, null);
    }
}
