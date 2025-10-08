package k83;

import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u1 f287598d;

    /* renamed from: e */
    public final /* synthetic */ String f287599e;

    public r1(u1 u1Var, String str) {
        this.f287598d = u1Var;
        this.f287599e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u1 u1Var = this.f287598d;
        View view = u1Var.f287632g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView$changeRenderUser$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView$changeRenderUser$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = u1Var.f287627b;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setTextSize(1, 10.0f);
        }
        String str = this.f287599e;
        if (textView != null) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            textView.setText(d3VarN != null ? d3VarN.S0() : null);
        }
        if (kotlin.jvm.internal.o.b(u1Var.f287641p, str)) {
            return;
        }
        u1Var.g(str);
        u1Var.f287641p = str;
        boolean z16 = x8.f182599a;
        u1Var.f287642q = Long.valueOf(SystemClock.elapsedRealtime());
    }
}
