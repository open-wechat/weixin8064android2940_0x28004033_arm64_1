package e45;

import androidx.appcompat.app.AppCompatActivity;
import b45.u5;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.wework.api.IWWAPI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import nt0.n8;
import p53.s1;
import r53.i3;
import rg0.j1;
import wq4.uv2;

/* loaded from: classes7.dex */
public final class d1 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3(i8 i8Var, IWWAPI.WWAppType wwAppType) {
        String strV0;
        kotlin.jvm.internal.o.g(wwAppType, "wwAppType");
        LinkedList linkedList = new LinkedList();
        if (i8Var != null) {
            linkedList.add(i8Var);
            strV0 = i8Var.V0();
        } else {
            strV0 = "";
        }
        if (x8.L0(linkedList)) {
            m2.e("SendToWeWorkUIC", "doForwardToWeWorkInChattingScene: selectItems is empty", null);
            return;
        }
        d3 d3VarQ = ((o3) n8.b().r()).q(strV0);
        if (d3VarQ == null) {
            d3VarQ = ((o3) n8.b().r()).q(tf1.a.a());
        }
        dc.t(getContext(), d3VarQ, linkedList, d3.E4(strV0), wwAppType, 1);
    }

    public final void J3(String str, IWWAPI.WWAppType wwAppType) {
        kotlin.jvm.internal.o.g(wwAppType, "wwAppType");
        if (str == null) {
            m2.s("SendToWeWorkUIC", "doForwardToWeWork: msgContent is Null", null);
            return;
        }
        uv2 uv2Var = new uv2();
        uv2Var.f412001d = String.valueOf(kc.c());
        uv2Var.f412002e = 49;
        Charset charsetForName = Charset.forName(rv.f32703b);
        kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
        byte[] bytes = str.getBytes(charsetForName);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        uv2Var.f412003f = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        ArrayList arrayList = new ArrayList();
        arrayList.add(uv2Var);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d35.o) d05.z.f207384a.a(activity).a(d35.o.class)).I3();
        ((u5) s1.a()).aa(getActivity(), dc.c(wwAppType), arrayList, new c1(this));
    }

    public final void K3(List list, IWWAPI.WWAppType wwAppType, int i16) {
        kotlin.jvm.internal.o.g(wwAppType, "wwAppType");
        if (list == null || list.isEmpty()) {
            return;
        }
        String strV0 = ((i8) list.get(0)).V0();
        d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(strV0);
        if (d3VarQ == null) {
            d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(tf1.a.a());
        }
        dc.t(getContext(), d3VarQ, list, d3.E4(strV0), wwAppType, i16);
    }

    public final void L3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        dc.r(getActivity(), getString(R.string.ifb), dc.d(action.f428831b));
    }
}
