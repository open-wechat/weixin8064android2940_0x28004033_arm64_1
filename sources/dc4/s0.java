package dc4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f210079d;

    public s0(a1 a1Var) {
        this.f210079d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorTrackEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f210079d;
        a1Var.f209982s = a1Var.f209980q;
        a1Var.f209983t = a1Var.f209981r;
        a1Var.f209972f.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/timelineeditor/TimelineEditorTrackEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
