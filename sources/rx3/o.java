package rx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.c0;

/* loaded from: classes4.dex */
public final class o implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f350631a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f350632b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f350633c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f350634d;

    public o(boolean z16, l3 l3Var, c0 c0Var, o3 o3Var) {
        this.f350631a = z16;
        this.f350632b = l3Var;
        this.f350633c = c0Var;
        this.f350634d = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$2");
        if (this.f350631a) {
            this.f350633c.f292771d = true;
            this.f350634d.z();
        } else {
            this.f350632b.a();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$2");
    }
}
