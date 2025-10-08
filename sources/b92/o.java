package b92;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.ktv.view.KTVInteractiveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;

/* loaded from: classes3.dex */
public final class o implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KTVInteractiveWidget f13336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ka2.w f13338f;

    public o(KTVInteractiveWidget kTVInteractiveWidget, String str, ka2.w wVar) {
        this.f13336d = kTVInteractiveWidget;
        this.f13337e = str;
        this.f13338f = wVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.q0 q0Var = (zd2.q0) obj;
        int iOrdinal = q0Var.f444005a.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                m2.j("KTVInteractiveWidget", "send flower intercept / no enough wecoin", null);
                return;
            }
            return;
        }
        rg0.j1.u().d().x(y2.USERINFO_FINDER_LIVE_KTV_SEND_GIFT_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        m2.j("KTVInteractiveWidget", "send flower success", null);
        Bundle bundle = q0Var.f444007c;
        if (kotlin.jvm.internal.o.b(bundle.getString("PARAM_FINDER_LIVE_GIFT_ID"), this.f13336d.f105775g)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("gift_thumb_url", this.f13337e);
            bundle2.putBoolean("gift_is_long_click", bundle.getBoolean("PARAM_FINDER_LIVE_IS_LONG_CLICK_GIFT", false));
            this.f13338f.f287993p.statusChange(aj0.b.T, bundle2);
        }
    }
}
