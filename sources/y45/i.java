package y45;

import android.view.View;
import com.tencent.mm.ui.widget.BasePopupWindow;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BasePopupWindow f429850d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f429851e;

    public i(BasePopupWindow basePopupWindow, di5.a aVar) {
        this.f429850d = basePopupWindow;
        this.f429851e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/BasePopupWindow$showOnAnchor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BasePopupWindow basePopupWindow = this.f429850d;
        basePopupWindow.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j(basePopupWindow.f197857a, "contentView onClick", null);
        di5.a aVar = this.f429851e;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/BasePopupWindow$showOnAnchor$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
