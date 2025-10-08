package com.tencent.mm.plugin.finder.feed;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.ConcertTicketTextView;
import com.tencent.mm.view.RCConstraintLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class ve extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ze f105031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(ze zeVar) {
        super(0);
        this.f105031d = zeVar;
    }

    @Override // di5.a
    public Object invoke() {
        ze zeVar = this.f105031d;
        zeVar.K3();
        LinearLayout linearLayout = zeVar.f105398m;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("concertLoadingLayout");
            throw null;
        }
        linearLayout.setVisibility(8);
        ConstraintLayout constraintLayout = zeVar.F;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("concertRetryLayout");
            throw null;
        }
        constraintLayout.setVisibility(0);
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
        View view = zeVar.f105394g;
        if (view == null) {
            kotlin.jvm.internal.o.o("playDivider");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showRetry$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showRetry$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ConcertTicketTextView concertTicketTextView4 = zeVar.f105404q;
        if (concertTicketTextView4 == null) {
            kotlin.jvm.internal.o.o("miniShareBtn");
            throw null;
        }
        concertTicketTextView4.setVisibility(8);
        View view2 = zeVar.f105406r;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("miniShareDivider");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showRetry$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/FinderLiveConcertTicketUIC$showRetry$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = zeVar.E;
        if (imageView != null) {
            imageView.setImageDrawable(new ColorDrawable(zeVar.getContext().getResources().getColor(R.color.l)));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("concertlayoutBg");
        throw null;
    }
}
