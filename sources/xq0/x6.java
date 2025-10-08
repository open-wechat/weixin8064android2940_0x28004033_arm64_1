package xq0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.ui.ad;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426821d = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x6(this.f426821d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x6 x6Var = (x6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List listQ0;
        boolean z16;
        TabLayout tabLayout;
        Object next;
        ir0.d0 d0Var;
        boolean z17;
        TabLayout tabLayout2;
        gj3.c centerComponent;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ir0.n nVar = this.f426821d.D1;
        if (nVar != null) {
            fj3.u uVar = nVar.f272131e;
            View viewA = (uVar == null || (centerComponent = uVar.getCenterComponent()) == null) ? null : centerComponent.a();
            ir0.c cVar = viewA instanceof ir0.c ? (ir0.c) viewA : null;
            if (cVar != null) {
                ir0.i iVar = cVar.f272074e;
                synchronized (iVar.f272120f) {
                    listQ0 = ph5.n0.Q0(iVar.f272123i);
                }
                if (!(!listQ0.isEmpty()) || (z17 = cVar.f272079m)) {
                    if (listQ0.isEmpty() && (z16 = cVar.f272079m) && z16 && (tabLayout = cVar.f272075f) != null) {
                        List list = cVar.f272078i;
                        int i16 = cVar.f272080n;
                        list.remove(i16);
                        ir0.f0 f0Var = cVar.f272076g;
                        if (f0Var != null) {
                            f0Var.notifyDataSetChanged();
                        }
                        tabLayout.o(i16);
                        tabLayout.s(tabLayout.getSelectedTabPosition(), 0.0f, false, true);
                        cVar.f272079m = false;
                    }
                } else if (!z17 && (tabLayout2 = cVar.f272075f) != null) {
                    String string = cVar.getContext().getString(R.string.o8k);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    hi3.q qVar = new hi3.q(-1L, string, new hi3.m(null, null, null), true);
                    List list2 = cVar.f272078i;
                    int i17 = cVar.f272080n;
                    list2.add(i17, qVar);
                    ir0.f0 f0Var2 = cVar.f272076g;
                    if (f0Var2 != null) {
                        f0Var2.notifyDataSetChanged();
                    }
                    View viewInflate = ad.b(cVar.getContext()).inflate(R.layout.f45435dk2, (ViewGroup) null);
                    ((TextView) viewInflate.findViewById(R.id.qoy)).setText(qVar.f261972b);
                    viewInflate.setTag(Long.valueOf(qVar.f261971a));
                    ea.i iVarL = tabLayout2.l();
                    iVarL.f219940f = viewInflate;
                    iVarL.g();
                    tabLayout2.c(iVarL, i17, tabLayout2.f26172d.isEmpty());
                    tabLayout2.s(tabLayout2.getSelectedTabPosition(), 0.0f, false, true);
                    cVar.f272079m = true;
                }
                ir0.f0 f0Var3 = cVar.f272076g;
                if (f0Var3 != null) {
                    Iterator it = f0Var3.f272108e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((hi3.q) next).f261974d) {
                            break;
                        }
                    }
                    hi3.q qVar2 = (hi3.q) next;
                    if (qVar2 != null) {
                        ir0.e0 e0Var = (ir0.e0) ((LinkedHashMap) f0Var3.f272111h).get(Long.valueOf(qVar2.f261971a));
                        if (e0Var != null && (d0Var = e0Var.f272100a) != null) {
                            kotlinx.coroutines.l.d(d0Var.f272088d, null, null, new ir0.c0(d0Var, null), 3, null);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
