package aa4;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryCommentFloatDialog f2117d;

    public s(TopStoryCommentFloatDialog topStoryCommentFloatDialog) {
        this.f2117d = topStoryCommentFloatDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f2117d.b();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
