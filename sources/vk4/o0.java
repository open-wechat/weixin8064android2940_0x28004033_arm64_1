package vk4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import qr.d1;

/* loaded from: classes6.dex */
public abstract class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f384076a = new LinkedHashMap();

    public static final void a(String str, String str2) {
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                if (i.l(str)) {
                    f384076a.remove(str2);
                    m2.j("MicroMsg.WebViewRestorePageHelper", "remove start get service", null);
                    d1 d1Var = (d1) bv4.n0.c(d1.class);
                    if (d1Var == null) {
                        m2.s("MicroMsg.WebViewRestorePageHelper", "ISecRecoveryDataService is null, skip", null);
                        return;
                    }
                    m2.j("MicroMsg.WebViewRestorePageHelper", "remove start unregister, url: " + str + ", key: " + str2, null);
                    ((so3.y) d1Var).fa(str2, 1);
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.WebViewRestorePageHelper", "url is nullOrEmpty", null);
    }
}
