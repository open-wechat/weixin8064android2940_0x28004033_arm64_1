package ty3;

import android.content.pm.PackageManager;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f368190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f368191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f368192f;

    public o(p pVar, String str, LinearLayout linearLayout) {
        this.f368190d = pVar;
        this.f368191e = str;
        this.f368192f = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleSameStyleUIC$dealSecondCutJumpClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk3.c cVar = kk3.c.f290903a;
        p pVar = this.f368190d;
        boolean zB = cVar.b(pVar.getContext(), "com.tencent.phoenix", "A24DC0755072F64C480DC06DCD3412BF");
        int i16 = zB ? R.string.f46385ub : R.string.f46384ua;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SnsMethodCalculate.markStartTimeMs("access$getMPublishId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        String str = pVar.f368198i;
        SnsMethodCalculate.markEndTimeMs("access$getMPublishId$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC");
        l0Var.g(str, 2);
        e1.j(pVar.getContext(), i16, R.string.f46545yv, R.string.f46478x1, R.string.f46319sg, new m(zB, this.f368191e, pVar), new n(this.f368192f, pVar));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleSameStyleUIC$dealSecondCutJumpClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleSameStyleUIC$dealSecondCutJumpClick$1");
    }
}
