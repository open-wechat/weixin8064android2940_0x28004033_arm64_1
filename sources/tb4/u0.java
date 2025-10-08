package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f363329d;

    public u0(c1 c1Var) {
        this.f363329d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb4.b bVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MagicTimeEditPlugin$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f363329d;
        long j16 = c1Var.f363052o;
        c1Var.f363054q = j16;
        long j17 = c1Var.f363053p;
        c1Var.f363055r = j17;
        r0 r0Var = c1Var.f363056s;
        if (r0Var != null && (bVar = ((i1) r0Var).f363133a.f363228s) != null) {
            bVar.f279042d = j16;
            bVar.f279043e = j17;
            ra5.y yVar = bVar.f279041c;
            if (yVar != null) {
                yVar.b(j16, j17);
            }
        }
        r0 r0Var2 = c1Var.f363056s;
        if (r0Var2 != null) {
            ((i1) r0Var2).b();
        }
        c1Var.f363044d.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MagicTimeEditPlugin$checkInit$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
