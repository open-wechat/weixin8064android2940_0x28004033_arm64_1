package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityRuntimeStateStruct;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f83132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ QualitySession f83133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83134f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, QualitySession qualitySession, AppBrandInitConfigWC appBrandInitConfigWC) {
        super(0);
        this.f83132d = i16;
        this.f83133e = qualitySession;
        this.f83134f = appBrandInitConfigWC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.a
    public Object invoke() {
        int i16;
        LinkedList linkedList = new LinkedList();
        String[] strArr = rg0.j1.f345510l;
        int i17 = 0;
        while (true) {
            i16 = this.f83132d;
            if (i17 >= 5) {
                break;
            }
            String str = a3.f181961b + strArr[i17];
            if (!kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, str)) {
                if (a3.r(str)) {
                    IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(str, IPCVoid.f64407d, i.class);
                    i16 = iPCInteger != null ? iPCInteger.f64404d : 0;
                } else {
                    i16 = -1;
                }
            }
            linkedList.addLast(Integer.valueOf(i16));
            i17++;
        }
        WeAppQualityRuntimeStateStruct weAppQualityRuntimeStateStruct = new WeAppQualityRuntimeStateStruct();
        QualitySession qualitySession = this.f83133e;
        weAppQualityRuntimeStateStruct.f59739d = weAppQualityRuntimeStateStruct.b("InstanceId", qualitySession.f83042d, true);
        weAppQualityRuntimeStateStruct.f59740e = weAppQualityRuntimeStateStruct.b("AppId", qualitySession.f83043e, true);
        weAppQualityRuntimeStateStruct.f59741f = qualitySession.f83047i;
        int i18 = qualitySession.f83044f;
        weAppQualityRuntimeStateStruct.f59742g = i18 != 1 ? i18 != 2 ? i18 != 3 ? null : fl.c0.demo : fl.c0.debug : fl.c0.release;
        weAppQualityRuntimeStateStruct.f59743h = qualitySession.f83045g;
        weAppQualityRuntimeStateStruct.f59744i = qualitySession.f83046h;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if ((((Number) obj).intValue() >= 0) != false) {
                arrayList.add(obj);
            }
        }
        weAppQualityRuntimeStateStruct.f59745j = arrayList.size() - (this.f83134f.Y1 ? 1L : 0L);
        weAppQualityRuntimeStateStruct.f59746k = i16;
        weAppQualityRuntimeStateStruct.f59747l = weAppQualityRuntimeStateStruct.b("distribution", ym5.l.h(linkedList, "_"), true);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.f181961b);
        sb6.append(":tools");
        weAppQualityRuntimeStateStruct.f59748m = a3.r(sb6.toString()) ? 1L : 0L;
        weAppQualityRuntimeStateStruct.k();
        return oh5.f0.f319900a;
    }
}
