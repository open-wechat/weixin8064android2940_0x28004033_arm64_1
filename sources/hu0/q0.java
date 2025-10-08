package hu0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes7.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f265056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ug0.o oVar) {
        super(0);
        this.f265056d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FavCdnService", this.f265056d, 0, 4, null);
    }
}
