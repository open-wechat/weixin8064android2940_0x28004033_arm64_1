package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h4 extends UIComponent {

    /* renamed from: d */
    public final String f110679d;

    /* renamed from: e */
    public View f110680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110679d = "FinderLiveNewPostGuideUIC";
    }

    public final void B3(boolean z16) {
        View view = this.f110680e;
        View viewFindViewById = view != null ? view.findViewById(R.id.qrv) : null;
        View view2 = this.f110680e;
        View viewFindViewById2 = view2 != null ? view2.findViewById(R.id.qrx) : null;
        if (z16) {
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "setCanShow", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "setCanShow", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            if (viewFindViewById2 == null) {
                return;
            }
            viewFindViewById2.setEnabled(true);
            return;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "setCanShow", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveNewPostGuideUIC", "setCanShow", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setEnabled(false);
    }
}
