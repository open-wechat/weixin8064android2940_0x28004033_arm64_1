package lt1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300385d;

    public w(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300385d = springLuckyEggActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SpringLuckyEggActivity", "setupViews: click close", null);
        SpringLuckyEggActivity springLuckyEggActivity = this.f300385d;
        r1 r1Var = new r1(springLuckyEggActivity);
        r1Var.t(springLuckyEggActivity.getString(R.string.bsy));
        r1Var.g(springLuckyEggActivity.getString(R.string.bsx));
        r1Var.n(springLuckyEggActivity.getString(R.string.bsv));
        r1Var.b(new v(springLuckyEggActivity));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringLuckyEggActivity$setupViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
