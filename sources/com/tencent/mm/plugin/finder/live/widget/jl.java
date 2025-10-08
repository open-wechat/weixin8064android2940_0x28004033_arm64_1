package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class jl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kl f112219d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f112220e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f112221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl(kl klVar, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        super(0);
        this.f112219d = klVar;
        this.f112220e = f0Var;
        this.f112221f = f0Var2;
    }

    @Override // di5.a
    public Object invoke() {
        kl klVar = this.f112219d;
        boolean zIsEmpty = klVar.f112342x.isEmpty();
        ViewGroup viewGroup = klVar.f112337s;
        TextView textView = klVar.f112334p;
        if (zIsEmpty) {
            textView.setVisibility(0);
            View view = klVar.f112335q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget$updateSearchData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget$updateSearchData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(8);
        } else {
            textView.setVisibility(8);
            View view2 = klVar.f112335q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget$updateSearchData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget$updateSearchData$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup.setVisibility(0);
        }
        ArrayList arrayList3 = klVar.f112342x;
        od2.b5 b5Var = klVar.f112338t;
        b5Var.v(arrayList3);
        b5Var.notifyDataSetChanged();
        int i16 = this.f112220e.f292775d;
        if (i16 == 0) {
            b5Var.notifyDataSetChanged();
        } else {
            int i17 = this.f112221f.f292775d;
            if (i16 < i17) {
                b5Var.notifyItemRangeInserted(i16, i17 - i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
