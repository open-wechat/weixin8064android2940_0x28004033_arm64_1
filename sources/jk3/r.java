package jk3;

import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.FontSelectorView;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FontSelectorView f280673d;

    public r(FontSelectorView fontSelectorView) {
        this.f280673d = fontSelectorView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/view/FontSelectorView$initFontSelectView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        int i16 = FontSelectorView.f147131g;
        FontSelectorView fontSelectorView = this.f280673d;
        fontSelectorView.a(iIntValue);
        di5.l lVar = fontSelectorView.fontSelectCallback;
        if (lVar != null) {
            lVar.invoke(zi3.q.f445096c.e() + ((JSONObject) fontSelectorView.f147133e.get(iIntValue)).optString(ConstantsKinda.INTENT_LITEAPP_PATH));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/view/FontSelectorView$initFontSelectView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
