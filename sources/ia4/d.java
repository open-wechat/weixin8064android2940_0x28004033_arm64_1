package ia4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f268938d;

    /* renamed from: e */
    public final /* synthetic */ int f268939e;

    public d(e eVar, int i16) {
        this.f268938d = eVar;
        this.f268939e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/LanguageChoiceDialog$updateSelectedType$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f268938d;
        eVar.f268944i = this.f268939e;
        eVar.w();
        a aVar = eVar.f268949q;
        if (aVar != null) {
            int i16 = eVar.f268944i;
            l0 l0Var = ((r) aVar).f268997a;
            e eVar2 = l0Var.f268966J;
            if (eVar2 != null) {
                eVar2.dismiss();
            }
            l0Var.N.edit().putInt(l0Var.M, i16).apply();
            if (i16 != l0Var.f268983x) {
                if (w4.s(l0Var.getContext())) {
                    l0Var.f268969h = false;
                    l0Var.P = false;
                    long j16 = l0Var.f268968g;
                    com.tencent.mm.plugin.transvoice.model.g gVar = l0Var.f268967f;
                    gVar.f165413k = j16;
                    gVar.f165416n = 0;
                    gVar.f165417o = 0L;
                    gVar.f165418p = 0;
                    gVar.f165421s = 0;
                    gVar.f165422t = 0;
                    gVar.f165423u = 0;
                    l0Var.D();
                    q3 q3Var = l0Var.L;
                    if (q3Var != null) {
                        q3Var.sendEmptyMessageDelayed(5000, 5000L);
                    }
                    e4 e4Var = l0Var.H;
                    if (e4Var != null) {
                        e4Var.c(500L, 500L);
                    }
                    l0Var.f268983x = i16;
                    long jNanoTime = System.nanoTime() & KeyboardMap.kValueMask;
                    if (jNanoTime < 0) {
                        jNanoTime = Math.abs(jNanoTime);
                    }
                    gw0.z zVar = new gw0.z(String.valueOf(jNanoTime));
                    gw0.z zVar2 = l0Var.f268985y;
                    if (zVar2 != null) {
                        zVar2.a(zVar);
                    }
                    com.tencent.mm.plugin.transvoice.model.e eVar3 = new com.tencent.mm.plugin.transvoice.model.e(zVar, i16, new k0(l0Var));
                    l0Var.f268982w = eVar3;
                    eVar3.d();
                } else {
                    Context context = l0Var.getContext();
                    com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                    aVar2.f198335s = l0Var.getContext().getResources().getString(R.string.wu);
                    aVar2.f198338v = l0Var.getContext().getResources().getString(R.string.h7x);
                    aVar2.W = l0Var.getContext().getResources().getColor(R.color.Link_100);
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                    g0Var.e(aVar2);
                    com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar2.f198329m;
                    if (a0Var != null) {
                        a0Var.a(g0Var.f198412r);
                    }
                    g0Var.show();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/LanguageChoiceDialog$updateSelectedType$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
