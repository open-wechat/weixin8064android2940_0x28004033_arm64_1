package fw4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo2;
import com.tencent.mm.ui.anim.RepairerSharedElementPreviewActivity2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSharedElementDemo2 f233959d;

    public p(RepairerSharedElementDemo2 repairerSharedElementDemo2) {
        this.f233959d = repairerSharedElementDemo2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSharedElementDemo2 repairerSharedElementDemo2 = this.f233959d;
        Intent intent = new Intent(repairerSharedElementDemo2, (Class<?>) RepairerSharedElementPreviewActivity2.class);
        Bundle bundleA = mw4.h.a(((mw4.j) repairerSharedElementDemo2.component(mw4.j.class)).f307415e, view, null, null, 6, null);
        RepairerSharedElementDemo2 repairerSharedElementDemo22 = this.f233959d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundleA);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerSharedElementDemo22, arrayList2.toArray(), "com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        repairerSharedElementDemo22.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(repairerSharedElementDemo22, "com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo2$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
