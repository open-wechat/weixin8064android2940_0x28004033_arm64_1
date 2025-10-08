package ti4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import tb0.r0;
import tw4.g3;

/* loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f364823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f364824f;

    public h0(kotlin.jvm.internal.c0 c0Var, g3 g3Var, r0 r0Var) {
        this.f364822d = c0Var;
        this.f364823e = g3Var;
        this.f364824f = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastInitDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364822d.f292771d = true;
        g3 g3Var = this.f364823e;
        g3Var.z();
        r4.H(a3.e()).putBoolean("tophitory_show_init_dialog", false);
        r0 r0Var = this.f364824f;
        if (r0Var != null) {
            r0Var.a(g3Var.T);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastInitDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
