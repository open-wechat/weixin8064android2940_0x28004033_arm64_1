package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class xz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f109059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NoticeStatusView f109060e;

    public xz(i00 i00Var, NoticeStatusView noticeStatusView) {
        this.f109059d = i00Var;
        this.f109060e = noticeStatusView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveNoticeBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NoticeStatusView noticeStatusView = this.f109060e;
        kotlin.jvm.internal.o.f(noticeStatusView, "$noticeStatusView");
        i00.a(this.f109059d, noticeStatusView);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveNoticeBubble$refreshView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
