package th1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f364541d;

    public u1(w1 w1Var) {
        this.f364541d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectContactBottomUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f364541d;
        ft4.f fVarD3 = w1Var.f364555e;
        if (fVarD3 == null) {
            fVarD3 = w1Var.D3();
            w1Var.f364555e = fVarD3;
        }
        if (fVarD3 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectContactBottomUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        fVarD3.v(new d(e.f364446g, null));
        AppCompatActivity activity = w1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", (String[]) ((b2) fVarD3.getState()).f364427n.toArray(new String[0]));
        mMActivity.setResult(-1, intent);
        mMActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamSelectContactBottomUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
