package com.tencent.mm.plugin.sns.ad.widget.living;

import android.util.Log;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.List;
import pp2.z6;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f153913d;

    /* renamed from: e */
    public final /* synthetic */ FinderLivingAnimWrapper f153914e;

    public d0(FinderLivingAnimWrapper finderLivingAnimWrapper, List list) {
        this.f153914e = finderLivingAnimWrapper;
        this.f153913d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2");
        try {
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.f153914e;
            int i16 = FinderLivingAnimWrapper.f153867o;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
            z16 = finderLivingAnimWrapper.f153875n;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        } catch (Throwable th6) {
            m2.e("FinderLivingAnimWrapper", "prepareIconAsynAndStart, exp=" + Log.getStackTraceString(th6), null);
        }
        if (z16) {
            m2.s("FinderLivingAnimWrapper", "before addBitmap, isDestroyed=true", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderLivingAnimWrapper finderLivingAnimWrapper2 = this.f153914e;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        boolean z17 = finderLivingAnimWrapper2.f153871g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        if (!z17) {
            m2.j("FinderLivingAnimWrapper", "prepareIconAsynAndStart, addDefaultBitmap", null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(R.drawable.br3));
            arrayList.add(Integer.valueOf(R.drawable.br4));
            arrayList.add(Integer.valueOf(R.drawable.br5));
            arrayList.add(Integer.valueOf(R.drawable.br6));
            arrayList.add(Integer.valueOf(R.drawable.br7));
            arrayList.add(Integer.valueOf(R.drawable.br8));
            try {
                FinderLivingAnimWrapper finderLivingAnimWrapper3 = this.f153914e;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                z6 z6Var = finderLivingAnimWrapper3.f153869e;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                ((FinderLiveConfettiView) z6Var).c(arrayList);
            } catch (Throwable th7) {
                m2.e("FinderLivingAnimWrapper", "addDefaultBitmap, exp=" + th7.toString(), null);
            }
            FinderLivingAnimWrapper finderLivingAnimWrapper4 = this.f153914e;
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
            finderLivingAnimWrapper4.f153871g = true;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        FinderLivingAnimWrapper.a(this.f153914e, this.f153913d);
        m2.j("FinderLivingAnimWrapper", "prepareIconAsynAndStart, defIcon cost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ", configIcon cost=" + (System.currentTimeMillis() - jCurrentTimeMillis2), null);
        x3.i(new c0(this), 50L);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$2");
    }
}
