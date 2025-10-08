package ph1;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i1 implements View.OnTouchListener {

    /* renamed from: d */
    public int f327206d;

    /* renamed from: e */
    public int f327207e;

    /* renamed from: f */
    public float f327208f;

    /* renamed from: g */
    public float f327209g;

    /* renamed from: h */
    public int f327210h;

    /* renamed from: i */
    public int f327211i;

    /* renamed from: m */
    public final /* synthetic */ WindowManager.LayoutParams f327212m;

    /* renamed from: n */
    public final /* synthetic */ WindowManager f327213n;

    /* renamed from: o */
    public final /* synthetic */ View f327214o;

    public i1(WindowManager.LayoutParams layoutParams, WindowManager windowManager, View view) {
        this.f327212m = layoutParams;
        this.f327213n = windowManager;
        this.f327214o = view;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(event, "event");
        int action = event.getAction();
        WindowManager.LayoutParams layoutParams = this.f327212m;
        if (action == 0) {
            this.f327206d = layoutParams.x;
            this.f327207e = layoutParams.y;
            this.f327208f = event.getRawX();
            this.f327209g = event.getRawY();
            int[] iArrS = ah0.v.s(v16);
            this.f327210h = iArrS[0];
            this.f327211i = iArrS[1];
            ie0.a.i(true, this, "com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        if (action != 2) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int rawX = (int) (event.getRawX() - this.f327208f);
        int rawY = (int) (event.getRawY() - this.f327209g);
        int i16 = this.f327206d;
        int i17 = i16 - rawX;
        if (i17 <= 0) {
            i17 = 0;
        }
        layoutParams.x = i17;
        int i18 = this.f327210h;
        if (i18 < (-rawX)) {
            layoutParams.x = i16 + i18;
        }
        int i19 = this.f327207e;
        int i26 = i19 - rawY;
        layoutParams.y = i26 > 0 ? i26 : 0;
        int i27 = this.f327211i;
        if (i27 < (-rawY)) {
            layoutParams.y = i19 + i27;
        }
        this.f327213n.updateViewLayout(this.f327214o, layoutParams);
        ie0.a.i(true, this, "com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
