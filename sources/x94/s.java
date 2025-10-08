package x94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421744d;

    public s(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421744d = topStoryBaseVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421744d;
        topStoryBaseVideoUI.a7(!topStoryBaseVideoUI.f165154p.f402236x);
        topStoryBaseVideoUI.t();
        topStoryBaseVideoUI.m();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
