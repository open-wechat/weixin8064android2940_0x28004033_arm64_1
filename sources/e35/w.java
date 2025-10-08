package e35;

import android.content.Intent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.i1;
import oh5.f0;
import pb3.u0;
import ph5.n0;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f218351d;

    /* renamed from: e */
    public final /* synthetic */ String f218352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, String str) {
        super(1);
        this.f218351d = zVar;
        this.f218352e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.n nVar = (x25.n) state.a(x25.n.class);
        z zVar = this.f218351d;
        if (nVar != null) {
            WxRecyclerView wxRecyclerViewK = ((i1) ((oh5.n) zVar.f218356e).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = u0.a(wxRecyclerViewK);
            if (mvvmListA instanceof SelectContactMvvmList) {
                ((i1) ((oh5.n) zVar.f218356e).getValue()).l().setAlphabet(new String[]{"\u1f50d", "#"});
                ((SelectContactMvvmList) mvvmListA).f143245u.observe(zVar.getActivity(), new v(zVar, mvvmListA));
            }
        }
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("Select_Contact", n0.e0(a0Var.f419579b, ",", null, null, 0, null, null, 62, null));
            intent.putExtra("chatroomName", this.f218352e);
            zVar.getActivity().setResult(-1, intent);
            zVar.getActivity().finish();
        }
        return f0.f319900a;
    }
}
