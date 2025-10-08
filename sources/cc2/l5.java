package cc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22415d;

    public l5(com.tencent.mm.plugin.finder.view.w2 w2Var) {
        this.f22415d = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AssistantMoreCommentSettingOption$onItemClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f22415d.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AssistantMoreCommentSettingOption$onItemClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
