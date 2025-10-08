package ki3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f289992d;

    /* renamed from: e */
    public final /* synthetic */ ui3.y f289993e;

    public d(e eVar, ui3.y yVar) {
        this.f289992d = eVar;
        this.f289993e = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/ClickRegisterPlugin$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f289992d.f289929d, this.f289993e, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/ClickRegisterPlugin$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
