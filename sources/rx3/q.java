package rx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class q implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f350638a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f350639b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o3 f350640c;

    public q(di5.q qVar, String str, o3 o3Var) {
        this.f350638a = qVar;
        this.f350639b = str;
        this.f350640c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$leftClickFunc$1");
        HashMap map = new HashMap();
        map.put("ret", 4);
        map.put("err_msg", "get_location:user_cancel");
        di5.q qVar = this.f350638a;
        if (qVar != null) {
            qVar.invoke(this.f350639b, "GEO", map);
        }
        this.f350640c.z();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.h5component.RequestGeoLocationHelper$showLBSAuthDialog$leftClickFunc$1");
    }
}
