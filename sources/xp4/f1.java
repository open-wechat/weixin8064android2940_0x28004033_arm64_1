package xp4;

import android.view.View;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes7.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425957d;

    /* renamed from: e */
    public final /* synthetic */ View f425958e;

    /* renamed from: f */
    public final /* synthetic */ d5 f425959f;

    public f1(com.tencent.mm.ui.widget.dialog.g gVar, View view, d5 d5Var) {
        this.f425957d = gVar;
        this.f425958e = view;
        this.f425959f = d5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425957d;
        if (gVar != null) {
            View view2 = this.f425958e;
            gVar.a(true, i1.a(view2), i1.b(view2));
        }
        d5 d5Var = this.f425959f;
        d5Var.dismiss();
        d5Var.setFocusable(false);
        d5Var.setTouchable(false);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/applet/ConfirmDialog$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
