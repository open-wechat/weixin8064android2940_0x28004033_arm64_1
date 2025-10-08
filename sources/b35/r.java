package b35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.repairer.config.chatting.RepairerConfigStrictDuplicateGroupCheck;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class r extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f11800d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f11801e;

    /* renamed from: f, reason: collision with root package name */
    public final List f11802f;

    /* renamed from: g, reason: collision with root package name */
    public final m f11803g;

    /* renamed from: h, reason: collision with root package name */
    public fs2.c f11804h;

    /* renamed from: i, reason: collision with root package name */
    public fs2.c f11805i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11800d = oh5.h.a(k.f11759d);
        this.f11801e = oh5.h.a(new q(this));
        this.f11802f = new ArrayList();
        this.f11803g = new m();
    }

    public static final void I3(r rVar, x25.l0 l0Var) {
        rVar.getClass();
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "startRecommendChatRoom", null);
        fs2.c cVar = rVar.f11804h;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            rVar.f11804h = null;
        }
        List listB = x25.n0.f419624a.b(l0Var.f419610o, l0Var.f419609n, false);
        if (((ArrayList) listB).size() <= 1) {
            WxRecyclerView wxRecyclerViewK = rVar.K3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.x(rVar.f11803g);
                return;
            }
            return;
        }
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "startRecommendChatRoom, selectUsernameList: " + listB, null);
        fs2.t tVar = new fs2.t();
        List list = tVar.f233125q;
        if (list != null) {
            ((ArrayList) list).addAll(listB);
        }
        if (qy1.d.g().c(new RepairerConfigStrictDuplicateGroupCheck()) == 1) {
            tVar.f233110b = 15;
        } else {
            tVar.f233110b = 8;
        }
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233122n = (q3) ((oh5.n) rVar.f11800d).getValue();
        tVar.f233124p = true;
        tVar.f233121m = new j(rVar, new n(listB, rVar));
        rVar.f11804h = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(11, tVar);
    }

    public static final void J3(r rVar, x25.l0 l0Var) {
        rVar.getClass();
        m2.j("MicroMsg.SelectContactAddressBookRecommendStrictDupUIC", "startRecommendContact", null);
        fs2.c cVar = rVar.f11805i;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            rVar.f11805i = null;
        }
        p pVar = new p();
        List listB = x25.n0.f419624a.b(l0Var.f419610o, l0Var.f419609n, false);
        if (!(!((ArrayList) listB).isEmpty())) {
            WxRecyclerView wxRecyclerViewK = rVar.K3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.x(pVar);
                return;
            }
            return;
        }
        fs2.t tVar = new fs2.t();
        List list = tVar.f233125q;
        if (list != null) {
            ((ArrayList) list).addAll(listB);
        }
        tVar.f233110b = 13;
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233122n = (q3) ((oh5.n) rVar.f11800d).getValue();
        tVar.f233117i = 6;
        tVar.f233121m = new j(rVar, new o(rVar, pVar));
        tVar.f233124p = true;
        rVar.f11805i = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(11, tVar);
    }

    public final hl.i1 K3() {
        return (hl.i1) ((oh5.n) this.f11801e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        boolean booleanExtra = getIntent().getBooleanExtra("recommend_chatroom", false);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new l(this, booleanExtra));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        fs2.c cVar = this.f11804h;
        if (cVar != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar);
            this.f11804h = null;
        }
        fs2.c cVar2 = this.f11805i;
        if (cVar2 != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(cVar2);
            this.f11805i = null;
        }
    }
}
