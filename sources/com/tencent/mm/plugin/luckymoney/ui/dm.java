package com.tencent.mm.plugin.luckymoney.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class dm extends c75.q0 {

    /* renamed from: h */
    public final int f138197h;

    /* renamed from: i */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138198i;

    public dm(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, int i16) {
        this.f138198i = luckyMoneyPickEnvelopeUI;
        this.f138197h = i16;
    }

    @Override // c75.q0
    /* renamed from: A */
    public void onViewRecycled(wl wlVar) {
        if (wlVar instanceof hn) {
            hn hnVar = (hn) wlVar;
            ListScrollPAGView listScrollPAGView = hnVar.f138379r;
            if (listScrollPAGView != null && listScrollPAGView.getVisibility() == 0) {
                ListScrollPAGView listScrollPAGView2 = hnVar.f138379r;
                listScrollPAGView2.n();
                listScrollPAGView2.i(hnVar.f138380s);
                hnVar.f138380s = null;
            }
            ListScrollPAGView listScrollPAGView3 = hnVar.f138374m;
            if (listScrollPAGView3 != null && listScrollPAGView3.getVisibility() == 0) {
                listScrollPAGView3.n();
                listScrollPAGView3.i(hnVar.f138375n);
                listScrollPAGView3.j(hnVar.f138376o);
                hnVar.f138375n = null;
                hnVar.f138376o = null;
            }
            ListScrollPAGView listScrollPAGView4 = hnVar.f138385x;
            if (listScrollPAGView4 != null && listScrollPAGView4.getVisibility() == 0) {
                listScrollPAGView4.n();
                listScrollPAGView4.i(hnVar.f138386y);
                hnVar.f138386y = null;
            }
        }
        super.onViewRecycled(wlVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f138198i.f137874u).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return ((em) ((ArrayList) this.f138198i.f137874u).get(i16)).hashCode();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        em emVar = (em) ((ArrayList) this.f138198i.f137874u).get(i16);
        if (emVar.f138239c) {
            return 3;
        }
        int i17 = emVar.f138238b.f398304o;
        if (i17 == 3) {
            return 2;
        }
        return i17 == 4 ? 4 : 1;
    }

    @Override // c75.q0
    public void v(c75.r0 r0Var, int i16) {
        new ArrayList();
        ((wl) r0Var).j((em) ((ArrayList) this.f138198i.f137874u).get(i16), i16);
    }

    @Override // c75.q0
    public void w(c75.r0 r0Var, int i16, List list) {
        ((wl) r0Var).j((em) ((ArrayList) this.f138198i.f137874u).get(i16), i16);
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup viewGroup, int i16) {
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138198i;
        int i17 = this.f138197h;
        if (i16 == 1) {
            return new hn(luckyMoneyPickEnvelopeUI, i17 == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bv2, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bv0, viewGroup, false), i17);
        }
        if (i16 == 2) {
            return new am(luckyMoneyPickEnvelopeUI, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bux, viewGroup, false), i17);
        }
        if (i16 == 3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22302, 1);
            return new gm(luckyMoneyPickEnvelopeUI, i17 == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.buz, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.buy, viewGroup, false), i17);
        }
        if (i16 == 4) {
            return new cm(luckyMoneyPickEnvelopeUI, i17 == 1 ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bu5, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bu4, viewGroup, false), i17);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "wrong type: %s", Integer.valueOf(i16));
        return null;
    }
}
