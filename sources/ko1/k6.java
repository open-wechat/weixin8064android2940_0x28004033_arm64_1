package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f292190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f292191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f292192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f292193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f292194h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f292195i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextView f292196m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f292197n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TextView f292198o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ TextView f292199p;

    public k6(CleanOtherAccountUI cleanOtherAccountUI, View view, View view2, View view3, boolean z16, TextView textView, TextView textView2, boolean z17, TextView textView3, TextView textView4) {
        this.f292190d = cleanOtherAccountUI;
        this.f292191e = view;
        this.f292192f = view2;
        this.f292193g = view3;
        this.f292194h = z16;
        this.f292195i = textView;
        this.f292196m = textView2;
        this.f292197n = z17;
        this.f292198o = textView3;
        this.f292199p = textView4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f292190d.f90399g;
        if (i1Var != null) {
            i1Var.t();
        }
        this.f292190d.f90399g = null;
        View view = this.f292191e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f292192f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f292193g;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$cleanCb$1$onCleanDone$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f292194h) {
            this.f292195i.setText(this.f292190d.getString(R.string.b8k));
            this.f292196m.setVisibility(8);
            this.f292199p.setVisibility(8);
        } else {
            this.f292195i.setText(this.f292190d.getString(R.string.d1f));
            this.f292196m.setVisibility(0);
            if (this.f292197n) {
                CleanOtherAccountUI cleanOtherAccountUI = this.f292190d;
                cleanOtherAccountUI.f90397e = true;
                this.f292198o.setText(cleanOtherAccountUI.getString(R.string.b7r));
                this.f292199p.setText(this.f292190d.getString(R.string.b7s, 5));
                this.f292199p.setVisibility(0);
                j6 j6Var = new j6(this.f292190d, this.f292199p);
                rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
                t0Var.getClass();
                t0Var.z(j6Var, 1000L, false);
            } else {
                this.f292198o.setText(this.f292190d.getString(R.string.apm));
                this.f292199p.setVisibility(8);
            }
        }
        this.f292190d.setResult(-1);
    }
}
