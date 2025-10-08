package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class km implements om {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lm f159666a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mm f159667b;

    public km(mm mmVar, lm lmVar) {
        this.f159667b = mmVar;
        this.f159666a = lmVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onLoadStarData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
        mm mmVar = this.f159667b;
        if (mm.J(mmVar) != null) {
            mm.J(mmVar).b();
        }
        SnsMethodCalculate.markEndTimeMs("onLoadStarData", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void b(List list, Map map, Map map2, Map map3, int i16, int i17) {
        List list2;
        SnsMethodCalculate.markStartTimeMs("onFinishFixPos", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
        mm mmVar = this.f159667b;
        if (mm.H(mmVar)) {
            this.f159667b.Q(list, map, map2, map3, i16, i17);
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            mmVar.getClass();
            SnsMethodCalculate.markStartTimeMs("checkSearchScrollOffsetByLineSep", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            if (mmVar.f234109n && (list2 = mmVar.f234103e) != null && com.tencent.mm.plugin.sns.model.s5.f154915c != 0) {
                int i18 = 0;
                while (true) {
                    if (i18 >= list2.size()) {
                        break;
                    }
                    SnsInfo snsInfo = (SnsInfo) list2.get(i18);
                    if (snsInfo.field_snsId != com.tencent.mm.plugin.sns.model.s5.f154915c) {
                        i18++;
                    } else if (i18 > 0) {
                        SnsInfo snsInfo2 = (SnsInfo) list2.get(i18 - 1);
                        int head = snsInfo.getHead();
                        int head2 = snsInfo2.getHead();
                        Activity activity = mmVar.f234102d;
                        if (head == head2) {
                            com.tencent.mm.plugin.sns.model.s5.f154916d += com.tencent.mm.ui.lk.a(activity, 27);
                        } else {
                            int i19 = head / 10000;
                            if (ws.f() != i19 && i19 != head2 / 10000) {
                                com.tencent.mm.plugin.sns.model.s5.f154916d += (com.tencent.mm.ui.lk.a(activity, -20) - com.tencent.mm.ui.lk.a(activity, 10)) - mmVar.f234118w;
                            }
                        }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("checkSearchScrollOffsetByLineSep", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onFinishFixPos", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.om
    public void c(boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
        mm mmVar = this.f159667b;
        if (mm.H(mmVar)) {
            mm.I(mmVar);
            mmVar.notifyDataSetChanged();
            lm lmVar = this.f159666a;
            if (lmVar != null) {
                ((vu) lmVar).a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLoadingFinish", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter$2");
    }
}
