package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardExposeReportStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class yr extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ js f105305a;

    public yr(js jsVar) {
        this.f105305a = jsVar;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTimelineLbsMixPresenter", "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        js jsVar = this.f105305a;
        MMActivity context = jsVar.f101258d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        fk2.o0 o0VarN3 = jzVar != null ? jzVar.N3(-1) : null;
        if (o0VarN3 instanceof fk2.d5) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : recordsSet) {
                if (((c75.j) obj).f20381a instanceof sf2.i) {
                    arrayList.add(obj);
                }
            }
            fk2.d5 d5Var = (fk2.d5) o0VarN3;
            long j16 = jsVar.f101264m;
            d5Var.getClass();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c75.j jVar = (c75.j) it.next();
                v30 v30Var = ((sf2.i) jVar.f20381a).f355402d.f120263b;
                if (v30Var != null) {
                    FinderLbsCardExposeReportStruct finderLbsCardExposeReportStruct = new FinderLbsCardExposeReportStruct();
                    d5Var.C0(finderLbsCardExposeReportStruct);
                    d5Var.B0(finderLbsCardExposeReportStruct, v30Var);
                    finderLbsCardExposeReportStruct.f54181g = finderLbsCardExposeReportStruct.b("refreshTime", ah0.v.t(j16), true);
                    finderLbsCardExposeReportStruct.f54182h = 1L;
                    finderLbsCardExposeReportStruct.f54184j = jVar.f20385e;
                    long j17 = jVar.f20384d;
                    finderLbsCardExposeReportStruct.f54188n = j17;
                    long j18 = jVar.f20382b;
                    finderLbsCardExposeReportStruct.f54189o = j18;
                    long j19 = jVar.f20383c;
                    finderLbsCardExposeReportStruct.f54190p = j19;
                    finderLbsCardExposeReportStruct.f54193s = j17;
                    finderLbsCardExposeReportStruct.f54194t = j18;
                    finderLbsCardExposeReportStruct.f54195u = j19;
                    int i16 = 0;
                    for (Object obj2 : v30Var.f120538b) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj2;
                        if (i16 < 3) {
                            FinderLbsCardExposeReportStruct finderLbsCardExposeReportStruct2 = new FinderLbsCardExposeReportStruct(finderLbsCardExposeReportStruct.m());
                            d5Var.D0(finderLbsCardExposeReportStruct2, baseFinderFeed);
                            finderLbsCardExposeReportStruct2.f54192r = i16;
                            finderLbsCardExposeReportStruct2.k();
                        }
                        i16 = i17;
                    }
                }
            }
        }
    }
}
