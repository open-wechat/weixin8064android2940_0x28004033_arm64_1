package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryTipsPopupWindow f165095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f165096e;

    public r1(TopStoryTipsPopupWindow topStoryTipsPopupWindow, di5.a aVar) {
        this.f165095d = topStoryTipsPopupWindow;
        this.f165096e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/home/TopStoryTabBubbleUIC$doShowTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f165095d.dismiss();
        this.f165096e.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/home/TopStoryTabBubbleUIC$doShowTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
