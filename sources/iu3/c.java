package iu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import mt3.x;
import wq4.v2;

/* loaded from: classes4.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f272554a;

    public c(g gVar, String str) {
        this.f272554a = str;
    }

    @Override // iu3.h
    public void a(int i16, String str, List list) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$3");
        if (i16 != 0) {
            m2.s("SnsAd.DynamicUpdate", "doUpdateAdFinderLivingProduct, resp failed, respSnsId=" + str + ", errCode=" + i16, null);
            SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$3");
            return;
        }
        if (list == null) {
            m2.s("SnsAd.DynamicUpdate", "doUpdateAdFinderLivingProduct, data==null, respSnsId=" + str + ", errCode=" + i16, null);
            SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$3");
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            v2 v2Var = (v2) it.next();
            if (v2Var.f412163d == 10) {
                String str2 = v2Var.f412164e;
                boolean z17 = x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                m2.j("SnsAd.DynamicUpdate", "doUpdateAdFinderLivingProduct, respSnsId=" + str + ", resp=" + str2, null);
                if (str != null) {
                    x.f306855d.a(str, str2);
                }
                z16 = true;
            }
        }
        if (!z16) {
            m2.e("SnsAd.DynamicUpdate", "doUpdateAdFinderLivingProduct, resp no productItem, snsId=" + this.f272554a, null);
        }
        SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$3");
    }
}
