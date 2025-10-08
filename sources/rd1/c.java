package rd1;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public long f344393d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f344394e;

    public c(b bVar) {
        this.f344394e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (System.currentTimeMillis() - this.f344393d < 250) {
            b bVar = this.f344394e;
            Iterator it = bVar.E.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(bVar);
            }
            this.f344393d = 0L;
        }
        this.f344393d = System.currentTimeMillis();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/actionbar/AppBrandActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
