package y42;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f429677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f429678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f429679f;

    public q2(Context context, FinderItem finderItem, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f429677d = context;
        this.f429678e = finderItem;
        this.f429679f = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/jumper/JumperUtils$showPromotionUserListGuide$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPromotionUserListUI.f121930q.a(this.f429677d, this.f429678e.getFeedObject(), true, false);
        this.f429679f.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/jumper/JumperUtils$showPromotionUserListGuide$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
