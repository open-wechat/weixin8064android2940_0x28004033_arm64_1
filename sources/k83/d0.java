package k83;

import android.content.res.Resources;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import java.util.List;

/* loaded from: classes12.dex */
public final class d0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkControlIconLayout f287342e;

    public d0(a1 a1Var, MultiTalkControlIconLayout multiTalkControlIconLayout) {
        this.f287341d = a1Var;
        this.f287342e = multiTalkControlIconLayout;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        List list = (List) obj;
        jt.s0 s0Var = (jt.s0) bv4.n0.c(jt.s0.class);
        kotlin.jvm.internal.o.d(list);
        boolean zGa = ((jk.g) s0Var).ga(list);
        a1 a1Var = this.f287341d;
        a1Var.G = zGa;
        com.tencent.mm.plugin.multitalk.model.e3.ga().f342963o.getClass();
        jt.r0 r0VarFa = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).fa();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "speaker audio list changed: " + a1Var.G + ", " + r0VarFa, null);
        a1Var.H.a();
        int i16 = r0VarFa.f284104a;
        if (i16 == 2 && r0VarFa.f284106c == 3) {
            return;
        }
        this.f287342e.c(i16 == 1, a1Var.G, r0VarFa.f284105b);
    }
}
