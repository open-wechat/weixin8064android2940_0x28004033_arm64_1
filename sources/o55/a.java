package o55;

import android.view.View;
import java.util.ArrayList;
import tw4.g4;
import tw4.t4;

/* loaded from: classes6.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316702e;

    public a(r rVar, int i16) {
        this.f316702e = rVar;
        this.f316701d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f316702e;
        t4 t4Var = rVar.f316750x;
        if (t4Var != null) {
            g4 g4Var = rVar.f316752z;
            int i16 = this.f316701d;
            t4Var.onMMMenuItemSelected(g4Var.getItem(i16), i16);
        }
        rVar.f316741o.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
