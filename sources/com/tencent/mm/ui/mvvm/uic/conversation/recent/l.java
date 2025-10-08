package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.j3;
import com.tencent.mm.ui.contact.r8;
import com.tencent.mm.ui.contact.s8;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import hl.h1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f196161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar) {
        super(0);
        this.f196161d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        ArrayList arrayList;
        final q qVar = this.f196161d;
        Object[] objArr = null;
        qVar.f196180g = new h1(LayoutInflater.from(qVar.getActivity()).inflate(R.layout.c5l, (ViewGroup) null));
        ft4.f fVarD3 = qVar.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            HashSet hashSet = new HashSet();
            hashSet.addAll(l0Var.f419611p);
            int intExtra = qVar.getIntent().getIntExtra("Select_Conv_Type", h5.g(1, 2));
            Iterator it = (h5.d(intExtra, 4) ? j3.c() : h5.d(intExtra, 16) ? j3.b() : j3.d()).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = qVar.f196177d;
                if (!zHasNext) {
                    break;
                }
                String str = (String) it.next();
                if (!hashSet.contains(str)) {
                    d3 d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L(str);
                    if (d3VarL == null) {
                        m2.s("MicroMsg.RecentForwardListViewUIC", "initDataList: contact == null", objArr);
                        d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().f0(str);
                    }
                    d3 d3Var = d3VarL;
                    String strAa = ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).aa(d3Var);
                    kotlin.jvm.internal.o.d(str);
                    kotlin.jvm.internal.o.d(strAa);
                    arrayList.add(new u8(new v8(str, strAa, false, false, false, 28, null)));
                    w25.e eVar = new w25.e(0L, 0L, null, null, 0, 0, false, 124, null);
                    s25.h hVar = s25.j.G;
                    int i16 = s25.j.X;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    qVar.f196181h.add(w25.e.f388676h.a(qVar.getActivity(), hVar.a(strH1, i16, 0), d3Var, i16, eVar, (32 & 32) != 0 ? i16 : 0));
                    objArr = null;
                }
            }
            u8 u8Var = new u8(new v8("", "", false, false, false, 28, null));
            u8Var.f194261e = 1;
            arrayList.add(u8Var);
            if (s8.a(arrayList)) {
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.ui.mvvm.uic.conversation.recent.RecentConversationForwardListUIC$initView$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        m2.j("MicroMsg.RecentForwardListViewUIC", "getItemConvert, type:" + type, null);
                        return new r8(new i(qVar));
                    }
                }, arrayList, false);
                qVar.f196179f = wxRecyclerAdapter;
                wxRecyclerAdapter.f20416o = new j(qVar);
                wxRecyclerAdapter.f20415n = new k(qVar);
                h1 h1Var = qVar.f196180g;
                if (h1Var != null) {
                    if (h1Var.f262662d == null) {
                        h1Var.f262662d = (RecyclerView) h1Var.f262659a.findViewById(R.id.llt);
                    }
                    RecyclerView recyclerView = h1Var.f262662d;
                    if (recyclerView != null) {
                        recyclerView.setLayoutManager(new LinearLayoutManager(qVar.getContext(), 0, false));
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(qVar.f196179f);
                    }
                }
                h1 h1Var2 = qVar.f196180g;
                if (h1Var2 != null) {
                    if (h1Var2.f262660b == null) {
                        h1Var2.f262660b = (TextView) h1Var2.f262659a.findViewById(R.id.gze);
                    }
                    TextView textView = h1Var2.f262660b;
                    if (textView != null) {
                        oj.p0(textView.getPaint());
                    }
                }
            }
        }
        h1 h1Var3 = qVar.f196180g;
        if (h1Var3 != null) {
            return h1Var3.f262659a;
        }
        return null;
    }
}
