package a12;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f454d;

    public h(j jVar) {
        this.f454d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavEditFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f454d.f468i;
        if (iVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            iVar.b();
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavEditFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
