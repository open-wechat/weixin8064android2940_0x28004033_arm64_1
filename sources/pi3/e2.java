package pi3;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vj.k6;

/* loaded from: classes3.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f327562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f327563e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ArrayList arrayList, q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f327562d = arrayList;
        this.f327563e = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f327562d, this.f327563e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e2 e2Var = (e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        for (qe0.j jVar : this.f327562d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoPreviewPlugin", "collectEventStateJob " + jVar.f335891a, null);
            k6 k6Var = k6.CROP_PHOTO;
            q2 q2Var = this.f327563e;
            int i16 = jVar.f335891a;
            if (i16 == 5) {
                qq4.q qVar = q2Var.f327655p;
                if (qVar != null) {
                    new qq4.a((qq4.n) qVar).b(k6Var, 0, null);
                }
            } else if (i16 != 6) {
                k6 k6Var2 = k6.DEFAULT;
                if (i16 == 8) {
                    qq4.q qVar2 = q2Var.f327655p;
                    if (qVar2 != null) {
                        new qq4.a((qq4.n) qVar2).a(k6Var2);
                    }
                    qq4.q qVar3 = q2Var.f327655p;
                    if (qVar3 != null) {
                        new qq4.a((qq4.n) qVar3).b(k6Var, 5, null);
                    }
                    qe0.u0.S3(q2Var.E(), 4, null, 2, null);
                } else if (i16 == 9) {
                    qq4.q qVar4 = q2Var.f327655p;
                    if (qVar4 != null) {
                        new qq4.a((qq4.n) qVar4).a(k6Var2);
                    }
                    qq4.q qVar5 = q2Var.f327655p;
                    if (qVar5 != null) {
                        new qq4.a((qq4.n) qVar5).b(k6Var, 4, null);
                    }
                    qe0.u0.S3(q2Var.E(), 4, null, 2, null);
                }
            } else {
                qq4.q qVar6 = q2Var.f327655p;
                if (qVar6 != null) {
                    new qq4.a((qq4.n) qVar6).b(k6Var, 3, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
