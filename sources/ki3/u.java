package ki3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f290282d;

    public u(z zVar) {
        this.f290282d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kj3.b0 b0Var = view instanceof kj3.b0 ? (kj3.b0) view : null;
        z zVar = this.f290282d;
        zVar.f290331f = b0Var;
        if (b0Var != null) {
            b0Var.setVisibility(8);
            Bundle bundle = new Bundle();
            bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", b0Var.getText());
            bundle.putInt("PARAM_EDIT_TEXT_COLOR", b0Var.getColor());
            bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", b0Var.getTextBg());
            zVar.f290330e.l(ui3.y.P, bundle);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditItemContainerPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
