package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262257d;

    public w0(EditorInputView editorInputView) {
        this.f262257d = editorInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f262257d.c();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
