package kc1;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class h implements defpackage.q {

    /* renamed from: a */
    public final /* synthetic */ t8 f288340a;

    public h(t8 t8Var) {
        this.f288340a = t8Var;
    }

    public void a(Bundle bundle) throws NumberFormatException {
        int i16;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        String translateLanguage = bundle.getString("newLanguageCode");
        String string = bundle.getString("sessionId", "");
        boolean z16 = false;
        try {
            kotlin.jvm.internal.o.d(string);
            i16 = Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            i16 = 0;
        }
        m2.j("MicroMsg.AppBrandTranslateLogicWC", "sessionId:" + string + " newLanguageCode: " + translateLanguage + " type:" + i16, null);
        if (translateLanguage != null) {
            if (translateLanguage.length() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            p pVar = new p();
            t8 service = this.f288340a;
            kotlin.jvm.internal.o.g(service, "service");
            kotlin.jvm.internal.o.g(translateLanguage, "translateLanguage");
            HashMap map = new HashMap(1);
            map.put("translateLanguage", translateLanguage);
            map.put("type", Integer.valueOf(i16));
            pVar.t(map);
            pVar.u(service);
            pVar.m();
        }
    }
}
