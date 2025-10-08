package rt2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f349418d;

    public a1(di5.a aVar) {
        this.f349418d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/IConfirmButtonUIC$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f349418d;
        Boolean bool = aVar != null ? (Boolean) aVar.invoke() : null;
        kotlin.jvm.internal.o.e(bool, "null cannot be cast to non-null type kotlin.Boolean");
        bool.booleanValue();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/IConfirmButtonUIC$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
