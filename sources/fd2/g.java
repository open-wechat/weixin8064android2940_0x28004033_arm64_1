package fd2;

import android.content.res.Configuration;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.q1;
import com.tencent.mm.ui.x9;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class g implements x9 {

    /* renamed from: d */
    public int f227875d;

    /* renamed from: e */
    public final /* synthetic */ u f227876e;

    public g(u uVar) {
        this.f227876e = uVar;
    }

    @Override // com.tencent.mm.ui.x9
    public void onConfigurationChanged(Configuration it) {
        q1 q1Var;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.orientation != this.f227875d) {
            WeakReference weakReference = this.f227876e.f227909i;
            if (weakReference != null && (q1Var = (q1) weakReference.get()) != null && q1Var.isShowing()) {
                ((m1) q1Var).dismiss();
            }
            this.f227875d = it.orientation;
        }
    }
}
