package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class p implements ra1.c1 {

    /* renamed from: b */
    public final /* synthetic */ String f301804b;

    /* renamed from: c */
    public final /* synthetic */ h f301805c;

    /* renamed from: d */
    public final /* synthetic */ m4 f301806d;

    /* renamed from: e */
    public final /* synthetic */ List f301807e;

    /* renamed from: f */
    public final /* synthetic */ q f301808f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f301809g;

    public p(String str, h hVar, m4 m4Var, List list, q qVar, di5.a aVar) {
        this.f301804b = str;
        this.f301805c = hVar;
        this.f301806d = m4Var;
        this.f301807e = list;
        this.f301808f = qVar;
        this.f301809g = aVar;
    }

    @Override // ra1.c1
    public final void a(Runnable openTask) {
        SnsMethodCalculate.markStartTimeMs("executeOrDefer", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2");
        kotlin.jvm.internal.o.g(openTask, "openTask");
        String str = this.f301804b;
        com.tencent.mm.sdk.platformtools.m2.j(str, "tryEnable, open", null);
        h hVar = this.f301805c;
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getCoroutineScope", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        SnsMethodCalculate.markEndTimeMs("getCoroutineScope", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$Params");
        ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(hVar.f301723a, null, null, new n(this.f301806d, this.f301805c, this.f301807e, this.f301804b, this.f301808f, this.f301809g, openTask, null), 3, null)).N(new o(str));
        SnsMethodCalculate.markEndTimeMs("executeOrDefer", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials$tryEnable$2");
    }
}
