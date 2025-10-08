package ls0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialPack;

/* loaded from: classes15.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.material.g f300071e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(f2 f2Var, com.tencent.maas.material.g gVar) {
        super(1);
        this.f300070d = f2Var;
        this.f300071e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.p it = (di5.p) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f300070d.f299567e.k(this.f300071e, new com.tencent.maas.camstudio.r(it) { // from class: ls0.h1

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.p f299658a;

            {
                kotlin.jvm.internal.o.g(it, "function");
                this.f299658a = it;
            }

            @Override // com.tencent.maas.camstudio.r
            public final /* synthetic */ void a(MJMaterialPack mJMaterialPack, MJError mJError) {
                this.f299658a.invoke(mJMaterialPack, mJError);
            }
        });
        return oh5.f0.f319900a;
    }
}
