package ba2;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import qb2.w6;
import wq4.fg1;
import wq4.u11;

/* loaded from: classes3.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f13860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0 f13861f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(m82.h hVar, Continuation continuation, w0 w0Var) {
        super(2, continuation);
        this.f13860e = hVar;
        this.f13861f = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f13860e, continuation, this.f13861f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13859d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u11 u11Var = (u11) ((m82.i) this.f13860e).f303345b;
            m2.j("FinderLivePkGiftSelectPanelWidget", "indicator_parameter_list origin size: " + u11Var.getList(1).size(), null);
            int size = u11Var.getList(1).size();
            w0 w0Var = this.f13861f;
            if (size > 0) {
                LinkedList<com.tencent.mm.protobuf.g> list = u11Var.getList(1);
                kotlin.jvm.internal.o.f(list, "getIndicator_parameter_list(...)");
                ArrayList arrayList = new ArrayList();
                for (com.tencent.mm.protobuf.g gVar : list) {
                    fg1 fg1Var = new fg1();
                    try {
                        fg1Var.parseFrom(gVar.f181696a);
                    } catch (IOException unused) {
                    }
                    z52.h hVarE = w6.f335063a.e(fg1Var.getString(0));
                    ga2.g gVar2 = hVarE != null ? new ga2.g(hVarE) : null;
                    if (gVar2 != null) {
                        arrayList.add(gVar2);
                    }
                }
                List listD0 = ph5.n0.D0(arrayList, new u0());
                m2.j("FinderLivePkGiftSelectPanelWidget", "indicator_parameter_list after size: " + listD0.size(), null);
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                q0 q0Var = new q0(w0Var, listD0, null);
                this.f13859d = 1;
                if (kotlinx.coroutines.l.g(f3Var, q0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
                f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
                r0 r0Var = new r0(w0Var, null);
                this.f13859d = 2;
                if (kotlinx.coroutines.l.g(f3Var2, r0Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
