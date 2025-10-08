package m83;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f303537d;

    public x0(y0 y0Var) {
        this.f303537d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbIndexUI$applyTouchEvent$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = this.f303537d;
        if (y0Var.f303546h == y0Var.f303547i - 1) {
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbIndexUI$applyTouchEvent$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.ScreenProjectReportHelper", "markClickIconFlipPage", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 13L, 1L);
        y0Var.f303546h++;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(y0Var.f303546h + 1);
        sb6.append('/');
        sb6.append(y0Var.f303547i);
        y0Var.e(sb6.toString());
        Bundle bundle = new Bundle();
        bundle.putInt("thumb_flip_target_position", y0Var.f303546h);
        y0Var.f303539a.e(a.f303354n, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectThumbIndexUI$applyTouchEvent$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
