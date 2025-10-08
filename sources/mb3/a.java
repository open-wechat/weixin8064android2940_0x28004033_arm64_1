package mb3;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f303758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f303758d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = this.f303758d;
        return new LifecycleScope(bVar.getActivity().getClass().getSimpleName().concat("_LifecycleScopeUIC"), bVar.getActivity(), 0, 4, null);
    }
}
