package g02;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug0.o f234557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ug0.o oVar) {
        super(0);
        this.f234557d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new LifecycleScope("FavCdnService", this.f234557d, 0, 4, null);
    }
}
