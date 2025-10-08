package jk3;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public interface s {
    static /* synthetic */ void i(s sVar, Rect rect, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDefaultLocation");
        }
        if ((i16 & 2) != 0) {
            f16 = 0.5f;
        }
        sVar.h(rect, f16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean a(long j16) {
        if (!(this instanceof View)) {
            return false;
        }
        kj3.a editorData = getEditorData();
        if (editorData != null) {
            mj3.d dVar = editorData.f290587c;
            if ((j16 >= dVar.c() && j16 <= dVar.b()) && n()) {
                View view = (View) this;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
        }
        View view2 = (View) this;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(iIntValue2));
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/view/IEditView", "showAtTime", "(J)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return false;
    }

    float[] getContentBoundary();

    RectF getDrawRect();

    kj3.a getEditorData();

    j getType();

    void h(Rect rect, float f16);

    void j(Rect rect, int i16);

    default boolean n() {
        return true;
    }

    void setValidArea(Rect rect);
}
