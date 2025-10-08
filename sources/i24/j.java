package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentsContainer f266428d;

    public j(CommentsContainer commentsContainer) {
        this.f266428d = commentsContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/CommentsContainer$getItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a itemClickListener = this.f266428d.getItemClickListener();
        if (itemClickListener != null) {
            itemClickListener.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/CommentsContainer$getItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
