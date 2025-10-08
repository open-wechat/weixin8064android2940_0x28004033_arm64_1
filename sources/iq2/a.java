package iq2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f272022d;

    public a(b bVar) {
        this.f272022d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/flash/guide/FaceFlashResetTipDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f272022d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/flash/guide/FaceFlashResetTipDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
