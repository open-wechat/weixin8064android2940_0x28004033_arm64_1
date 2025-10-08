package um;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.RoomSpecialFollowMemberManagerUI;
import com.tencent.mm.chatroom.ui.preference.StillNotifyMessagePreference;
import com.tencent.mm.chatroom.ui.s6;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.b2;
import nt0.s1;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class m extends h {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f374197n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f374198o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f374199p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f374200q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374197n = oh5.h.a(new j(this));
        this.f374198o = oh5.h.a(new l(this));
        this.f374199p = oh5.h.a(new k(this));
        this.f374200q = oh5.h.a(new i(this));
    }

    @Override // um.h
    public void B3(boolean z16) {
        super.B3(z16);
        if (this.f374181d != null) {
            if (K3().getBoolean("room_placed_to_the_top", false)) {
                ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).ga(false, Q3(), true);
            } else {
                ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).ga(false, Q3(), false);
            }
        }
    }

    @Override // um.h
    public e2 E3() {
        return ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(Q3());
    }

    @Override // um.h
    public boolean F3() {
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strQ3 = Q3();
        ((hw.a) iVar).getClass();
        return s1.y(strQ3);
    }

    @Override // um.h
    public boolean G3() {
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        d3 d3Var = this.f374181d;
        return q3VarGa.M(d3Var != null ? d3Var.h1() : null);
    }

    @Override // um.h
    public String I3() {
        return Q3();
    }

    @Override // um.h
    public String L3() {
        return "MicroMsg.ChatRoomOperationUIC";
    }

    @Override // um.h
    public boolean O3(String str, e2 e2Var) {
        return e2Var != null && super.O3(str, e2Var);
    }

    public final String Q3() {
        return (String) ((oh5.n) this.f374197n).getValue();
    }

    public final void R3(boolean z16) {
        ((com.tencent.mm.ui.base.preference.h0) J3()).m("room_special_follow_member", z16);
        if (z16) {
            return;
        }
        ((Boolean) ((oh5.n) this.f374200q).getValue()).booleanValue();
    }

    public final void S3(boolean z16) {
        StillNotifyMessagePreference stillNotifyMessagePreference;
        ((com.tencent.mm.ui.base.preference.h0) J3()).m("room_still_notify_message", z16);
        if (z16 || (stillNotifyMessagePreference = (StillNotifyMessagePreference) ((oh5.n) this.f374198o).getValue()) == null) {
            return;
        }
        iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
        String strQ3 = Q3();
        ((hw.a) iVar).getClass();
        boolean zJ = s1.J(strQ3);
        iw.i iVar2 = (iw.i) bv4.n0.c(iw.i.class);
        String strQ32 = Q3();
        ((hw.a) iVar2).getClass();
        boolean zI = s1.I(strQ32);
        iw.i iVar3 = (iw.i) bv4.n0.c(iw.i.class);
        String strQ33 = Q3();
        ((hw.a) iVar3).getClass();
        boolean zH = s1.H(strQ33);
        LinkedList linkedList = (LinkedList) ((oh5.n) this.f374199p).getValue();
        int i16 = 0;
        boolean z17 = (linkedList != null ? linkedList.size() : 0) > 0;
        String string = null;
        m2.j("MicroMsg.ChatRoomOperationUIC", "ChatroomMuteRefine: needNotifyAtMe: " + zJ + ", needNotifyAtAll: " + zI + ", needNotifyAnnouncement: " + zH + ", watchMembers: " + z17, null);
        if (zJ || zI || zH || z17) {
            ArrayList arrayList = new ArrayList();
            if (zJ) {
                String string2 = getActivity().getString(R.string.f48691o60);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                arrayList.add(string2);
            }
            if (zI) {
                String string3 = getActivity().getString(R.string.o5z);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                arrayList.add(string3);
            }
            if (zH) {
                String string4 = getActivity().getString(R.string.f48693o62);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                arrayList.add(string4);
            }
            StringBuilder sb6 = new StringBuilder();
            if (z17) {
                sb6.append(getActivity().getString(R.string.o5w));
                if (zJ || zI || zH) {
                    sb6.insert(0, getActivity().getString(R.string.o5y));
                    StringBuilder sb7 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    int i17 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        sb7.append((String) next);
                        if (i17 < arrayList.size() - 1) {
                            sb7.append(getActivity().getString(R.string.iiq));
                        }
                        i17 = i18;
                        i16 = 0;
                    }
                    sb6.insert(i16, (CharSequence) sb7);
                } else {
                    string = sb6.toString();
                }
            } else if (!arrayList.isEmpty()) {
                sb6.append(getActivity().getString(R.string.f48692o61));
                StringBuilder sb8 = new StringBuilder();
                Iterator it5 = arrayList.iterator();
                int i19 = 0;
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sb8.append((String) next2);
                    if (i19 == arrayList.size() - 2) {
                        sb8.append(getActivity().getString(R.string.o5y));
                    } else if (i19 < arrayList.size() - 1) {
                        sb8.append(getActivity().getString(R.string.iiq));
                    }
                    i19 = i26;
                }
                sb6.insert(0, (CharSequence) sb8);
            }
            String string5 = sb6.toString();
            m2.j("MicroMsg.ChatRoomOperationUIC", "StillNotify Desc: " + string5 + ", " + zJ + ", " + zI + ", " + zH + ", " + z17, null);
            string = string5;
        }
        stillNotifyMessagePreference.L = string;
        stillNotifyMessagePreference.T();
    }

    public final void T3(boolean z16, boolean z17) {
        m2.j("MicroMsg.ChatRoomOperationUIC", "updateStillNotifyMessagePreference: " + z16 + ", " + z17, null);
        if (d3.A4(Q3())) {
            s6 s6Var = RoomSpecialFollowMemberManagerUI.f60918v;
            if (!(!(x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("WeComWatchMemberEntry"), 0) == 1) && b2.C(Q3()))) {
                if (z17) {
                    R3(true);
                    S3(true);
                    return;
                }
                M3(!z16);
                if (z16) {
                    M3(false);
                    if (K3().getBoolean("room_set_to_conv_box", false)) {
                        R3(false);
                        S3(true);
                    } else {
                        R3(true);
                        S3(false);
                    }
                } else {
                    M3(true);
                    R3(true);
                    S3(true);
                }
                if (s1.v()) {
                    return;
                }
                m2.s("MicroMsg.ChatRoomOperationUIC", "ChatroomMuteRefine: not enable, should not show!", null);
                S3(true);
                return;
            }
        }
        M3(true);
        R3(true);
        S3(true);
    }
}
