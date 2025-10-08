package fw4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo3;
import com.tencent.mm.ui.anim.RepairerSharedElementPreviewActivity2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerSharedElementDemo3 f233967d;

    public x(RepairerSharedElementDemo3 repairerSharedElementDemo3) {
        this.f233967d = repairerSharedElementDemo3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo3$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSharedElementDemo3 repairerSharedElementDemo3 = this.f233967d;
        ImageView imageView = (ImageView) ((oh5.n) repairerSharedElementDemo3.f185567p).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-iv1>(...)");
        mw4.k.a(imageView, "soontest0", 0);
        oh5.g gVar = repairerSharedElementDemo3.f185568q;
        ImageView imageView2 = (ImageView) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(imageView2, "<get-iv2>(...)");
        mw4.k.a(imageView2, "soontest1", 1);
        LinkedList linkedList = repairerSharedElementDemo3.f185565m;
        oh5.g gVar2 = repairerSharedElementDemo3.f185567p;
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar2).getValue(), ((ImageView) ((oh5.n) gVar2).getValue()).getTransitionName()));
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar).getValue(), ((ImageView) ((oh5.n) gVar).getValue()).getTransitionName()));
        Intent intent = new Intent(repairerSharedElementDemo3, (Class<?>) RepairerSharedElementPreviewActivity2.class);
        Bundle bundleA = mw4.h.a(((mw4.j) repairerSharedElementDemo3.component(mw4.j.class)).f307415e, view, null, null, 6, null);
        RepairerSharedElementDemo3 repairerSharedElementDemo32 = this.f233967d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundleA);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerSharedElementDemo32, arrayList2.toArray(), "com/tencent/mm/ui/anim/RepairerSharedElementDemo3$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        repairerSharedElementDemo32.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(repairerSharedElementDemo32, "com/tencent/mm/ui/anim/RepairerSharedElementDemo3$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo3$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
