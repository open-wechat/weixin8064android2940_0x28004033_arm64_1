package au3;

import b32.s1;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import pp2.g5;
import pp2.ua;
import pw3.x0;

/* loaded from: classes4.dex */
public class i implements g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdClick f9328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f9329b;

    public i(n nVar, SnsAdClick snsAdClick) {
        this.f9329b = nVar;
        this.f9328a = snsAdClick;
    }

    @Override // pp2.g5
    public void a(ua uaVar) {
        SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4");
        if (uaVar != null) {
            s1 s1Var = (s1) uaVar;
            int i16 = s1Var.field_follow_Flag;
            int i17 = s1Var.field_friendFollowCount;
            int i18 = s1Var.field_feedCount;
            m2.j("AdClickActionHandler", "handleQuickAddFinder, getFinderContact onDone, followFlg=" + i16 + ", followNum=" + i17 + ", feedNum=" + i18, null);
            SnsAdClick snsAdClick = this.f9328a;
            if (i16 == 0) {
                snsAdClick.f67324h = 47;
                x3.h(new g(this, i17, i18));
            } else {
                snsAdClick.f67324h = 37;
                x3.h(new h(this));
            }
            x0.x0(snsAdClick);
        } else {
            m2.e("AdClickActionHandler", "handleQuickAddFinder, getFinderContact onDone, iLocalFinderContact==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4");
    }
}
