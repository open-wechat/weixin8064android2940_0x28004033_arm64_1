package lh2;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.plugin.report.service.f0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public final class d0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298130d;

    public d0(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298130d = nearbyPersonV1UIC;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298130d;
        nearbyPersonV1UIC.f115169x = true;
        f0.e(11);
        if (nearbyPersonV1UIC.f298125d != null) {
            s1 s1VarD = j1.d();
            Object obj = nearbyPersonV1UIC.f298125d;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            s1VarD.d((n1) obj);
        }
        m2.j("NearbyPersonUIC", "showLoadingDialog  [loading cancel] cancel in loading", null);
        if (nearbyPersonV1UIC.f115164s) {
            return;
        }
        m2.j("NearbyPersonUIC", "showLoadingDialog [loading cancel] cancel in first loading", null);
    }
}
