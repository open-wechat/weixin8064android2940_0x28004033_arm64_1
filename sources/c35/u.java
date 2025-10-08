package c35;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.os.ResultReceiver;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.i1;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f19446e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar, String str) {
        super(1);
        this.f19445d = zVar;
        this.f19446e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.n nVar = (x25.n) state.a(x25.n.class);
        z zVar = this.f19445d;
        if (nVar != null) {
            WxRecyclerView wxRecyclerViewK = ((i1) ((oh5.n) zVar.f19458e).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA instanceof SelectContactMvvmList) {
                ((i1) ((oh5.n) zVar.f19458e).getValue()).l().setAlphabet(new String[]{"\u1f50d", "#"});
                ((SelectContactMvvmList) mvvmListA).f143245u.observe(zVar.getActivity(), new t(zVar, mvvmListA));
            }
        }
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        if (a0Var != null) {
            Intent intent = new Intent();
            intent.putExtra("KSelectUserList", ph5.n0.e0(a0Var.f419579b, ",", null, null, 0, null, null, 62, null));
            String str = this.f19446e;
            intent.putExtra("chatroomName", str);
            zVar.getActivity().setResult(-1, intent);
            Bundle bundle = new Bundle();
            bundle.putString("KSelectUserList", ph5.n0.e0(a0Var.f419579b, ",", null, null, 0, null, null, 62, null));
            bundle.putString("chatroomName", str);
            ResultReceiver resultReceiver = (ResultReceiver) ((oh5.n) zVar.f19459f).getValue();
            if (resultReceiver != null) {
                resultReceiver.b(-1, bundle);
            }
            zVar.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
