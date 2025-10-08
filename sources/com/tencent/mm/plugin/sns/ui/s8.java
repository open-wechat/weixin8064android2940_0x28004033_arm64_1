package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import wq4.i24;

/* loaded from: classes4.dex */
public class s8 implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f160541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f160542e;

    public s8(t8 t8Var, int i16) {
        this.f160542e = t8Var;
        this.f160541d = i16;
    }

    @Override // a45.e
    public void K5(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
        SnsMethodCalculate.markEndTimeMs("doWhenLess", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
    }

    @Override // a45.e
    public void f1(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
        PInt pInt = new PInt();
        t8 t8Var = this.f160542e;
        SightUploadUI sightUploadUI = t8Var.f160639d;
        int i16 = SightUploadUI.f156894w;
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        z4 z4Var = sightUploadUI.f156896f;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SightUploadUI sightUploadUI2 = t8Var.f160639d;
        int i17 = sightUploadUI2.f156906s;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        String str2 = sightUploadUI2.f156898h;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsSightUploadSayFooter snsSightUploadSayFooter = sightUploadUI2.f156899i;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        i24 location = snsSightUploadSayFooter.getLocation();
        int i18 = this.f160541d;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        boolean z16 = sightUploadUI2.f156905r;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        ArrayList arrayList = sightUploadUI2.f156904q;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        int i19 = sightUploadUI2.f156902o;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        int i26 = sightUploadUI2.f156903p;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        ((i9) z4Var).c(i17, 0, null, str2, null, location, null, i18, z16, arrayList, pInt, "", i19, i26);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        long j16 = sightUploadUI2.f156908u;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1());
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        boolean z17 = sightUploadUI2.f156907t;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        g0Var.c(13303, lValueOf, lValueOf2, Integer.valueOf(!z17 ? 1 : 0), Integer.valueOf(pInt.value), "");
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        long j17 = sightUploadUI2.f156908u;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        com.tencent.mm.sdk.platformtools.x8.i1();
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        boolean z18 = sightUploadUI2.f156907t;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markEndTimeMs("doWhenOK", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
    }

    @Override // a45.e
    public void z0(String str) {
        SnsMethodCalculate.markStartTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
        tw4.e1.i(this.f160542e.f160639d, R.string.f49023jh1, R.string.f49024jh2);
        SnsMethodCalculate.markEndTimeMs("doWhenMore", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5$1");
    }
}
