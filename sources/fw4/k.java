package fw4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo1;
import com.tencent.mm.ui.anim.RepairerSharedElementPreviewActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerSharedElementDemo1 f233954d;

    public k(RepairerSharedElementDemo1 repairerSharedElementDemo1) {
        this.f233954d = repairerSharedElementDemo1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo1$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSharedElementDemo1 repairerSharedElementDemo1 = this.f233954d;
        ImageView imageViewL6 = repairerSharedElementDemo1.L6();
        kotlin.jvm.internal.o.f(imageViewL6, "<get-iv1>(...)");
        mw4.k.a(imageViewL6, "soontest", null);
        new LinkedList().add(Pair.create(repairerSharedElementDemo1.L6(), repairerSharedElementDemo1.L6().getTransitionName()));
        Bundle bundleA = mw4.h.a(((mw4.j) repairerSharedElementDemo1.component(mw4.j.class)).f307415e, view, null, null, 6, null);
        Intent intent = new Intent(repairerSharedElementDemo1, (Class<?>) RepairerSharedElementPreviewActivity.class);
        RepairerSharedElementDemo1 repairerSharedElementDemo12 = this.f233954d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundleA);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerSharedElementDemo12, arrayList2.toArray(), "com/tencent/mm/ui/anim/RepairerSharedElementDemo1$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        repairerSharedElementDemo12.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(repairerSharedElementDemo12, "com/tencent/mm/ui/anim/RepairerSharedElementDemo1$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo1$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
