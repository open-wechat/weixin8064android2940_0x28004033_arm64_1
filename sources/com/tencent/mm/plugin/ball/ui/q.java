package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class q implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f87926a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f87927b;

    public q(v0 v0Var, int i16) {
        this.f87926a = v0Var;
        this.f87927b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            return;
        }
        m2.j("MicroMsg.FloatBallProxyUI", "dismiss dialog", null);
        this.f87926a.a(this.f87927b, 2);
    }
}
