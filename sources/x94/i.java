package x94;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f421691d;

    public i(m mVar) {
        this.f421691d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f421691d.k(view);
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
