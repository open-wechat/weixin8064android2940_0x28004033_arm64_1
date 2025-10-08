package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import android.util.ArrayMap;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap;
import com.tencent.mm.plugin.appbrand.appcache.ta;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import com.tencent.mm.plugin.appbrand.launching.e8;
import com.tencent.mm.plugin.appbrand.launching.p3;
import com.tencent.mm.plugin.appbrand.launching.r4;
import com.tencent.mm.plugin.appbrand.launching.u3;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.x0;
import wq4.u20;

/* loaded from: classes8.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f79416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f79417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f79418f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79419g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e1 e1Var, m mVar, WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, Continuation continuation) {
        super(2, continuation);
        this.f79417e = e1Var;
        this.f79418f = mVar;
        this.f79419g = wAMagicBrushFrameLaunchParams;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f79417e, this.f79418f, this.f79419g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        List listC;
        WxaPkgWrappingInfo wxaPkgWrappingInfo;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f79416d;
        e1 e1Var = this.f79417e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((b3) e1Var).c0();
            this.f79416d = 1;
            if (e1Var.f(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
        }
        c cVar = (c) this.f79418f.a();
        i0 version = (i0) e1Var.c();
        String str3 = this.f79419g.f79373h;
        QualitySession qualitySession = (QualitySession) cVar.f13179a.a(cVar, b91.c.f13178c[0]);
        u20 getUrlCgiCommRequestSource = (u20) ((oh5.n) cVar.f79391g).getValue();
        kotlin.jvm.internal.o.g(version, "version");
        kotlin.jvm.internal.o.g(getUrlCgiCommRequestSource, "getUrlCgiCommRequestSource");
        this.f79416d = 2;
        boolean z16 = str3 == null || str3.length() == 0;
        String str4 = version.f371815a;
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = version.f371817c;
        if (z16) {
            listC = ph5.b0.c(ModulePkgInfo.MAIN_MODULE_NAME);
            str = ModulePkgInfo.MAIN_MODULE_NAME;
            str2 = "moduleList";
        } else {
            List moduleList = wxaAttributes$WxaVersionInfo.f73031o;
            kotlin.jvm.internal.o.f(moduleList, "moduleList");
            str = ModulePkgInfo.MAIN_MODULE_NAME;
            str2 = "moduleList";
            WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo = (WxaAttributes$WxaVersionModuleInfo) da1.h0.b(moduleList, str3, "WAMagicBrushFrameLaunchPkgFetcher for appId:" + str4, false, 4, null);
            String str5 = wxaAttributes$WxaVersionModuleInfo != null ? wxaAttributes$WxaVersionModuleInfo.f73043d : null;
            if (str5 == null) {
                str5 = str;
            }
            listC = ph5.b0.c(str5);
        }
        Map mapB = e8.f79710a.b(wxaAttributes$WxaVersionInfo, str4, true);
        b91.t tVar = new b91.t(version, version.f371816b, wxaAttributes$WxaVersionInfo);
        Iterator it = ((ArrayMap) mapB).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            wxaPkgWrappingInfo = tVar.f13213a;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String moduleName = (String) entry.getKey();
            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo = (WxaAttributes$WxaWidgetInfo) entry.getValue();
            boolean zB = kotlin.jvm.internal.o.b(str, moduleName);
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo2 = tVar.f13214b;
            if (zB) {
                wxaPkgWrappingInfo.f71012md5 = wxaAttributes$WxaWidgetInfo.f73054e;
                wxaPkgWrappingInfo.independent = true;
                wxaPkgWrappingInfo.pkgVersion = wxaAttributes$WxaVersionInfo2.f73023d;
            } else {
                LinkedList linkedList = wxaPkgWrappingInfo.f71039g;
                ModulePkgInfo modulePkgInfo = new ModulePkgInfo();
                List list = wxaAttributes$WxaVersionInfo2.f73031o;
                kotlin.jvm.internal.o.f(list, str2);
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (kotlin.jvm.internal.o.b(moduleName, ((WxaAttributes$WxaVersionModuleInfo) next).f73043d)) {
                        break;
                    }
                }
                kotlin.jvm.internal.o.d(next);
                WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo2 = (WxaAttributes$WxaVersionModuleInfo) next;
                modulePkgInfo.name = moduleName;
                modulePkgInfo.f71012md5 = wxaAttributes$WxaWidgetInfo.f73054e;
                modulePkgInfo.independent = wxaAttributes$WxaVersionModuleInfo2.f73045f;
                modulePkgInfo.aliases = wxaAttributes$WxaVersionModuleInfo2.f73047h;
                modulePkgInfo.pkgVersion = wxaAttributes$WxaVersionInfo2.f73023d;
                linkedList.add(modulePkgInfo);
            }
            List list2 = wxaAttributes$WxaWidgetInfo.f73055f;
            if (!(list2 == null || list2.isEmpty())) {
                WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap = wxaPkgWrappingInfo.f71041i;
                kotlin.jvm.internal.o.d(wxaRuntimeModulePluginListMap);
                List listB = r4.b(wxaAttributes$WxaWidgetInfo.f73055f);
                kotlin.jvm.internal.o.g(moduleName, "moduleName");
                if (listB != null && !listB.isEmpty()) {
                    wxaRuntimeModulePluginListMap.f71043d.put(new ta(moduleName), listB);
                }
            }
        }
        WxaRuntimeModulePluginListMap wxaRuntimeModulePluginListMap2 = wxaPkgWrappingInfo.f71041i;
        if (wxaRuntimeModulePluginListMap2 != null) {
            wxaRuntimeModulePluginListMap2.e();
        }
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        u3.f80354a.a(version.f371815a, version.f371817c, version.f371816b, listC, mapB, qualitySession, new a0(tVar, rVar), b0.f79387d, (28672 & 256) != 0 ? p3.f80004d : new c0(rVar), false, getUrlCgiCommRequestSource, (28672 & 2048) != 0 ? null : null, (28672 & 4096) != 0 ? null : null, (28672 & 8192) != 0 ? null : null, (28672 & 16384) != 0 ? null : null);
        Object objI = rVar.i();
        uh5.a aVar2 = uh5.a.f373049d;
        return objI == aVar ? aVar : objI;
    }
}
