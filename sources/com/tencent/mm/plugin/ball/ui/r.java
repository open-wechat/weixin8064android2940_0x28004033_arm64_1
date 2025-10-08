package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class r implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f87933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f87934b;

    public r(v0 v0Var, int i16) {
        this.f87933a = v0Var;
        this.f87934b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            m2.j("MicroMsg.FloatBallProxyUI", "click ok", null);
            this.f87933a.a(this.f87934b, 1);
        }
    }
}
