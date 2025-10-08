package ti4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import tb0.r0;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f364786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f364787f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f364788g;

    public a0(kotlin.jvm.internal.c0 c0Var, o3 o3Var, String str, r0 r0Var) {
        this.f364785d = c0Var;
        this.f364786e = o3Var;
        this.f364787f = str;
        this.f364788g = r0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$showEducationPopUpWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364785d.f292771d = true;
        this.f364786e.z();
        r4.H(a3.e()).putBoolean(this.f364787f, true);
        r0 r0Var = this.f364788g;
        if (r0Var != null) {
            r0Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$showEducationPopUpWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
