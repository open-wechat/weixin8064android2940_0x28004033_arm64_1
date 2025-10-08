package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class jm implements om {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lm f159597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mm f159598b;

    public jm(mm mmVar, lm lmVar) {
        this.f159598b = mmVar;
        this.f159597a = lmVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onLoadStarData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
        mm mmVar = this.f159598b;
        if (mm.J(mmVar) != null) {
            mm.J(mmVar).b();
        }
        SnsMethodCalculate.markEndTimeMs("onLoadStarData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void b(List list, Map map, Map map2, Map map3, int i16, int i17) {
        long j16;
        SnsMethodCalculate.markStartTimeMs("onFinishFixPos", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
        mm mmVar = this.f159598b;
        if (!mm.H(mmVar)) {
            this.f159598b.Q(list, map, map2, map3, i16, i17);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            List list2 = mmVar.f234103e;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            if (list2.isEmpty()) {
                j16 = 0;
            } else {
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                List list3 = mmVar.f234103e;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                List list4 = mmVar.f234103e;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                j16 = ((SnsInfo) list3.get(list4.size() - 1)).field_snsId;
            }
            String strS0 = pw3.x0.s0(j16);
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar.E = strS0;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            List list5 = mmVar.f234103e;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            if (!list5.isEmpty()) {
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                List list6 = mmVar.f234103e;
                SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                List list7 = mmVar.f234103e;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                long j17 = ((SnsInfo) list6.get(list7.size() - 1)).field_snsId;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFinishFixPos", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void c(boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
        mm mmVar = this.f159598b;
        if (!mm.H(mmVar)) {
            mm.I(mmVar);
            mmVar.notifyDataSetChanged();
            lm lmVar = this.f159597a;
            if (lmVar != null) {
                ((vu) lmVar).a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$1");
    }
}
