package lt1;

import android.view.View;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300382d;

    public t(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300382d = springLuckyEggActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SpringLuckyEggActivity.f92061o;
        SpringLuckyEggActivity springLuckyEggActivity = this.f300382d;
        pp.n nVar = (pp.n) springLuckyEggActivity.P6().f300336q.getValue();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18916, ht1.k.f264786e, "", 22, "", "", "", "", "", ht1.k.f264788g, Long.valueOf(nVar != null ? nVar.f329329u : 0L));
        SpringLuckyEggActivity.L6(springLuckyEggActivity, springLuckyEggActivity.P6().f300335p.getValue());
        ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
