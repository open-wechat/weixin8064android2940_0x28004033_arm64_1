package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.c70;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class m8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingView f124611d;

    public m8(FinderExtendReadingView finderExtendReadingView) {
        this.f124611d = finderExtendReadingView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingView$setOriginState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderExtendReadingView finderExtendReadingView = this.f124611d;
        di5.a aVar = finderExtendReadingView.f123259d;
        if (aVar != null) {
            aVar.invoke();
        }
        TextView textView = (TextView) finderExtendReadingView.findViewById(R.id.sug);
        if (textView != null) {
            textView.setVisibility(8);
        }
        View viewFindViewById = finderExtendReadingView.findViewById(R.id.suf);
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            oh5.g gVar = c70.f119444a;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_EXTEND_LINK_RED_DOT_CLICK_COUNT_INT_SYNC, 1);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "hideLinkTipsAndRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "hideLinkTipsAndRedDot", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView$setOriginState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
