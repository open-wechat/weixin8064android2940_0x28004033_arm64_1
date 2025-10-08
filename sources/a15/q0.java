package a15;

import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import vr.c2;

/* loaded from: classes6.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f646d;

    /* renamed from: e */
    public final /* synthetic */ Activity f647e;

    /* renamed from: f */
    public final /* synthetic */ WindowManager f648f;

    public q0(a1 a1Var, Activity activity, WindowManager windowManager) {
        this.f646d = a1Var;
        this.f647e = activity;
        this.f648f = windowManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/feature/api/ScreenShotShareService$onScreenShot$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j(a1.f577r, "shareTongue onClick, directly show", null);
        a1 a1Var = this.f646d;
        a1Var.da(this.f647e, this.f648f);
        c2.vh(a1Var, null, 1, null);
        ie0.a.h(this, "com/tencent/mm/ui/feature/api/ScreenShotShareService$onScreenShot$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
