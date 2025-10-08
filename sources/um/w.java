package um;

import android.content.Intent;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMChatRoomLogStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.au;
import hl.i1;
import nt0.s1;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f374225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var) {
        super(1);
        this.f374225d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.n nVar = (x25.n) state.a(x25.n.class);
        a0 a0Var = this.f374225d;
        if (nVar != null) {
            WxRecyclerView wxRecyclerViewK = a0.K3(a0Var).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA instanceof SelectContactMvvmList) {
                a0.K3(a0Var).l().setAlphabet(new String[]{"\u1f50d", "#"});
                ((SelectContactMvvmList) mvvmListA).f143245u.observe(a0Var.getActivity(), new s(a0Var, mvvmListA));
            }
        }
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            i1 i1VarK3 = a0.K3(a0Var);
            if (i1VarK3.f262685p == null) {
                i1VarK3.f262685p = (TextView) i1VarK3.f262670a.findViewById(R.id.b5i);
            }
            i1VarK3.f262685p.setVisibility(0);
            i1 i1VarK32 = a0.K3(a0Var);
            if (i1VarK32.f262685p == null) {
                i1VarK32.f262685p = (TextView) i1VarK32.f262670a.findViewById(R.id.b5i);
            }
            i1VarK32.f262685p.setOnClickListener(new t(a0Var));
            a0.K3(a0Var).b().setDefaultHint(a0Var.getString(R.string.o5t));
            MultiSelectContactView multiSelectContactViewB = a0.K3(a0Var).b();
            if (multiSelectContactViewB != null) {
                multiSelectContactViewB.post(new v(a0Var));
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof x25.a0)) {
            String str = (String) ph5.n0.Y(((x25.a0) dVar2).f419579b, 0);
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
            if (str != null && d3VarN != null) {
                String strL = s1.l(str, a0.J3(a0Var));
                Intent intent = new Intent();
                intent.putExtra("Contact_User", str);
                intent.putExtra("Contact_RemarkName", d3VarN.F0());
                intent.putExtra("Contact_RoomNickname", strL);
                intent.putExtra("Contact_Nick", d3VarN.S0());
                intent.putExtra("Contact_RoomMember", true);
                intent.putExtra("room_name", a0.J3(a0Var));
                if (((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
                    SetLocalQQMobileEvent setLocalQQMobileEvent = new SetLocalQQMobileEvent();
                    au auVar = setLocalQQMobileEvent.f52108g;
                    auVar.f212339a = intent;
                    auVar.f212340b = str;
                    setLocalQQMobileEvent.e();
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(219L, 9L, 1L, true);
                if (d3VarN.o2()) {
                    g0Var.kvStat(10298, d3VarN.h1() + ",14");
                }
                intent.putExtra("Contact_Scene", 14);
                e2 e2Var = a0Var.f374160h;
                if (e2Var != null) {
                    intent.putExtra("Is_RoomOwner", e2Var.R0(str));
                } else {
                    kotlin.jvm.internal.o.f(intent.putExtra("Is_RoomOwner", false), "run(...)");
                }
                intent.putExtra("Contact_ChatRoomId", a0.J3(a0Var));
                if (d3.h4(a0.J3(a0Var))) {
                    OpenIMChatRoomLogStruct openIMChatRoomLogStruct = new OpenIMChatRoomLogStruct();
                    openIMChatRoomLogStruct.p(a0.J3(a0Var));
                    openIMChatRoomLogStruct.f56867e = 12L;
                    openIMChatRoomLogStruct.k();
                }
                intent.putExtra("CONTACT_INFO_UI_SOURCE", 8);
                oq4.l.j(a0Var.getActivity(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
