package us4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.concurrent.LinkedBlockingQueue;
import kotlinx.coroutines.f2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f375430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LifecycleScope lifecycleScope) {
        super(0);
        this.f375430d = lifecycleScope;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f375430d.f181869e <= 1) {
            return new f2(((t0) t0.f344539d).o(this.f375430d.f181868d));
        }
        u0 u0Var = t0.f344539d;
        LifecycleScope lifecycleScope = this.f375430d;
        String str = lifecycleScope.f181868d;
        int i16 = lifecycleScope.f181869e;
        return new f2(((t0) u0Var).n(str, i16, i16, new LinkedBlockingQueue()));
    }
}
