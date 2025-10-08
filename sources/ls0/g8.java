package ls0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.material.MJMaterialPack;

/* loaded from: classes15.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f299642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.material.g f299643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(q9 q9Var, com.tencent.maas.material.g gVar) {
        super(1);
        this.f299642d = q9Var;
        this.f299643e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        final di5.p cb6 = (di5.p) obj;
        kotlin.jvm.internal.o.g(cb6, "cb");
        this.f299642d.f299948d.k(this.f299643e, new com.tencent.maas.camstudio.r(cb6) { // from class: ls0.u8

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.p f300056a;

            {
                kotlin.jvm.internal.o.g(cb6, "function");
                this.f300056a = cb6;
            }

            @Override // com.tencent.maas.camstudio.r
            public final /* synthetic */ void a(MJMaterialPack mJMaterialPack, MJError mJError) {
                this.f300056a.invoke(mJMaterialPack, mJError);
            }
        });
        return oh5.f0.f319900a;
    }
}
