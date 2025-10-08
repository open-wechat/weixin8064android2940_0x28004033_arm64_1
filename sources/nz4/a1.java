package nz4;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315629d;

    public a1(j1 j1Var) {
        this.f315629d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initFileDownloadBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f315629d;
        ft4.f fVarD3 = j1Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.i(false));
        }
        AppCompatActivity activity = j1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        v vVar = (v) d05.z.f207384a.a(activity).a(v.class);
        z0 z0Var = new z0(j1Var);
        vVar.getClass();
        jy4.e eVarK3 = vVar.K3();
        String str = eVarK3 != null ? eVarK3.f284747v : null;
        if (str != null ? wk5.n0.y(str, ".apk", false) : false) {
            z16 = true;
            o3 o3Var = new o3(vVar.getContext(), 1, 2, false);
            o3Var.m(vVar.getString(R.string.f46319sg), vVar.getString(R.string.f45765bt));
            o3Var.o(0);
            oj.o0(o3Var.C.getPaint(), 0.8f);
            o3Var.u(vVar.getColor(R.color.a0c));
            s sVar = new s(o3Var);
            t tVar = new t(z0Var, o3Var);
            o3Var.D = sVar;
            o3Var.E = tVar;
            o3Var.q(vVar.getString(R.string.dt9));
            TextView textView = new TextView(vVar.getContext());
            textView.setText(R.string.dt8);
            textView.setTextColor(vVar.getColor(R.color.f35557fa));
            textView.setTextSize(14.0f);
            o3Var.j(textView);
            o3Var.A();
        } else {
            z16 = false;
        }
        if (!z16) {
            ft4.f fVarD32 = j1Var.D3();
            if (fVarD32 != null) {
                fVarD32.v(new jy4.z());
            }
            ft4.f fVarD33 = j1Var.D3();
            if (fVarD33 != null) {
                jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196543m);
                nVar.f284759c = false;
                nVar.f284763k = com.tencent.mm.ui.report.h.f196504g;
                fVarD33.v(nVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initFileDownloadBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
