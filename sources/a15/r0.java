package a15;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f651d;

    /* renamed from: e */
    public final /* synthetic */ Activity f652e;

    /* renamed from: f */
    public final /* synthetic */ WindowManager f653f;

    public r0(a1 a1Var, Activity activity, WindowManager windowManager) {
        this.f651d = a1Var;
        this.f652e = activity;
        this.f653f = windowManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Window window;
        View decorView;
        IBinder windowToken;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/feature/api/ScreenShotShareService$onScreenShot$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = a1.f577r;
        m2.j(str, "shareTongue onClick, screenshot it still pending, waiting", null);
        a1 a1Var = this.f651d;
        if (a1Var.f583h != null) {
            m2.j(str, "loadShareTongue, shareTongue is already loading, skip", null);
        } else {
            m2.j(str, "loadShareTongue", null);
            View view2 = a1Var.f581f;
            if (view2 != null) {
                View viewFindViewById = view2.findViewById(R.id.u1i);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                View viewFindViewById2 = view2.findViewById(R.id.u1g);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                Activity activity = this.f652e;
                o0 o0Var = new o0(activity);
                o0Var.setClickable(true);
                o0Var.setBackgroundColor(0);
                a1Var.f583h = o0Var;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.format = -3;
                layoutParams.flags = 776;
                layoutParams.type = 1003;
                Activity activity2 = activity instanceof Activity ? activity : null;
                if (activity2 != null && (window = activity2.getWindow()) != null && (decorView = window.getDecorView()) != null && (windowToken = decorView.getWindowToken()) != null) {
                    layoutParams.token = windowToken;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/feature/api/ScreenShotShareService", "loadShareTongue", "(Landroid/content/Context;Landroid/view/WindowManager;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/ui/feature/api/ScreenShotShareService", "loadShareTongue", "(Landroid/content/Context;Landroid/view/WindowManager;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/feature/api/ScreenShotShareService", "loadShareTongue", "(Landroid/content/Context;Landroid/view/WindowManager;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/feature/api/ScreenShotShareService", "loadShareTongue", "(Landroid/content/Context;Landroid/view/WindowManager;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = a1Var.f583h;
                WindowManager windowManager = this.f653f;
                windowManager.addView(view3, layoutParams);
                view2.removeCallbacks(a1Var.f585m);
                p0 p0Var = new p0(a1Var, activity, windowManager);
                a1Var.f585m = p0Var;
                view2.postDelayed(p0Var, 5000L);
            }
        }
        a1Var.f584i = true;
        ie0.a.h(this, "com/tencent/mm/ui/feature/api/ScreenShotShareService$onScreenShot$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
