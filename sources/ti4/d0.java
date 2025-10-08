package ti4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import tb0.r0;
import tw4.g3;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f364801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f364802e;

    public d0(g3 g3Var, r0 r0Var) {
        this.f364801d = g3Var;
        this.f364802e = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastCommentDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r4.H(a3.e()).putBoolean("tophitory_show_comment_dialog", true);
        g3 g3Var = this.f364801d;
        g3Var.T = true;
        g3Var.z();
        r0 r0Var = this.f364802e;
        if (r0Var != null) {
            r0Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastCommentDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
