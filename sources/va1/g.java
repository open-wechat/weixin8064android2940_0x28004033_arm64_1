package va1;

import com.tencent.mm.autogen.mmdata.rpt.WeChat_use_weapp_openStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class g {
    public static final f a(long j16, ta1.g scene, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        o.g(scene, "scene");
        f fVar = new f(j16, scene, appBrandOpenMaterialCollection, null, 8, null);
        m2.j(fVar.f380542m, "onBottomSheetShow", null);
        WeChat_use_weapp_openStruct weChat_use_weapp_openStructC = fVar.c();
        weChat_use_weapp_openStructC.p(fVar.f380541l);
        long j17 = fVar.f380530a;
        weChat_use_weapp_openStructC.f59997k = j17;
        weChat_use_weapp_openStructC.f59991e = 1L;
        weChat_use_weapp_openStructC.f59992f = fVar.a();
        weChat_use_weapp_openStructC.f59993g = fVar.b();
        weChat_use_weapp_openStructC.f59994h = 0L;
        weChat_use_weapp_openStructC.k();
        if (ta1.g.ATTACH == fVar.f380531b && j17 == 2) {
            WeChat_use_weapp_openStruct weChat_use_weapp_openStructC2 = fVar.c();
            weChat_use_weapp_openStructC2.p(fVar.f380541l);
            weChat_use_weapp_openStructC2.f59991e = 5L;
            weChat_use_weapp_openStructC2.f59992f = fVar.a();
            weChat_use_weapp_openStructC2.f59993g = fVar.b();
            weChat_use_weapp_openStructC2.f59994h = 0L;
            weChat_use_weapp_openStructC2.k();
        }
        return fVar;
    }
}
