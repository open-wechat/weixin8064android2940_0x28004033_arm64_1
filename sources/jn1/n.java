package jn1;

import android.view.View;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScreenCastActivity f281401d;

    public n(ScreenCastActivity screenCastActivity) {
        this.f281401d = screenCastActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/cast/ui/ScreenCastActivity$initBtnListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f281401d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/cast/ui/ScreenCastActivity$initBtnListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
