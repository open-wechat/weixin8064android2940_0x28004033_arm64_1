package vj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.d0;
import wq4.bs5;
import wq4.nf3;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f383430d;

    /* renamed from: e */
    public final /* synthetic */ f f383431e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f383431e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f383431e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        boolean z16;
        hi3.m mVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f383430d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di3.e eVar = u.f383474l;
            int i17 = this.f383431e.f383395a;
            this.f383430d = 1;
            eVar.getClass();
            objG = kotlinx.coroutines.l.g(p1.f293216c, new di3.d(i17, null), this);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        nf3 nf3Var = (nf3) objG;
        if (nf3Var == null || nf3Var.f405627e.isEmpty()) {
            m2.j("ShootComposingTemplateManager", "load data failed", null);
            return f0.f319900a;
        }
        Object obj2 = u.f383469g;
        f fVar = this.f383431e;
        synchronized (obj2) {
            Map map = u.f383471i;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Integer num = new Integer(nf3Var.f405628f);
            long jIntValue = jCurrentTimeMillis + (((num.intValue() != 0 ? num : null) != null ? r3.intValue() : 300) * 1000);
            LinkedList<bs5> tabs = nf3Var.f405627e;
            kotlin.jvm.internal.o.f(tabs, "tabs");
            ArrayList arrayList = new ArrayList(d0.q(tabs, 10));
            for (bs5 bs5Var : tabs) {
                long j16 = bs5Var.f395903d;
                String tab_name = bs5Var.f395904e;
                kotlin.jvm.internal.o.f(tab_name, "tab_name");
                hi3.m mVar2 = fVar.f383396b;
                if (bs5Var.f395906g == 3) {
                    mVar = mVar2;
                    z16 = true;
                } else {
                    z16 = false;
                    mVar = mVar2;
                }
                arrayList.add(new hi3.q(j16, tab_name, mVar, z16));
            }
            ((HashMap) map).put(fVar, new e(jIntValue, arrayList));
        }
        return f0.f319900a;
    }
}
