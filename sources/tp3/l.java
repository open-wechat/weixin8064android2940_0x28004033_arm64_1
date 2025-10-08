package tp3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.g0;
import java.util.Map;

/* loaded from: classes9.dex */
public final class l implements g0 {

    /* renamed from: a */
    public final /* synthetic */ p f366478a;

    public l(p pVar) {
        this.f366478a = pVar;
    }

    @Override // com.tencent.mm.ui.base.preference.g0
    public final void a(View view, Preference preference) {
        String strRa = ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ra(view);
        String str = preference.f186190q;
        if (strRa == null || wk5.n0.K(strRa)) {
            strRa = str;
        }
        Map mapJ3 = this.f366478a.J3(preference);
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(view, strRa);
        ((kq1.a) aVar.ae(view, 16, 33328)).Xd(view, mapJ3);
    }
}
