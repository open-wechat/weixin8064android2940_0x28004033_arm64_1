package fe2;

import com.tencent.mm.plugin.finder.live.plugin.ef0;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228140d = l5Var;
        this.f228141e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        ef0 ef0Var = this.f228140d.P0;
        if (ef0Var != null) {
            return ef0Var;
        }
        td2.c cVar = this.f228141e;
        return new ef0(cVar.getEmptyReuseFrameLayout(), cVar);
    }
}
