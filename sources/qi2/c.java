package qi2;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f337293d;

    public c(l lVar) {
        this.f337293d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/paidcollection/FinderCollectionPreviewItemUIC$createView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f337293d;
        Activity context = lVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        u0 u0Var = (u0) zVar.a((AppCompatActivity) context).e(u0.class);
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(view);
            u0Var.B3(view, lVar.f337382i);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/paidcollection/FinderCollectionPreviewItemUIC$createView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
