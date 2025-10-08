package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f11685d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f11686e;

    /* renamed from: f, reason: collision with root package name */
    public fs2.c f11687f;

    /* renamed from: g, reason: collision with root package name */
    public fs2.c f11688g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11685d = oh5.h.a(t.f11818d);
        this.f11686e = oh5.h.a(new z(this));
    }

    public static final void I3(a0 a0Var, x25.l0 l0Var) {
        a0Var.getClass();
        m2.j("MicroMsg.SelectContactRecommendUIC", "startRecommendChatRoom", null);
        fs2.c cVar = a0Var.f11687f;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            a0Var.f11687f = null;
        }
        w wVar = new w();
        List listB = x25.n0.f419624a.b(l0Var.f419610o, l0Var.f419609n, false);
        if (!(!((ArrayList) listB).isEmpty())) {
            WxRecyclerView wxRecyclerViewK = a0Var.K3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.x(wVar);
                return;
            }
            return;
        }
        fs2.t tVar = new fs2.t();
        ((ArrayList) tVar.f233125q).addAll(listB);
        tVar.f233110b = 8;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233122n = (q3) ((oh5.n) a0Var.f11685d).getValue();
        tVar.f233117i = 3;
        tVar.f233124p = true;
        tVar.f233121m = new s(a0Var, new v(a0Var, wVar));
        a0Var.f11687f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(11, tVar);
    }

    public static final void J3(a0 a0Var, x25.l0 l0Var) {
        a0Var.getClass();
        m2.j("MicroMsg.SelectContactRecommendUIC", "startRecommendContact", null);
        fs2.c cVar = a0Var.f11688g;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            a0Var.f11688g = null;
        }
        y yVar = new y();
        List listB = x25.n0.f419624a.b(l0Var.f419610o, l0Var.f419609n, false);
        if (!(!((ArrayList) listB).isEmpty())) {
            WxRecyclerView wxRecyclerViewK = a0Var.K3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.x(yVar);
                return;
            }
            return;
        }
        fs2.t tVar = new fs2.t();
        ((ArrayList) tVar.f233125q).addAll(listB);
        tVar.f233110b = 13;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233122n = (q3) ((oh5.n) a0Var.f11685d).getValue();
        tVar.f233117i = 6;
        tVar.f233121m = new s(a0Var, new x(a0Var, yVar));
        tVar.f233124p = true;
        a0Var.f11688g = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(11, tVar);
    }

    public final hl.i1 K3() {
        return (hl.i1) ((oh5.n) this.f11686e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        boolean booleanExtra = getIntent().getBooleanExtra("recommend_chatroom", false);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new u(this, booleanExtra));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        fs2.c cVar = this.f11687f;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            this.f11687f = null;
        }
        fs2.c cVar2 = this.f11688g;
        if (cVar2 != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar2);
            this.f11688g = null;
        }
    }
}
