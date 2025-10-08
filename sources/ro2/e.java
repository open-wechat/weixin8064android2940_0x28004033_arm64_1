package ro2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.whatnews.FinderWhatsNewView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWhatsNewView f347637d;

    public e(FinderWhatsNewView finderWhatsNewView) {
        this.f347637d = finderWhatsNewView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/whatnews/FinderWhatsNewView$onAttachedToWindow$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderWhatsNewView finderWhatsNewView = this.f347637d;
        finderWhatsNewView.animate().alpha(0.0f).setDuration(300L).setListener(new d(finderWhatsNewView, view)).start();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/whatnews/FinderWhatsNewView$onAttachedToWindow$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
