package o55;

import android.view.View;
import java.util.ArrayList;
import tw4.g4;
import tw4.t4;

/* loaded from: classes6.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316721e;

    public k(r rVar, int i16) {
        this.f316721e = rVar;
        this.f316720d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f316721e;
        t4 t4Var = rVar.f316750x;
        if (t4Var != null) {
            g4 g4Var = rVar.f316752z;
            int i16 = this.f316720d;
            t4Var.onMMMenuItemSelected(g4Var.getItem(i16), i16);
        }
        rVar.f316739m.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
