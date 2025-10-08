package th1;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import hl.r2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o1 extends ob3.a {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f364512h = {131072, 131075, 131081};

    /* renamed from: d, reason: collision with root package name */
    public h1 f364513d;

    /* renamed from: e, reason: collision with root package name */
    public r2 f364514e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f364515f;

    /* renamed from: g, reason: collision with root package name */
    public ft4.f f364516g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364515f = oh5.h.a(new j1(this));
    }

    public static final void I3(o1 o1Var) {
        ((k7) ((oh5.n) o1Var.f364515f).getValue()).b();
        r2 r2Var = o1Var.f364514e;
        if (r2Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r2Var.d().setVisibility(8);
        AppCompatActivity activity = o1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).removeSearchMenu();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View rootView = getRootView();
        r2 r2Var = new r2(rootView);
        this.f364514e = r2Var;
        if (r2Var.f262904c == null) {
            r2Var.f262904c = rootView.findViewById(R.id.tte);
        }
        View view = r2Var.f262904c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSearchContactUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r2 r2Var2 = this.f364514e;
        if (r2Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (r2Var2.f262904c == null) {
            r2Var2.f262904c = r2Var2.f262902a.findViewById(R.id.tte);
        }
        r2Var2.f262904c.setOnClickListener(new i1(this));
    }
}
