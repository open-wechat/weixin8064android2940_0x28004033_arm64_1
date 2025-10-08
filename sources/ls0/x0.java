package ls0;

import com.tencent.maas.camstudio.MJCamResourceManager;

/* loaded from: classes15.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.p f300147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f300148g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(f2 f2Var, String str, com.tencent.maas.camstudio.p pVar, com.tencent.maas.camstudio.t tVar) {
        super(1);
        this.f300145d = f2Var;
        this.f300146e = str;
        this.f300147f = pVar;
        this.f300148g = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJCamResourceManager mJCamResourceManager = this.f300145d.f299567e;
        g1 g1Var = new g1(it);
        mJCamResourceManager.m(this.f300146e, this.f300147f, this.f300148g, g1Var);
        return oh5.f0.f319900a;
    }
}
