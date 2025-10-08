package fu4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f233682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233684f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233685g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0 f233686h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v1 f233687i;

    public f(Activity activity, h0 h0Var, g0 g0Var, di5.l lVar, c0 c0Var, v1 v1Var) {
        this.f233682d = activity;
        this.f233683e = h0Var;
        this.f233684f = g0Var;
        this.f233685g = lVar;
        this.f233686h = c0Var;
        this.f233687i = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f233727a;
        m2.j("PermissionSwitchCheckUtil", "[showBusinessPermissionDialogUI] click confirm " + this.f233682d + ", permission:" + this.f233683e + ", business:" + this.f233684f, null);
        di5.l lVar = this.f233685g;
        if (lVar != null) {
            lVar.invoke(4);
        }
        this.f233686h.f292771d = true;
        this.f233687i.o();
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
