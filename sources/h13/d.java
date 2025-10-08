package h13;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import qo4.o1;
import x25.a0;
import x25.l0;
import xp4.h1;
import xp4.j1;
import xp4.l1;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f258053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f258053d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null && (str = (String) n0.Y(a0Var.f419579b, 0)) != null) {
            e eVar = this.f258053d;
            if (eVar.f258056f) {
                g0 g0Var = g0.INSTANCE;
                String str2 = eVar.f258054d;
                g0Var.c(27809, 2, str2, str2, str, eVar.f258055e, Long.valueOf(System.currentTimeMillis()), 12);
            } else {
                g0 g0Var2 = g0.INSTANCE;
                String str3 = eVar.f258054d;
                g0Var2.c(27809, 2, str3, str3, str, eVar.f258055e, Long.valueOf(System.currentTimeMillis()), 10);
            }
            o1 o1Var = (o1) bv4.n0.c(o1.class);
            Activity context = eVar.getContext();
            String string = eVar.getActivity().getString(R.string.hqg);
            c cVar = new c(eVar, str);
            j1 j1Var = (j1) o1Var;
            j1Var.getClass();
            h1 h1Var = new h1(context);
            h1Var.l(str);
            com.tencent.mm.ui.widget.dialog.a aVar = h1Var.f425979b.f198396b;
            aVar.f198318b0 = true;
            aVar.X = 20;
            aVar.Y = 20;
            h1Var.f425981d = string;
            h1Var.a(new l1(j1Var, cVar));
            h1Var.k();
        }
        return f0.f319900a;
    }
}
