package fu4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f233677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233679f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233680g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v1 f233681h;

    public e(Activity activity, h0 h0Var, g0 g0Var, di5.l lVar, v1 v1Var) {
        this.f233677d = activity;
        this.f233678e = h0Var;
        this.f233679f = g0Var;
        this.f233680g = lVar;
        this.f233681h = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f233727a;
        m2.j("PermissionSwitchCheckUtil", "[showBusinessPermissionDialogUI] click cancel " + this.f233677d + ", permission:" + this.f233678e + ", business:" + this.f233679f, null);
        di5.l lVar = this.f233680g;
        if (lVar != null) {
            lVar.invoke(3);
        }
        this.f233681h.o();
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
