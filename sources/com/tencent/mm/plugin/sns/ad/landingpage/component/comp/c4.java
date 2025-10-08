package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class c4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ js3.f0 f153050d;

    /* renamed from: e */
    public final /* synthetic */ h4 f153051e;

    public c4(h4 h4Var, js3.f0 f0Var) {
        this.f153051e = h4Var;
        this.f153050d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$1");
        h4 h4Var = this.f153051e;
        ArrayList arrayList = this.f153050d.K;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        h4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("checkFriends", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strIsFriend = AdLandingPagesProxy.getInstance().isFriend(str);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "checkFriends, hashUserName=" + str + ", realUserName=" + strIsFriend, null);
            if (!TextUtils.isEmpty(strIsFriend)) {
                arrayList2.add(strIsFriend);
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkFriends", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        if (arrayList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingSocialCardComponent", "friends is empty", null);
        } else {
            this.f153051e.D = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "uiType=" + this.f153051e.D, null);
        ((rd5.t0) rd5.t0.f344539d).B(new b4(this, arrayList2));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$1");
    }
}
