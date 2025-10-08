package com.tencent.mm.plugin.ball.ui;

import android.os.ResultReceiver;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f87893e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f87894f;

    public l0(q0 q0Var, boolean z16, ResultReceiver resultReceiver) {
        this.f87894f = q0Var;
        this.f87892d = z16;
        this.f87893e = resultReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f87894f.f87929d;
        if (nVar != null) {
            hi1.a aVar = nVar.f87911m;
            aVar.getClass();
            boolean z16 = x8.f182599a;
            aVar.f261744a = System.currentTimeMillis();
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView == null || nVar.f87902d == null) {
                return;
            }
            floatBallView.I(false, null);
            nVar.f87902d.setInLongPressMode(false);
            nVar.f87902d.setForceShowFloatMenu(true);
            nVar.f87902d.i(null, this.f87893e);
            nVar.f87913o = this.f87892d;
        }
    }
}
