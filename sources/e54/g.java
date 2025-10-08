package e54;

import android.view.View;
import ht4.e0;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a64.h f218681d;

    public g(a64.h hVar) {
        this.f218681d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/SquareItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a64.h hVar = this.f218681d;
        String str = hVar.f1458e;
        String str2 = hVar.f1459f;
        e0 e0Var = b64.g.W;
        t54.j jVar = new t54.j(str, str2, "hello", 0, 4);
        j1.d().a(4099, new f());
        j1.d().g(jVar);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/SquareItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
