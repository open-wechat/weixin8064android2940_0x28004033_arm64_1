package x94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421738d;

    public r(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421738d = topStoryBaseVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f421738d.U6();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
