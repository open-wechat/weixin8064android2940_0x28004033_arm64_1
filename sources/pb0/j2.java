package pb0;

import android.content.Context;
import java.util.ArrayList;

@cv4.b(dependencies = {com.tencent.mm.plugin.zero.t0.class})
/* loaded from: classes10.dex */
public class j2 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public volatile rf4.p1 f326280d;

    public j2() {
        if (rf4.p1.f345096a == null) {
            rf4.p1.f345096a = new rf4.p1();
        }
        this.f326280d = rf4.p1.f345096a;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f326280d.getClass();
        ArrayList arrayList = rf4.p1.f345097b;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        eo.d0.o("tenpay_utils");
        com.tencent.mm.wallet_core.model.j.b().e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        so4.b.b(new i2(), "//cleanpaycn");
    }
}
