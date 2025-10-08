package fe2;

import com.tencent.mm.plugin.finder.live.plugin.kh;

/* loaded from: classes3.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228253e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228252d = l5Var;
        this.f228253e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        kh khVar = this.f228252d.X0;
        if (khVar != null) {
            return khVar;
        }
        td2.c cVar = this.f228253e;
        return new kh(cVar.getEmptyReuseFrameLayout(), cVar);
    }
}
