package lt1;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringCardActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringCardActivity f300303d;

    public a(SpringCardActivity springCardActivity) {
        this.f300303d = springCardActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/eggspring/ui/SpringCardActivity$boundView$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: ");
        SpringCardActivity springCardActivity = this.f300303d;
        sb6.append(springCardActivity.f92058h);
        m2.j("MicroMsg.SpringCardActivity", sb6.toString(), null);
        if (springCardActivity.f92058h) {
            ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringCardActivity$boundView$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        springCardActivity.f92058h = true;
        ah0.v.B(springCardActivity.f92060m);
        ah0.v.U(1000L, springCardActivity.f92060m);
        int color = springCardActivity.getContext().getResources().getColor(R.color.a6x);
        Intent intent = new Intent();
        intent.putExtra("customize_status_bar_color", color);
        intent.putExtra("webview_bg_color_rsID", R.color.a6x);
        intent.putExtra("from_shortcut", true);
        intent.putExtra("disable_minimize", true);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.p);
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
        oq4.l.n(springCardActivity, "webview", ".ui.tools.WebViewUI", intent, 1001);
        springCardActivity.overridePendingTransition(R.anim.df, R.anim.p);
        ie0.a.h(this, "com/tencent/mm/plugin/eggspring/ui/SpringCardActivity$boundView$clickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
