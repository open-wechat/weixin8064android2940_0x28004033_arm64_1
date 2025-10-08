package q52;

import android.content.Context;
import android.view.View;
import b32.a1;
import com.tencent.mm.plugin.finder.view.FinderPostAnnounceItemsView;
import java.util.ArrayList;
import pp2.f5;
import pp2.m9;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostAnnounceItemsView f333221d;

    public i0(FinderPostAnnounceItemsView finderPostAnnounceItemsView) {
        this.f333221d = finderPostAnnounceItemsView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$2$3$content0$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((f5) bv4.n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        Context context = this.f333221d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        m9.a(a1Var, context, "wxalite65c6e1ccd7fa8ec919f16572a4b6181c", "pages/Apply", null, false, false, false, null, 248, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$2$3$content0$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
