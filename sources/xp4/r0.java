package xp4;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f426095d;

    /* renamed from: e */
    public final /* synthetic */ View f426096e;

    /* renamed from: f */
    public final /* synthetic */ d5 f426097f;

    public r0(com.tencent.mm.ui.widget.dialog.g gVar, View view, d5 d5Var) {
        this.f426095d = gVar;
        this.f426096e = view;
        this.f426097f = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.g gVar = this.f426095d;
        if (gVar != null) {
            View view2 = this.f426096e;
            gVar.a(true, i1.a(view2), i1.b(view2));
        }
        d5 d5Var = this.f426097f;
        d5Var.dismiss();
        d5Var.setFocusable(false);
        d5Var.setTouchable(false);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
