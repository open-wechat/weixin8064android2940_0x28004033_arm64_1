package rx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.m3;
import kotlin.jvm.internal.c0;

/* loaded from: classes4.dex */
public final class p implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f350635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f350636b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l3 f350637c;

    public p(c0 c0Var, l3 l3Var, l3 l3Var2) {
        this.f350635a = c0Var;
        this.f350636b = l3Var;
        this.f350637c = l3Var2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        SnsMethodCalculate.markStartTimeMs("dismiss", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$3");
        if (this.f350635a.f292771d) {
            this.f350636b.a();
        } else {
            this.f350637c.a();
        }
        SnsMethodCalculate.markEndTimeMs("dismiss", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$3");
    }
}
