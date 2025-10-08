package com.tencent.mm.plugin.mmsight.ui;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class c2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f140503d;

    public c2(e2 e2Var) {
        this.f140503d = e2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e2 e2Var = this.f140503d;
        long j16 = e2Var.f140519d;
        boolean z16 = x8.f182599a;
        float fElapsedRealtime = (((SystemClock.elapsedRealtime() - j16) / e2Var.f140521f) * 100.0f) + e2Var.f140517b;
        e2Var.f140520e = fElapsedRealtime;
        d2 d2Var = e2Var.f140523h;
        if (d2Var != null) {
            w wVar = (w) d2Var;
            if (fElapsedRealtime <= 100.0f) {
                MMSightCircularProgressBar mMSightCircularProgressBar = wVar.f140641a;
                mMSightCircularProgressBar.f140380q = fElapsedRealtime;
                if (mMSightCircularProgressBar.f140387x != null) {
                    ArrayList arrayList = mMSightCircularProgressBar.f140389z;
                    arrayList.clear();
                    arrayList.addAll(mMSightCircularProgressBar.f140388y);
                    arrayList.add(Float.valueOf(mMSightCircularProgressBar.f140380q));
                    mMSightCircularProgressBar.f140387x.b(arrayList);
                }
                mMSightCircularProgressBar.invalidate();
            }
        }
        if (!e2Var.f140522g) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProgressHandlerAnimator", "isStart is false now", null);
            return false;
        }
        float f16 = e2Var.f140520e;
        if (f16 < e2Var.f140518c) {
            return true;
        }
        e2Var.f140522g = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProgressHandlerAnimator", "reach end, currentValue: %s, end: %s, callback: %s", Float.valueOf(f16), Float.valueOf(e2Var.f140518c), e2Var.f140523h);
        d2 d2Var2 = e2Var.f140523h;
        if (d2Var2 != null) {
            w wVar2 = (w) d2Var2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "onAnimationEnd %b", Boolean.valueOf(wVar2.f140641a.A));
            x3.h(new v(wVar2));
        }
        return false;
    }
}
