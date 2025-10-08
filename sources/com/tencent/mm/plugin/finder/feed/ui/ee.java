package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ee extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f104214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f104215e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ge geVar, s65.q3 q3Var) {
        super(0);
        this.f104214d = geVar;
        this.f104215e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        TextView textView2;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f104214d.f101373g;
        oe oeVar = r0Var instanceof oe ? (oe) r0Var : null;
        if (oeVar != null) {
            s65.q3 reason = this.f104215e;
            kotlin.jvm.internal.o.g(reason, "reason");
            oeVar.l().setEnableLoadMore(reason.f352593f);
            if (!reason.f352593f) {
                View f200111x = oeVar.l().getF200111x();
                if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                    textView2.setText(R.string.f47781el3);
                }
                View f200111x2 = oeVar.l().getF200111x();
                if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                    textView.setTextColor(oeVar.f103030d.getResources().getColor(R.color.FG_2));
                }
                View f200111x3 = oeVar.l().getF200111x();
                TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                View f200111x4 = oeVar.l().getF200111x();
                View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    View view = viewFindViewById;
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderLocalTimelineContract$ViewCallback", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            RecyclerView recyclerView = oeVar.getRecyclerView();
            recyclerView.post(new je(recyclerView, oeVar));
        }
        return oh5.f0.f319900a;
    }
}
