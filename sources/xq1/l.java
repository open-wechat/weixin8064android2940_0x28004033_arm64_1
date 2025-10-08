package xq1;

import bv4.n0;
import iw1.c0;
import iw1.e0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f426923d;

    /* renamed from: e */
    public final /* synthetic */ m f426924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Continuation continuation) {
        super(2, continuation);
        this.f426924e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f426924e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426923d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vq1.a aVar2 = vq1.a.f385429a;
            if (vq1.a.f385439k == null) {
                vq1.a.f385439k = Long.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_data_report_sdk_cgi_receive_task_delay, 0L));
            }
            Long l16 = vq1.a.f385439k;
            long jLongValue = l16 != null ? l16.longValue() : 0L;
            this.f426923d = 1;
            if (j1.b(jLongValue, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objJ = ((zk5.c0) obj).f445939a;
                return zk5.c0.b(objJ);
            }
            ResultKt.throwOnFailure(obj);
        }
        zk5.w wVar = this.f426924e.f426927c;
        this.f426923d = 2;
        objJ = ((zk5.k) wVar).j(this);
        if (objJ == aVar) {
            return aVar;
        }
        return zk5.c0.b(objJ);
    }
}
