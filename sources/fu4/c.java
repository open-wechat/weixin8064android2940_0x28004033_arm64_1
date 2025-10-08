package fu4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f233664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f233665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f233666f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f233667g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f233668h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f233669i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f233670m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f233671n;

    public c(di5.l lVar, c0 c0Var, v1 v1Var, Activity activity, h0 h0Var, g0 g0Var, di5.l lVar2, String str) {
        this.f233664d = lVar;
        this.f233665e = c0Var;
        this.f233666f = v1Var;
        this.f233667g = activity;
        this.f233668h = h0Var;
        this.f233669i = g0Var;
        this.f233670m = lVar2;
        this.f233671n = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f233664d;
        if (lVar != null) {
            lVar.invoke(1);
        }
        this.f233665e.f292771d = true;
        this.f233666f.o();
        t tVar = t.f233727a;
        Activity activity = this.f233667g;
        h0 h0Var = this.f233668h;
        g0 g0Var = this.f233669i;
        t.a(tVar, activity, h0Var, g0Var, new b(activity, h0Var, g0Var, this.f233670m, this.f233664d, this.f233671n));
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showBusinessPermissionDialogUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
