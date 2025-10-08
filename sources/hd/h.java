package hd;

import com.tencent.cso.CsoLoader;
import com.tencent.luggage.sdk.jsapi.component.service.s1;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class h implements hg.c {
    public h(a aVar) {
    }

    @Override // hg.c
    public String a(String str) {
        int i16 = MagicBrush.f30025p;
        return str.equals("mmbox2d") ? s1.a("libmmbox2d_v8_13_2") : str.equals("mmphysx") ? s1.a("libmmphysx_v8_13_2") : d0.g(str);
    }

    @Override // hg.c
    public void loadLibrary(String str) {
        int i16 = MagicBrush.f30025p;
        if (str.equals("mmbox2d")) {
            String strA = s1.a("libmmbox2d_v8_13_2");
            if (strA == null) {
                m2.e("Luggage.AppBrandGameServiceLogicImp", "libmmbox2d.so path is null", null);
                return;
            } else {
                m2.j("Luggage.AppBrandGameServiceLogicImp", "load libmmbox2d.so by path: %s", strA);
                CsoLoader.h(strA);
                return;
            }
        }
        if (str.equals("mmphysx")) {
            String strA2 = s1.a("libmmphysx_v8_13_2");
            if (strA2 == null) {
                m2.e("Luggage.AppBrandGameServiceLogicImp", "libmmphysx.so path is null", null);
                return;
            } else {
                m2.j("Luggage.AppBrandGameServiceLogicImp", "load libmmphysx.so by path: %s", strA2);
                CsoLoader.h(strA2);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/game/jsapi/component/service/AppBrandGameServiceLogicImp$6", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/luggage/game/jsapi/component/service/AppBrandGameServiceLogicImp$6", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
