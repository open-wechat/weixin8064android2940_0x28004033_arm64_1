package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class kt extends d0 {
    public final qb2.x9 H;
    public final di5.l I;

    /* renamed from: J, reason: collision with root package name */
    public final di5.p f112354J;
    public final di5.l K;
    public final di5.l L;
    public boolean M;
    public boolean N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt(Context context, qb2.x9 question, di5.l onFirstResponseOptionSelected, di5.p onResponseOptionsEntered, di5.l onDismissedWithoutResponse) {
        super(context, false, null, 0.0f, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(question, "question");
        kotlin.jvm.internal.o.g(onFirstResponseOptionSelected, "onFirstResponseOptionSelected");
        kotlin.jvm.internal.o.g(onResponseOptionsEntered, "onResponseOptionsEntered");
        kotlin.jvm.internal.o.g(onDismissedWithoutResponse, "onDismissedWithoutResponse");
        this.H = question;
        this.I = onFirstResponseOptionSelected;
        this.f112354J = onResponseOptionsEntered;
        this.K = onDismissedWithoutResponse;
        this.L = new jt(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        androidx.recyclerview.widget.c2 ftVar;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        P();
        View viewFindViewById = rootView.findViewById(R.id.f41328t24);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        Context context = this.f111497e;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 2));
        qb2.x9 x9Var = this.H;
        int iOrdinal = x9Var.f335123c.ordinal();
        di5.l lVar = this.L;
        if (iOrdinal == 0) {
            ftVar = new ft(x9Var.f335125e, lVar);
        } else {
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
            ftVar = new bt(x9Var.f335125e, lVar);
        }
        recyclerView.setAdapter(ftVar);
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        View viewFindViewById2 = rootView.findViewById(R.id.f41329t25);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        textView.setOnClickListener(new gt(recyclerView, this));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int dimension = (int) (context.getResources().getDimension(R.dimen.ail) + (context.getResources().getDimension(R.dimen.ais) * 2));
        int size = x9Var.f335125e.size();
        rootView.post(new ht(rootView, (((size / 2) + (size % 2)) * dimension) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).height + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        if (this.N) {
            return;
        }
        this.K.invoke(this.H);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        View view = new View(this.f111497e);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "genEmptyView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage", "genEmptyView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return view;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.e5q;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        return this.H.f335124d;
    }
}
