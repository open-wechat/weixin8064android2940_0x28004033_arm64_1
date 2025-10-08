package xp4;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f425952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f425953f;

    public e1(com.tencent.mm.ui.widget.dialog.g gVar, View view, d5 d5Var) {
        this.f425951d = gVar;
        this.f425952e = view;
        this.f425953f = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425951d;
        if (gVar != null) {
            View view2 = this.f425952e;
            gVar.a(true, i1.a(view2), i1.b(view2));
        }
        d5 d5Var = this.f425953f;
        d5Var.dismiss();
        d5Var.setFocusable(false);
        d5Var.setTouchable(false);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
