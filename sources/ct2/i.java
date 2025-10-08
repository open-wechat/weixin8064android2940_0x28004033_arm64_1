package ct2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f205883d;

    public i(j jVar) {
        this.f205883d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/livephoto/ui/PreviewLiveSwitcherTagView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f205883d;
        View.OnClickListener onClickListener = jVar.f205888e;
        if (onClickListener != null) {
            onClickListener.onClick(jVar.f205885b);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/livephoto/ui/PreviewLiveSwitcherTagView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
