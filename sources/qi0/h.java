package qi0;

import com.tencent.mm.live.core.mini.AbsLiveMiniView;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f337196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f337197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, int i16) {
        super(0);
        this.f337196d = nVar;
        this.f337197e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f337196d;
        AbsLiveMiniView absLiveMiniView = nVar.f337209e;
        if (absLiveMiniView != null) {
            absLiveMiniView.a(this.f337197e);
        }
        n.c(nVar);
        return f0.f319900a;
    }
}
