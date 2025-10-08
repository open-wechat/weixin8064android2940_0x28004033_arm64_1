package k01;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.modelsimple.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import vr.v1;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f285339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f285340e;

    public d(g gVar, v0 v0Var) {
        this.f285339d = gVar;
        this.f285340e = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder();
        g gVar = this.f285339d;
        sb6.append(gVar.getActivity().getLocalClassName());
        sb6.append(" startLauncher");
        m2.j("MicroMsg.AccountManualAuthUIC", sb6.toString(), null);
        Intent intentB = ((ur.d) ((v1) n0.c(v1.class))).f375172d.b(gVar.getContext());
        intentB.addFlags(67108864);
        v0 v0Var = this.f285340e;
        intentB.putExtra("kstyle_show_bind_mobile_afterauth", v0Var.R());
        intentB.putExtra("kstyle_bind_recommend_show", v0Var.S());
        intentB.putExtra("kstyle_bind_wording", v0Var.T());
        AppCompatActivity activity = gVar.getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/account/uic/AccountManualAuthUIC", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/account/uic/AccountManualAuthUIC", "startLauncher", "(Lcom/tencent/mm/modelsimple/NetSceneManualAuth;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        gVar.getActivity().finish();
    }
}
