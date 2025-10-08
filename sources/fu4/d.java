package fu4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f233672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f233673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f233674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f233675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v1 f233676h;

    public d(Activity activity, h0 h0Var, g0 g0Var, di5.l lVar, v1 v1Var) {
        this.f233672d = activity;
        this.f233673e = h0Var;
        this.f233674f = g0Var;
        this.f233675g = lVar;
        this.f233676h = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = t.f233727a;
        m2.j("PermissionSwitchCheckUtil", "[showBusinessPermissionDialogUI] click close " + this.f233672d + ", permission:" + this.f233673e + ", business:" + this.f233674f, null);
        di5.l lVar = this.f233675g;
        if (lVar != null) {
            lVar.invoke(2);
        }
        this.f233676h.o();
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
