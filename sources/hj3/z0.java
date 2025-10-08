package hj3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262266d;

    public z0(EditorInputView editorInputView) {
        this.f262266d = editorInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorInputView editorInputView = this.f262266d;
        editorInputView.f146758r.setActivated(!r0.isActivated());
        editorInputView.setHasBackground(editorInputView.f146758r.isActivated());
        editorInputView.g();
        ImageView imageView = editorInputView.f146758r;
        if (editorInputView.getHasBackground()) {
            strR = is4.a.r(editorInputView.getContext(), R.string.f45920gi);
            kotlin.jvm.internal.o.d(strR);
        } else {
            strR = is4.a.r(editorInputView.getContext(), R.string.f45923gl);
            kotlin.jvm.internal.o.d(strR);
        }
        imageView.setContentDescription(strR);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
