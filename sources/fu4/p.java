package fu4;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;
import yt4.g0;
import yt4.h0;

/* loaded from: classes8.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f233715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f233716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f233717f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f233718g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f233719h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f233720i;

    public p(c0 c0Var, v1 v1Var, Activity activity, h0 h0Var, g0 g0Var, di5.l lVar) {
        this.f233715d = c0Var;
        this.f233716e = v1Var;
        this.f233717f = activity;
        this.f233718g = h0Var;
        this.f233719h = g0Var;
        this.f233720i = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showRequestPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f233715d.f292771d = true;
        this.f233716e.o();
        t tVar = t.f233727a;
        g0 g0Var = this.f233719h;
        di5.l lVar = this.f233720i;
        Activity activity = this.f233717f;
        h0 h0Var = this.f233718g;
        t.a(tVar, activity, h0Var, null, new o(activity, h0Var, g0Var, lVar));
        ie0.a.h(this, "com/tencent/mm/sensitive/ui/PermissionSwitchCheckUtil$showRequestPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
