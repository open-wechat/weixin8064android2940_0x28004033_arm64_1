package com.tencent.mm.plugin.finder.live.viewmodel;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostUI;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.LinkedList;
import java.util.List;
import qb2.nc;
import wq4.a22;
import wq4.du0;
import wq4.m86;
import wq4.ny2;
import wq4.xu0;
import wq4.zw2;
import wq4.zy2;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f110520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f110521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMedia f110522f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(tb2.e eVar, a1 a1Var, FinderMedia finderMedia) {
        super(1);
        this.f110520d = eVar;
        this.f110521e = a1Var;
        this.f110522f = finderMedia;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        LinkedList linkedList;
        a22 a22Var;
        zy2 zy2Var;
        du0 du0Var;
        tb2.e eVar = this.f110520d;
        int i17 = ((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).d() ? 0 : ((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444032e;
        LinkedList linkedList2 = new LinkedList();
        if (ah0.v.y(((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444032e, 1)) {
            linkedList2.addAll(md2.k4.f304092a.r0(((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444031d));
        }
        LinkedList linkedList3 = new LinkedList();
        if (ah0.v.y(i17, 4)) {
            linkedList3.addAll(((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444035h);
        }
        LinkedList linkedList4 = new LinkedList();
        if (ah0.v.y(i17, 2)) {
            linkedList4.addAll(((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444034g);
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).n5(((zd2.v0) eVar.a(zd2.v0.class)).f444195p & (-257));
        a1 a1Var = this.f110521e;
        a1Var.getClass();
        String str = ((zd2.v0) eVar.a(zd2.v0.class)).f444243w5;
        com.tencent.mm.sdk.platformtools.m2.j(a1Var.f110460d, "fromChatRoomId:" + str + ", visibilityRoomList:" + ph5.n0.e0(linkedList4, ",", null, null, 0, null, null, 62, null), null);
        int i18 = ((str == null || str.length() == 0) || !linkedList4.contains(str)) ? 0 : 1;
        FinderMedia finderMedia = this.f110522f;
        MMEditText mMEditText = a1Var.B;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
        String string = mMEditText.getText().toString();
        String str2 = a1Var.f110472s;
        String str3 = a1Var.f110473t;
        int i19 = a1Var.f110474u;
        zw2 zw2Var = a1Var.f110476w;
        int integer = zw2Var != null ? zw2Var.getInteger(12) : 0;
        tb2.e eVar2 = nc.E;
        if (eVar2 == null) {
            i16 = i19;
            linkedList = linkedList4;
            a22Var = null;
            eVar2 = new tb2.e(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        } else {
            i16 = i19;
            linkedList = linkedList4;
            a22Var = null;
        }
        List list = ((zd2.v0) eVar2.a(zd2.v0.class)).Y3;
        a22 a22Var2 = list != null ? (a22) ph5.n0.X(list) : a22Var;
        LinkedList linkedList5 = ((zd2.v0) eVar.a(zd2.v0.class)).U3.f422782a;
        Integer numValueOf = Integer.valueOf(((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
        Integer numValueOf2 = Integer.valueOf(i17);
        ny2 ny2Var = a1Var.f110475v;
        g32.u uVar = new g32.u(finderMedia, string, str2, str3, i16, integer, a22Var2, linkedList5, numValueOf, linkedList3, linkedList, numValueOf2, linkedList2, Integer.valueOf((ny2Var == null || (zy2Var = (zy2) ny2Var.getCustom(5)) == null || (du0Var = (du0) zy2Var.getCustom(10)) == null) ? 0 : du0Var.getInteger(1)), ((zd2.v0) eVar.a(zd2.v0.class)).f444219s5, (byte[]) ((oh5.l) ((kotlinx.coroutines.flow.g3) ((zd2.v0) eVar.a(zd2.v0.class)).f444225t5).getValue()).f319908e, i18, ((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) eVar.a(zd2.z0.class)).f444372s).getValue()).f444033f);
        m86 m86Var = a1Var.f110477x;
        Integer numValueOf3 = Integer.valueOf(m86Var != null ? m86Var.getInteger(2) : 0);
        xu0 xu0Var = uVar.f235737u;
        xu0Var.set(22, numValueOf3);
        m86 m86Var2 = a1Var.f110477x;
        xu0Var.set(23, m86Var2 != null ? m86Var2.getString(3) : null);
        uVar.q(a1Var.getActivity(), a1Var.getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = uVar.j();
        AppCompatActivity activity = a1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostUI");
        gVarJ.m((FinderGameLivePostUI) activity);
        gVarJ.K(new b0(a1Var));
        return oh5.f0.f319900a;
    }
}
