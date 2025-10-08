package com.tencent.mm.plugin.ball.ui;

import android.view.ViewGroup;
import com.tencent.mm.plugin.ball.view.FloatIndicatorView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f87939d;

    public t0(u0 u0Var) {
        this.f87939d = u0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u0 u0Var = this.f87939d;
        FloatIndicatorView floatIndicatorView = u0Var.f87943c;
        if (floatIndicatorView != null) {
            try {
                if (floatIndicatorView.getParent() != null) {
                    ((ViewGroup) u0Var.f87943c.getParent()).removeView(u0Var.f87943c);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.FloatIndicatorController", e16, "detachFloatIndicatorView exception:%s", e16);
            }
        }
    }
}
