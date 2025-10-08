package rx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.c0;

/* loaded from: classes4.dex */
public final class n implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f350627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f350628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f350629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f350630d;

    public n(boolean z16, l3 l3Var, c0 c0Var, o3 o3Var) {
        this.f350627a = z16;
        this.f350628b = l3Var;
        this.f350629c = c0Var;
        this.f350630d = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$1");
        if (this.f350627a) {
            this.f350629c.f292771d = false;
            this.f350630d.z();
        } else {
            this.f350628b.a();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$1");
    }
}
