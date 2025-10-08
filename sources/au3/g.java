package au3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import pw3.x0;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f9324d;

    /* renamed from: e */
    public final /* synthetic */ int f9325e;

    /* renamed from: f */
    public final /* synthetic */ i f9326f;

    public g(i iVar, int i16, int i17) {
        this.f9326f = iVar;
        this.f9324d = i16;
        this.f9325e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4$1");
        i iVar = this.f9326f;
        n nVar = iVar.f9329b;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        qu3.d dVar = nVar.f9351s;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        n nVar2 = iVar.f9329b;
        if (dVar == null) {
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            Context context = nVar2.f9337e;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            int i16 = nVar2.f9334b;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            k kVar = nVar2.f9350r;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            qu3.d dVar2 = new qu3.d(context, i16, kVar);
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
            nVar2.f9351s = dVar2;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        }
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        qu3.d dVar3 = nVar2.f9351s;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        AdClickActionInfo adClickActionInfoA = n.a(nVar2);
        SnsInfo snsInfoB = n.b(nVar2);
        dVar3.getClass();
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        StringBuilder sb6 = new StringBuilder("showBottomSheet, followNum=");
        int i17 = this.f9324d;
        sb6.append(i17);
        sb6.append(", feedNum=");
        int i18 = this.f9325e;
        sb6.append(i18);
        sb6.append(", userName=");
        sb6.append(adClickActionInfoA.finderUsername);
        sb6.append(", snsId=");
        sb6.append(x0.t0(snsInfoB.field_snsId));
        m2.j("ActionBtnFollowFinderHelper", sb6.toString(), null);
        dVar3.f340269e = adClickActionInfoA;
        dVar3.f340268d = snsInfoB;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderFollowInfo");
        uq3.x xVar = new uq3.x();
        String str = adClickActionInfoA.finderUsername;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        xVar.f375046a = str;
        String str2 = adClickActionInfoA.Y;
        if (str2 == null) {
            str2 = "";
        }
        xVar.f375047b = str2;
        String str3 = adClickActionInfoA.Z;
        if (str3 == null) {
            str3 = "";
        }
        xVar.f375048c = str3;
        String str4 = adClickActionInfoA.f152822b0;
        if (str4 == null) {
            str4 = "";
        }
        xVar.f375049d = str4;
        String str5 = adClickActionInfoA.f152838j0;
        if (str5 == null) {
            str5 = "";
        }
        xVar.f375050e = str5;
        String str6 = adClickActionInfoA.f152836i0;
        if (str6 == null) {
            str6 = "";
        }
        xVar.f375051f = str6;
        String str7 = adClickActionInfoA.f152834h0;
        xVar.f375052g = str7 != null ? str7 : "";
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderFollowInfo");
        dVar3.f340270f = xVar;
        dVar3.d(xVar, i17, i18);
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$4$1");
    }
}
