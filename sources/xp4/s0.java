package xp4;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f426104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f426105e;

    public s0(com.tencent.mm.ui.widget.dialog.g gVar, d5 d5Var) {
        this.f426104d = gVar;
        this.f426105e = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.g gVar = this.f426104d;
        if (gVar != null) {
            gVar.a(false, null, 0);
        }
        d5 d5Var = this.f426105e;
        d5Var.dismiss();
        d5Var.setFocusable(false);
        d5Var.setTouchable(false);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
