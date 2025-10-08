package dc4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f209990d;

    public c(p pVar) {
        this.f209990d = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorCompositionEditPlugin$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f209990d;
        pVar.f210061w = true;
        pVar.f210048g.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorCompositionEditPlugin$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
