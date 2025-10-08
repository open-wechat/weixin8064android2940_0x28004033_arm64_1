package ti4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import tb0.r0;

/* loaded from: classes.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3 f364791e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f364792f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f364793g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364794h;

    public b0(kotlin.jvm.internal.c0 c0Var, o3 o3Var, String str, r0 r0Var, kotlin.jvm.internal.c0 c0Var2) {
        this.f364790d = c0Var;
        this.f364791e = o3Var;
        this.f364792f = str;
        this.f364793g = r0Var;
        this.f364794h = c0Var2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$showEducationPopUpWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f364790d.f292771d = true;
        this.f364791e.z();
        r4.H(a3.e()).putBoolean(this.f364792f, false);
        r0 r0Var = this.f364793g;
        if (r0Var != null) {
            r0Var.a(this.f364794h.f292771d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/webview/WebSearchUtils$Companion$showEducationPopUpWindow$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
