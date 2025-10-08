package w94;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import di5.l;
import h94.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f389979d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar) {
        super(1);
        this.f389979d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e0 state = (e0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof n94.a)) {
            f fVar = this.f389979d;
            Bundle bundleExtra = fVar.getActivity().getIntent().getBundleExtra("key_extra_data");
            if (bundleExtra != null) {
                AppCompatActivity activity = fVar.getActivity();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198333q = ao.b.decodeResource(fVar.getActivity().getResources(), R.raw.dialog_successful_icon, null);
                aVar.D = false;
                aVar.T = 3;
                aVar.A = false;
                aVar.B = false;
                aVar.f198319c = fVar.getActivity().getString(R.string.f46913bb2);
                aVar.R = 17;
                g0 g0Var = new g0(activity, R.style.f50314wd);
                g0Var.e(aVar);
                a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.u(fVar.getActivity().getString(R.string.bay, bundleExtra.getString("_openbusinessview_app_name", "")), true, new d(bundleExtra, bundleExtra.getString("_openbusinessview_package_name", "")));
                g0Var.x(fVar.getActivity().getString(R.string.f46916bb5), true, e.f389983d);
                g0Var.v(fVar.getActivity().getResources().getColor(R.color.f35572fp));
                g0Var.show();
                ql3.f.INSTANCE.c(17080, 42, 1);
            }
        }
        return f0.f319900a;
    }
}
