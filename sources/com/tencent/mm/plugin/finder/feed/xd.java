package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.view.ConcertTicketTextView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.view.RCConstraintLayout;
import java.util.ArrayList;
import wq4.g40;
import wq4.h40;
import wq4.th1;

/* loaded from: classes9.dex */
public final class xd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ze f105211d;

    /* renamed from: e */
    public final /* synthetic */ boolean f105212e;

    public xd(ze zeVar, boolean z16) {
        this.f105211d = zeVar;
        this.f105212e = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        th1 th1Var;
        FinderContact finderContact;
        String headUrl;
        String string3;
        String string4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$initData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ze zeVar = this.f105211d;
        LinearLayout linearLayout = zeVar.f105398m;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("concertLoadingLayout");
            throw null;
        }
        linearLayout.setVisibility(0);
        ConstraintLayout constraintLayout = zeVar.F;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("concertRetryLayout");
            throw null;
        }
        constraintLayout.setVisibility(8);
        RCConstraintLayout rCConstraintLayout = zeVar.f105396i;
        if (rCConstraintLayout == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        rCConstraintLayout.setVisibility(8);
        ConcertTicketTextView concertTicketTextView = zeVar.f105393f;
        if (concertTicketTextView == null) {
            kotlin.jvm.internal.o.o("shareBtn");
            throw null;
        }
        concertTicketTextView.setVisibility(8);
        ConcertTicketTextView concertTicketTextView2 = zeVar.f105400o;
        if (concertTicketTextView2 == null) {
            kotlin.jvm.internal.o.o("saveImgBtn");
            throw null;
        }
        concertTicketTextView2.setVisibility(8);
        ConcertTicketTextView concertTicketTextView3 = zeVar.f105401p;
        if (concertTicketTextView3 == null) {
            kotlin.jvm.internal.o.o("changeImgBtn");
            throw null;
        }
        concertTicketTextView3.setVisibility(8);
        ConcertTicketTextView concertTicketTextView4 = zeVar.f105404q;
        if (concertTicketTextView4 == null) {
            kotlin.jvm.internal.o.o("miniShareBtn");
            throw null;
        }
        concertTicketTextView4.setVisibility(8);
        ze zeVar2 = this.f105211d;
        zeVar2.W = 0;
        g40 g40Var = zeVar2.U;
        String str = (g40Var == null || (string4 = g40Var.getString(8)) == null) ? "" : string4;
        g40 g40Var2 = zeVar.U;
        String str2 = (g40Var2 == null || (string3 = g40Var2.getString(2)) == null) ? "" : string3;
        h40 h40Var = zeVar.T;
        String str3 = (h40Var == null || (th1Var = (th1) h40Var.getCustom(7)) == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (headUrl = finderContact.getHeadUrl()) == null) ? "" : headUrl;
        g40 g40Var3 = zeVar.U;
        String str4 = (g40Var3 == null || (string2 = g40Var3.getString(3)) == null) ? "" : string2;
        g40 g40Var4 = zeVar.U;
        zeVar2.V3(str, str2, str3, str4, (g40Var4 == null || (string = g40Var4.getString(9)) == null) ? "" : string, this.f105212e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$initData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
