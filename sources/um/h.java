package um;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ChatBoxGroupActionStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingConvBoxGuide;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxChatSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.MMPAGView;
import nt0.b2;
import nt0.s1;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class h extends UIComponent {

    /* renamed from: d */
    public d3 f374181d;

    /* renamed from: e */
    public final oh5.g f374182e;

    /* renamed from: f */
    public final oh5.g f374183f;

    /* renamed from: g */
    public final oh5.g f374184g;

    /* renamed from: h */
    public final oh5.g f374185h;

    /* renamed from: i */
    public boolean f374186i;

    /* renamed from: m */
    public final SharedPreferences.OnSharedPreferenceChangeListener f374187m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374182e = oh5.h.a(new g(activity));
        this.f374183f = oh5.h.a(new e(activity));
        this.f374184g = oh5.h.a(new f(this));
        this.f374185h = oh5.h.a(new c(this));
        this.f374187m = new b(this);
    }

    public void B3(boolean z16) {
        boolean z17 = K3().getBoolean("room_placed_to_the_top", false);
        m2.j(L3(), "changePlacedTop() called isCurInPlaceTop:%s isNeedModContact:%s", Boolean.valueOf(z17), Boolean.valueOf(z16));
        d3 d3Var = this.f374181d;
        if (d3Var != null) {
            if (z17) {
                b2.q0(d3Var.h1(), true, z16);
                if (K3().getBoolean("room_set_to_conv_box", false)) {
                    m2.j(L3(), "changePlacedTop() unset convBox", null);
                    D3(Boolean.FALSE, false);
                }
            } else {
                b2.y0(d3Var.h1(), true, z16);
            }
            qm.d dVar = z17 ? qm.d.f338058f : qm.d.f338057e;
            qm.e eVar = qm.e.f338061a;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            eVar.b(strH1, dVar, qm.b.f338048e);
            L3();
        }
    }

    public void C3() {
        D3(null, true);
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strI3 = I3();
        ((hw.a) iVar).getClass();
        boolean zY = s1.y(strI3);
        ChatBoxGroupActionStruct chatBoxGroupActionStruct = new ChatBoxGroupActionStruct();
        chatBoxGroupActionStruct.f52879d = chatBoxGroupActionStruct.b("roomUsername", I3(), true);
        chatBoxGroupActionStruct.f52880e = zY ? 1L : 0L;
        chatBoxGroupActionStruct.k();
    }

    public void D3(Boolean bool, boolean z16) {
        String str;
        m2.j(L3(), "dealSetToConvBox preSetValue:%s isNeedModContact:%s", bool, Boolean.valueOf(z16));
        if (bool != null) {
            K3().edit().putBoolean("room_set_to_conv_box", bool.booleanValue()).apply();
        }
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(I3());
        if (p3VarP == null) {
            p3VarP = new p3(I3());
            ((u1) ((i3) j1.s(i3.class))).ga().I(p3VarP);
        }
        e2 e2VarE3 = E3();
        if (O3(w1.s(), e2VarE3)) {
            if (!K3().getBoolean("room_set_to_conv_box", false)) {
                iw.j jVar = (iw.j) bv4.n0.c(iw.j.class);
                String strI3 = I3();
                boolean z17 = !(this instanceof z0);
                k05.c cVar = (k05.c) jVar;
                cVar.getClass();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strI3, true);
                if (d3VarN != null) {
                    if (d3.E4(d3VarN.h1())) {
                        d3VarN.k3(false);
                    } else {
                        d3VarN.b2(d3VarN.g1() & (-129));
                        d3VarN.k3(false);
                    }
                    s1.K(strI3, e2VarE3, 0, d3VarN, z16, z17);
                    cVar.Ka(p3VarP);
                    m2.j("MicroMsg.ConvBoxConversationService", "setToConvBox isNeedModContact:%s conversation:%s, del from conv box :%s %s", Boolean.valueOf(z16), strI3, Boolean.valueOf(d3VarN.y2()), p3VarP.Z0());
                    return;
                }
                return;
            }
            boolean z18 = K3().getBoolean("room_placed_to_the_top", false);
            boolean z19 = z16 && !z18;
            iw.j jVar2 = (iw.j) bv4.n0.c(iw.j.class);
            String strI32 = I3();
            boolean z26 = !(this instanceof z0);
            k05.c cVar2 = (k05.c) jVar2;
            cVar2.getClass();
            d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(strI32, true);
            if (d3VarN2 != null) {
                if (d3.E4(d3VarN2.h1())) {
                    d3VarN2.k3(true);
                    str = "MicroMsg.ConvBoxConversationService";
                } else {
                    str = "MicroMsg.ConvBoxConversationService";
                    d3VarN2.b2(d3VarN2.g1() | 128);
                    d3VarN2.k3(false);
                }
                d3VarN2.setType(d3VarN2.getType() & (-2049));
                s1.K(strI32, e2VarE3, 1, d3VarN2, z19, z26);
                cVar2.Ca(p3VarP, false, true);
                m2.j(str, "conversation:%s , add to conv box :%s %s", strI32, Boolean.TRUE, p3VarP.Z0());
            }
            if (z18) {
                m2.j(L3(), "dealSetToConvBox() closePlacedTop by set to convbox", null);
                L3();
                K3().edit().putBoolean("room_placed_to_the_top", false).commit();
                B3(true);
                ((u1) ((i3) j1.s(i3.class))).ga().p(I3());
                E3();
            }
            boolean z27 = qy1.d.g().c(new RepairerConfigChattingConvBoxGuide()) == 1;
            boolean z28 = K3().getBoolean("is_show_conv_box_guide", false);
            if (z27 || !z28) {
                AppCompatActivity activity = getActivity();
                String strI33 = I3();
                ChatBoxGroupActionStruct chatBoxGroupActionStruct = new ChatBoxGroupActionStruct();
                chatBoxGroupActionStruct.f52879d = chatBoxGroupActionStruct.b("roomUsername", strI33, true);
                chatBoxGroupActionStruct.f52880e = 2L;
                chatBoxGroupActionStruct.k();
                i1 i1Var = new i1((Context) activity, 1, false);
                View viewInflate = View.inflate(activity, R.layout.a2u, null);
                Button button = (Button) viewInflate.findViewById(R.id.cil);
                TextView textView = (TextView) viewInflate.findViewById(R.id.cim);
                MMPAGView mMPAGView = (MMPAGView) viewInflate.findViewById(R.id.cin);
                mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxChatSwitch()) == 1);
                mMPAGView.k(activity.getAssets(), "conv_box_guide_navigation.pag");
                mMPAGView.setRepeatCount(0);
                mMPAGView.g();
                button.setOnClickListener(new vm.b(i1Var));
                textView.setOnClickListener(new vm.c(i1Var, activity, strI33));
                i1Var.f198461i = new vm.d(i1Var, viewInflate);
                i1Var.f198453d = new vm.e(mMPAGView);
                i1Var.e(true);
                i1Var.u();
                K3().edit().putBoolean("is_show_conv_box_guide", true).apply();
            }
        }
    }

    public e2 E3() {
        return null;
    }

    public abstract boolean F3();

    public abstract boolean G3();

    public abstract String I3();

    public final com.tencent.mm.ui.base.preference.r J3() {
        return (com.tencent.mm.ui.base.preference.r) ((oh5.n) this.f374183f).getValue();
    }

    public final SharedPreferences K3() {
        return (SharedPreferences) ((oh5.n) this.f374182e).getValue();
    }

    public abstract String L3();

    public void M3(boolean z16) {
        ((com.tencent.mm.ui.base.preference.h0) J3()).m("room_set_to_conv_box", z16);
    }

    public final void N3() {
        L3();
        if (((CheckBoxPreference) ((oh5.n) this.f374185h).getValue()) != null) {
            d3 d3Var = this.f374181d;
            if (d3Var != null) {
                boolean zG3 = G3();
                K3().edit().putBoolean("room_placed_to_the_top", zG3).commit();
                m2.j(L3(), "updatePlaceTop() isContactPlaceTop:%s username:%s", Boolean.valueOf(zG3), d3Var.h1());
            } else {
                K3().edit().putBoolean("room_placed_to_the_top", false).commit();
                m2.j(L3(), "updatePlaceTop() to false no contact", null);
            }
        }
        L3();
        if (((CheckBoxPreference) ((oh5.n) this.f374184g).getValue()) != null) {
            if (this.f374181d == null) {
                K3().edit().putBoolean("room_set_to_conv_box", false).commit();
                return;
            }
            boolean zF3 = F3();
            m2.j(L3(), "updateConvBox() isInConv:%s", Boolean.valueOf(zF3));
            K3().edit().putBoolean("room_set_to_conv_box", zF3).commit();
        }
    }

    public boolean O3(String str, e2 e2Var) {
        return !x8.K0(str);
    }

    public final void P3(boolean z16) {
        m2.j(L3(), "reportMuteAndConvBoxExpose isMute:" + z16, null);
        if (((com.tencent.mm.ui.base.preference.h0) J3()).q("room_set_to_conv_box")) {
            ((rd5.t0) rd5.t0.f344539d).g(new d(this));
        }
        if (this.f374186i) {
            return;
        }
        this.f374186i = true;
        ChatBoxGroupActionStruct chatBoxGroupActionStruct = new ChatBoxGroupActionStruct();
        chatBoxGroupActionStruct.f52879d = chatBoxGroupActionStruct.b("roomUsername", I3(), true);
        chatBoxGroupActionStruct.f52880e = 12;
        chatBoxGroupActionStruct.f52881f = z16 ? 1L : 0L;
        chatBoxGroupActionStruct.k();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (m2.k()) {
            K3().registerOnSharedPreferenceChangeListener(this.f374187m);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        if (m2.k()) {
            K3().unregisterOnSharedPreferenceChangeListener(this.f374187m);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f374186i = false;
    }
}
