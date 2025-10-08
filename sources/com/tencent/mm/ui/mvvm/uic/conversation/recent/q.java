package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.s8;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import hl.h1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class q extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f196177d;

    /* renamed from: e, reason: collision with root package name */
    public o55.r f196178e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f196179f;

    /* renamed from: g, reason: collision with root package name */
    public h1 f196180g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f196181h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f196182i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196177d = new ArrayList();
        this.f196181h = new ArrayList();
    }

    public static final void I3(q qVar, String str, int i16) {
        TextView textView;
        wu4.j jVarDa;
        qVar.getClass();
        PluginMessengerFoundation pluginMessengerFoundation = (PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class);
        if (pluginMessengerFoundation != null && (jVarDa = pluginMessengerFoundation.da()) != null) {
            jVarDa.a(str);
        }
        ArrayList arrayList = qVar.f196177d;
        arrayList.remove(i16);
        qVar.f196181h.remove(i16);
        WxRecyclerAdapter wxRecyclerAdapter = qVar.f196179f;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        o55.r rVar = qVar.f196178e;
        if (rVar != null) {
            rVar.a();
        }
        if (s8.a(arrayList)) {
            return;
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = qVar.f196179f;
        LinearLayout linearLayout = null;
        RecyclerView recyclerViewY = wxRecyclerAdapter2 != null ? wxRecyclerAdapter2.Y() : null;
        if (recyclerViewY != null) {
            recyclerViewY.setVisibility(8);
        }
        h1 h1Var = qVar.f196180g;
        if (h1Var != null) {
            if (h1Var.f262660b == null) {
                h1Var.f262660b = (TextView) h1Var.f262659a.findViewById(R.id.gze);
            }
            textView = h1Var.f262660b;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        h1 h1Var2 = qVar.f196180g;
        if (h1Var2 != null) {
            if (h1Var2.f262661c == null) {
                h1Var2.f262661c = (LinearLayout) h1Var2.f262659a.findViewById(R.id.m7p);
            }
            linearLayout = h1Var2.f262661c;
        }
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    public static final void J3(q qVar) {
        if (qVar.f196182i) {
            qVar.M3(false);
            WxRecyclerAdapter wxRecyclerAdapter = qVar.f196179f;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
    }

    public final void K3(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        for (u8 u8Var : this.f196177d) {
            if (kotlin.jvm.internal.o.b(u8Var.f194260d.f194270a, userName)) {
                u8Var.f194260d.f194272c = !r1.f194272c;
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.f196179f;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }

    public final void L3(x25.l0 state) {
        c2 adapter;
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("MicroMsg.RecentForwardListViewUIC", "updateMultiSelectStatus " + state.e(), null);
        Iterator it = this.f196177d.iterator();
        while (it.hasNext()) {
            u8 u8Var = (u8) it.next();
            u8Var.f194260d.f194273d = state.e();
            LinkedList linkedList = state.f419610o;
            v8 v8Var = u8Var.f194260d;
            v8Var.f194272c = linkedList.contains(v8Var.f194270a);
        }
        if (state.e()) {
            M3(false);
        }
        h1 h1Var = this.f196180g;
        if (h1Var != null) {
            if (h1Var.f262662d == null) {
                h1Var.f262662d = (RecyclerView) h1Var.f262659a.findViewById(R.id.llt);
            }
            RecyclerView recyclerView = h1Var.f262662d;
            if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
                return;
            }
            adapter.notifyDataSetChanged();
        }
    }

    public final void M3(boolean z16) {
        this.f196182i = z16;
        Iterator it = this.f196177d.iterator();
        while (it.hasNext()) {
            ((u8) it.next()).f194260d.f194274e = z16;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        G3(new m(this));
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new n(this));
    }
}
