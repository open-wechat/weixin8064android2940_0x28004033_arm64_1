package x94;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421747d;

    public t(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421747d = topStoryBaseVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TopStoryBaseVideoUI.Y;
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421747d;
        topStoryBaseVideoUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) topStoryBaseVideoUI.getContext(), 1, false);
        i1Var.f198461i = new u(topStoryBaseVideoUI);
        i1Var.f198469q = new v(topStoryBaseVideoUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
