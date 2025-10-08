package lt1;

import android.view.View;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300383d;

    public u(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300383d = springLuckyEggActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SpringLuckyEggActivity", "clicked bottom title", null);
        int i16 = SpringLuckyEggActivity.f92061o;
        SpringLuckyEggActivity springLuckyEggActivity = this.f300383d;
        if (springLuckyEggActivity.P6().f300334o.getValue() == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        pp.n nVar = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, ht1.k.f264786e, "", 10, "", "", "", "", "", ht1.k.f264788g, Long.valueOf(nVar != null ? nVar.f329329u : 0L));
        SpringLuckyEggActivity.L6(springLuckyEggActivity, springLuckyEggActivity.P6().f300334o.getValue());
        ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
