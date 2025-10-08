package ko1;

import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f291898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f291899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f291900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f291901g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f291902h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f291903i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f291904m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f291905n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m6 f291906o;

    public c6(View view, View view2, View view3, TextView textView, CleanOtherAccountUI cleanOtherAccountUI, TextView textView2, int i16, View view4, m6 m6Var) {
        this.f291898d = view;
        this.f291899e = view2;
        this.f291900f = view3;
        this.f291901g = textView;
        this.f291902h = cleanOtherAccountUI;
        this.f291903i = textView2;
        this.f291904m = i16;
        this.f291905n = view4;
        this.f291906o = m6Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        View view = this.f291898d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f291899e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f291900f;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f291901g.setText(this.f291902h.getString(R.string.f46884ey3, 0));
        this.f291903i.setText(this.f291902h.getString(R.string.d4a, Integer.valueOf(this.f291904m)));
        View view4 = this.f291905n;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$2$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f291902h.setBackBtnVisible(false);
        this.f291902h.setBackBtn(z5.f292579d);
        this.f291902h.addOnBackPressListener(a6.f291834a);
        CleanOtherAccountUI cleanOtherAccountUI = this.f291902h;
        if (cleanOtherAccountUI.isSupportNavigationSwipeBack()) {
            cleanOtherAccountUI.getSwipeBackLayout().setEnableGesture(false);
        }
        this.f291902h.f90398f = new CancellationSignal();
        this.f291906o.f292245e = System.currentTimeMillis();
        rd5.u0 u0Var = rd5.t0.f344539d;
        m6 m6Var = this.f291906o;
        CleanOtherAccountUI cleanOtherAccountUI2 = this.f291902h;
        b6 b6Var = new b6(cleanOtherAccountUI2);
        CancellationSignal cancellationSignal = cleanOtherAccountUI2.f90398f;
        io1.y yVar = new io1.y(m6Var);
        ((rd5.t0) u0Var).a(new io1.b0(yVar, true, yVar, cancellationSignal, b6Var));
    }
}
