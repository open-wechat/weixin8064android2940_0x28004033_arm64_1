package jc4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes13.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f279148d;

    public a0(f0 f0Var) {
        this.f279148d = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("cancel remux job >> isActive: ");
        f0 f0Var = this.f279148d;
        q2 q2Var = f0Var.f279180t;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        sb6.append(" progress: ");
        MMProgressLoading mMProgressLoading = f0Var.f279184x;
        sb6.append(mMProgressLoading != null ? Integer.valueOf(mMProgressLoading.getProgress()) : null);
        m2.j("MicroMsg.VideoCompositionRemuxPlugin", sb6.toString(), null);
        q2 q2Var2 = f0Var.f279180t;
        if (q2Var2 != null && q2Var2.a()) {
            m2.j("MicroMsg.VideoCompositionRemuxPlugin", "initProgress cancel", null);
            qr4.c cVar = f0Var.f279181u;
            if (cVar != null) {
                ((qr4.b) cVar).a();
            }
            q2 q2Var3 = f0Var.f279180t;
            if (q2Var3 != null) {
                o2.a(q2Var3, null, 1, null);
            }
            MMProgressLoading mMProgressLoading2 = f0Var.f279184x;
            if (mMProgressLoading2 != null) {
                mMProgressLoading2.setProgress(0);
            }
            View view2 = f0Var.f279183w;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ui3.z zVar = f0Var.f279168e;
            if (zVar != null) {
                ui3.z.p(zVar, ui3.y.C2, null, 2, null);
            }
            f0Var.f279172i = true;
            f0Var.a(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/video/VideoCompositionRemuxPlugin$initProgress$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
