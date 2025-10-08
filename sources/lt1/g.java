package lt1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes4.dex */
public final class g implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300325d;

    public g(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300325d = springLuckyEggActivity;
    }

    @Override // androidx.lifecycle.k0
    public final void onChanged(Object obj) {
        SpringLuckyEggActivity springLuckyEggActivity = this.f300325d;
        int iM6 = SpringLuckyEggActivity.M6(springLuckyEggActivity, (String) obj, R.color.a6x);
        z zVar = springLuckyEggActivity.f92064g;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("viewBinding");
            throw null;
        }
        zVar.f300388a.setBackgroundColor(iM6);
        springLuckyEggActivity.setActionbarColor(iM6);
        springLuckyEggActivity.getWindow().setStatusBarColor(0);
        springLuckyEggActivity.getWindow().setNavigationBarColor(0);
    }
}
