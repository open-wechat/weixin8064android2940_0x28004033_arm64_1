package eb3;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.l0;
import f12.o2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f220105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f220105d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f220105d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        cc4.a aVarDa;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f220105d;
        AppCompatActivity activity = nVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        LinkedList linkedListC3 = ((h6) d05.z.f207384a.a(activity).a(h6.class)).C3();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : linkedListC3) {
            if (!((x64.f) obj2).f342877m) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x64.f fVar = (x64.f) it.next();
            if (fVar.f342869e || fVar.a()) {
                jb0.v vVar = (jb0.v) n0.c(jb0.v.class);
                String path = fVar.f342884t;
                kotlin.jvm.internal.o.f(path, "path");
                l0 l0VarGa = ((o2) vVar).ga(path, fVar.a());
                i1 i1Var = (i1) l0VarGa;
                i1Var.d(fVar.f342880p);
                i1Var.c(fVar.f342880p + fVar.f342879o);
                i1Var.f165556l.c(fVar.f342878n);
                i1Var.a(fVar.f342878n + fVar.f342879o);
                if (fVar.a()) {
                    ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
                    aVarDa = new cc4.w((i1) l0VarGa);
                } else {
                    aVarDa = ((o2) ((jb0.v) n0.c(jb0.v.class))).da(l0VarGa);
                }
            } else {
                ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
                aVarDa = new mn2.k(fVar);
            }
            long j16 = fVar.f342880p;
            aVarDa.f22830d = j16;
            aVarDa.f22831e = j16 + fVar.f342879o;
            aVarDa.f22827a = nVar.getResources().getDimensionPixelSize(R.dimen.f36535df);
            aVarDa.f22828b = nVar.getResources().getDimensionPixelSize(R.dimen.f36535df);
            arrayList2.add(aVarDa);
        }
        return arrayList2;
    }
}
