package gq2;

import android.view.View;
import com.tencent.mm.plugin.fingerprint.ui.SoterPayTestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SoterPayTestUI f255393d;

    public h0(SoterPayTestUI soterPayTestUI) {
        this.f255393d = soterPayTestUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SoterPayTestUI", "hy: start get challenge", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1586, this.f255393d);
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
        s1Var.g(new eq2.a(0));
        ie0.a.h(this, "com/tencent/mm/plugin/fingerprint/ui/SoterPayTestUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
