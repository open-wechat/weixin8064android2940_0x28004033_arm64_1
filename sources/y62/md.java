package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class md implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f431254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.g f431255e;

    public md(xd xdVar, oh5.g gVar) {
        this.f431254d = xdVar;
        this.f431255e = gVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public final Object emit(Object obj, Continuation continuation) {
        boolean z16 = obj instanceof qb2.fd;
        oh5.f0 f0Var = oh5.f0.f319900a;
        xd xdVar = this.f431254d;
        if (z16 && (obj instanceof qb2.id)) {
            oh5.g gVar = this.f431255e;
            wc wcVar = (wc) gVar.getValue();
            qb2.fd fdVar = (qb2.fd) obj;
            String strE = fdVar.e();
            if (strE == null) {
                strE = "";
            }
            qb2.id msg = (qb2.id) obj;
            wcVar.getClass();
            kotlin.jvm.internal.o.g(msg, "msg");
            if (kotlin.jvm.internal.o.b(wcVar.f432060a, strE) && wcVar.f432062c == msg.n() && wcVar.f432061b == msg.q() && wcVar.f432063d == msg.f()) {
                String str = xdVar.f432146m;
                StringBuilder sb6 = new StringBuilder("LiveDanmaku_step3_0 updateCommentDanmakuMsg ");
                sb6.append(obj.hashCode());
                sb6.append(", ");
                qb2.fd fdVar2 = (qb2.fd) obj;
                sb6.append(fdVar2.j());
                sb6.append(",seq:");
                sb6.append(fdVar2.l());
                sb6.append(" same with last!");
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                wc wcVar2 = (wc) gVar.getValue();
                String strE2 = fdVar2.e();
                wcVar2.a(strE2 != null ? strE2 : "", (qb2.id) obj);
                return f0Var;
            }
            wc wcVar3 = (wc) gVar.getValue();
            String strE3 = fdVar.e();
            wcVar3.a(strE3 != null ? strE3 : "", msg);
            String str2 = xdVar.f432146m;
            StringBuilder sb7 = new StringBuilder("LiveDanmaku_step3_0 updateCommentDanmakuMsg ");
            sb7.append(obj.hashCode());
            sb7.append(',');
            qb2.fd fdVar3 = (qb2.fd) obj;
            sb7.append(fdVar3.j());
            sb7.append(",seq:");
            sb7.append(fdVar3.l());
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
            yj2.u uVar = xdVar.f432150q;
            if (uVar != null) {
                uVar.c(obj);
            }
        } else if (obj instanceof yd2.c) {
            String str3 = xdVar.f432146m;
            StringBuilder sb8 = new StringBuilder("LiveDanmaku_step3_0 updateBoxDanmakuMsg ");
            yd2.c cVar = (yd2.c) obj;
            sb8.append(cVar.hashCode());
            sb8.append(',');
            sb8.append(cVar.j());
            sb8.append(",seq:");
            sb8.append(cVar.e());
            com.tencent.mm.sdk.platformtools.m2.j(str3, sb8.toString(), null);
            yj2.u uVar2 = xdVar.f432150q;
            if (uVar2 != null) {
                uVar2.c(obj);
            }
        }
        return f0Var;
    }
}
