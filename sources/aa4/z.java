package aa4;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryCommentFloatDialog f2125d;

    public z(TopStoryCommentFloatDialog topStoryCommentFloatDialog) {
        this.f2125d = topStoryCommentFloatDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.f2125d;
        if (topStoryCommentFloatDialog.getVisibility() == 0) {
            topStoryCommentFloatDialog.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/widget/TopStoryCommentFloatDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
