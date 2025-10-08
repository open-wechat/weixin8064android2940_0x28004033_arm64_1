package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.m6;
import com.tencent.mm.ui.contact.o6;
import com.tencent.mm.ui.contact.r8;
import com.tencent.mm.ui.contact.s8;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class q1 extends a {
    public ArrayList B;
    public f1 C;
    public g1 D;
    public o55.r E;
    public WxRecyclerAdapter F;
    public final oh5.g G;
    public final oh5.g H;

    public q1(int i16) {
        super(9, i16);
        this.G = oh5.h.a(new o1(this));
        this.H = oh5.h.a(new p1(this));
    }

    public static final void g(q1 q1Var, String str, int i16) {
        wu4.j jVarDa;
        q1Var.getClass();
        PluginMessengerFoundation pluginMessengerFoundation = (PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class);
        if (pluginMessengerFoundation != null && (jVarDa = pluginMessengerFoundation.da()) != null) {
            jVarDa.a(str);
        }
        ArrayList arrayList = q1Var.B;
        if (arrayList != null) {
        }
        WxRecyclerAdapter wxRecyclerAdapter = q1Var.F;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        g1 g1Var = q1Var.D;
        if (g1Var != null) {
            o6 o6Var = ((m6) g1Var).f194080a;
            o6Var.f194130y++;
            if (o6Var.f194131z.isEmpty()) {
                o6Var.f194131z = str;
            } else {
                o6Var.f194131z += "\uff5c" + str;
            }
        }
        ArrayList arrayList2 = q1Var.B;
        if (arrayList2 != null && s8.a(arrayList2)) {
            return;
        }
        q1Var.h(false, (h1) ((oh5.n) q1Var.G).getValue());
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public void a(Context context, b bVar) {
        ArrayList arrayList = this.B;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.ui.contact.item.RecentForwardListDataItem$fillingDataItem$1$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                m2.j("RecentForwardListDataItem", "getItemConvert, type:" + type, null);
                return new r8(new j1(this.this$0));
            }
        }, arrayList, false);
        this.F = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new k1(arrayList, this);
        wxRecyclerAdapter.f20415n = new l1(arrayList, this);
    }

    @Override // com.tencent.mm.ui.contact.item.d
    public c b() {
        return (i1) ((oh5.n) this.H).getValue();
    }

    public final void h(boolean z16, h1 h1Var) {
        int i16 = z16 ? 0 : 8;
        LinearLayout linearLayout = h1Var.f193951a;
        if (linearLayout != null) {
            linearLayout.setVisibility(i16);
        }
        RecyclerView recyclerView = h1Var.f193952b;
        if (recyclerView != null) {
            recyclerView.setVisibility(i16);
        }
        TextView textView = h1Var.f193953c;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i16);
    }

    public final void i(boolean z16) {
        ArrayList arrayList = this.B;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((u8) it.next()).f194260d.f194274e = z16;
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter = this.F;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
    }
}
