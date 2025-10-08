package xk2;

import ah0.v;
import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import qd2.i0;
import qd2.m0;
import sf2.j5;
import wq4.ts5;
import zd2.c6;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f424415d;

    /* renamed from: e, reason: collision with root package name */
    public int f424416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f424417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tb2.e f424418g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ts5 f424419h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, tb2.e eVar2, ts5 ts5Var, Continuation continuation) {
        super(2, continuation);
        this.f424417f = eVar;
        this.f424418g = eVar2;
        this.f424419h = ts5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f424417f, this.f424418g, this.f424419h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424416e;
        tb2.e eVar = this.f424418g;
        e eVar2 = this.f424417f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Activity activity = eVar2.f424420a;
            r3 r3VarG = r3.g(activity, activity.getString(R.string.f46576zq), false, 3, null);
            o0 o0Var = p1.f293216c;
            c cVar = new c(eVar2, eVar, this.f424419h, null);
            this.f424415d = r3VarG;
            this.f424416e = 1;
            Object objG = kotlinx.coroutines.l.g(o0Var, cVar, this);
            if (objG == aVar) {
                return aVar;
            }
            r3Var = r3VarG;
            obj = objG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (r3) this.f424415d;
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        List listA = ((c6) eVar.a(c6.class)).f443652o.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            j5 j5Var = (j5) obj2;
            if ((j5Var instanceof i0) || ((j5Var instanceof m0) && ((m0) j5Var).f335606v.getInteger(43) != 10)) {
                arrayList.add(obj2);
            }
        }
        if (lVar != null) {
            eVar2.f424423d.clear();
            eVar2.f424423d.addAll(arrayList);
            j jVar = eVar2.f424424e;
            if (jVar != null) {
                v.V(new h(jVar));
            }
        }
        r3Var.dismiss();
        return f0.f319900a;
    }
}
