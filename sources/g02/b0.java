package g02;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f234561d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ug0.o oVar) {
        super(0);
        this.f234561d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FavCheckCdnPLC", this.f234561d, 0, 4, null);
    }
}
