package nr3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uq3.z0 f313562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f313563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f313564f;

    public c0(d0 d0Var, uq3.z0 z0Var, SnsInfo snsInfo) {
        this.f313564f = d0Var;
        this.f313562d = z0Var;
        this.f313563e = snsInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/helper/AdGameGiftTagHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("AdGameGiftTagHelper", "click mWxaGameGiftTagViewContent", null);
        uq3.z0 z0Var = this.f313562d;
        if (z0Var.a() != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
            d0 d0Var = this.f313564f;
            au3.n nVar = d0Var.f313590e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
            if (nVar != null) {
                z0Var.a().f152819a = 20;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
                au3.n nVar2 = d0Var.f313590e;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
                nVar2.n(new au3.c(z0Var.a(), this.f313563e));
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
                au3.n nVar3 = d0Var.f313590e;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper");
                nVar3.k(view);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/AdGameGiftTagHelper$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.AdGameGiftTagHelper$1");
    }
}
