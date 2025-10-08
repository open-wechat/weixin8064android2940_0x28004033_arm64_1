package k55;

import android.view.View;
import android.widget.PopupWindow;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f286420d;

    public c(d dVar) {
        this.f286420d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/InsertHandle$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVarG = this.f286420d.f286422d.g();
        PopupWindow popupWindow = mVarG.f286497b;
        if (popupWindow.isShowing()) {
            popupWindow.dismiss();
        } else {
            mVarG.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/edittext/InsertHandle$onClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
