package com.tencent.mm.ui.widget.snackbar;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f199052d;

    public c(i iVar) {
        this.f199052d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/snackbar/SnackBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f199052d;
        iVar.getClass();
        iVar.f199063d.postDelayed(new b(this), 100L);
        ie0.a.h(this, "com/tencent/mm/ui/widget/snackbar/SnackBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
