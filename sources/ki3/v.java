package ki3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f290291d;

    public v(z zVar) {
        this.f290291d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kj3.c0 c0Var = view instanceof kj3.c0 ? (kj3.c0) view : null;
        z zVar = this.f290291d;
        zVar.f290332g = c0Var;
        if (c0Var != null) {
            c0Var.setVisibility(8);
            Bundle bundle = new Bundle();
            bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", c0Var.getText());
            bundle.putInt("PARAM_EDIT_TEXT_COLOR", c0Var.getColor());
            bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", c0Var.getTextBg());
            zVar.f290330e.l(ui3.y.Q, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
