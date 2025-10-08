package ti4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import tb0.r0;
import tw4.g3;

/* loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f364806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f364807f;

    public e0(kotlin.jvm.internal.c0 c0Var, g3 g3Var, r0 r0Var) {
        this.f364805d = c0Var;
        this.f364806e = g3Var;
        this.f364807f = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastCommentDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364805d.f292771d = true;
        g3 g3Var = this.f364806e;
        g3Var.z();
        r4.H(a3.e()).putBoolean("tophitory_show_comment_dialog", false);
        r0 r0Var = this.f364807f;
        if (r0Var != null) {
            r0Var.a(g3Var.T);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$toastCommentDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
