package ib1;

import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public class s0 implements p0 {
    @Override // ib1.p0
    public void Z5(com.tencent.mm.plugin.appbrand.jsapi.l lVar, final String str) {
        s4.b(new Runnable() { // from class: ib1.s0$$a
            @Override // java.lang.Runnable
            public final void run() {
                co.a.makeText(a3.f181960a, String.format("jsapi banned %s", str), 0).show();
            }
        });
    }
}
