package fw4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.anim.RepairerSharedElementDemo4;
import com.tencent.mm.ui.anim.RepairerSharedElementPreviewActivity2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerSharedElementDemo4 f233939d;

    public d0(RepairerSharedElementDemo4 repairerSharedElementDemo4) {
        this.f233939d = repairerSharedElementDemo4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/anim/RepairerSharedElementDemo4$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSharedElementDemo4 repairerSharedElementDemo4 = this.f233939d;
        ImageView imageView = (ImageView) ((oh5.n) repairerSharedElementDemo4.f185570p).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-iv1>(...)");
        mw4.k.a(imageView, "soontest0", 0);
        oh5.g gVar = repairerSharedElementDemo4.f185571q;
        ImageView imageView2 = (ImageView) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(imageView2, "<get-iv2>(...)");
        mw4.k.a(imageView2, "soontest1", 1);
        oh5.g gVar2 = repairerSharedElementDemo4.f185572r;
        ImageView imageView3 = (ImageView) ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(imageView3, "<get-iv3>(...)");
        mw4.k.a(imageView3, "soontest2", 2);
        oh5.g gVar3 = repairerSharedElementDemo4.f185573s;
        ImageView imageView4 = (ImageView) ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(imageView4, "<get-iv4>(...)");
        mw4.k.a(imageView4, "soontest3", 3);
        LinkedList linkedList = repairerSharedElementDemo4.f185565m;
        oh5.g gVar4 = repairerSharedElementDemo4.f185570p;
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar4).getValue(), ((ImageView) ((oh5.n) gVar4).getValue()).getTransitionName()));
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar).getValue(), ((ImageView) ((oh5.n) gVar).getValue()).getTransitionName()));
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar2).getValue(), ((ImageView) ((oh5.n) gVar2).getValue()).getTransitionName()));
        linkedList.add(Pair.create((ImageView) ((oh5.n) gVar3).getValue(), ((ImageView) ((oh5.n) gVar3).getValue()).getTransitionName()));
        Intent intent = new Intent(repairerSharedElementDemo4, (Class<?>) RepairerSharedElementPreviewActivity2.class);
        Bundle bundleA = mw4.h.a(((mw4.j) repairerSharedElementDemo4.component(mw4.j.class)).f307415e, view, null, null, 6, null);
        RepairerSharedElementDemo4 repairerSharedElementDemo42 = this.f233939d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bundleA);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerSharedElementDemo42, arrayList2.toArray(), "com/tencent/mm/ui/anim/RepairerSharedElementDemo4$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        repairerSharedElementDemo42.startActivity((Intent) arrayList2.get(0), (Bundle) arrayList2.get(1));
        ie0.a.f(repairerSharedElementDemo42, "com/tencent/mm/ui/anim/RepairerSharedElementDemo4$onCreate$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        ie0.a.h(this, "com/tencent/mm/ui/anim/RepairerSharedElementDemo4$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
