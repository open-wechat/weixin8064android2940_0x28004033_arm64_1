package et3;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f223913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f223913d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainerContent$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainerContent$2");
        FrameLayout frameLayout = (FrameLayout) this.f223913d.C3().findViewById(R.id.f40147qh5);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainerContent$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC$bottomContainerContent$2");
        return frameLayout;
    }
}
