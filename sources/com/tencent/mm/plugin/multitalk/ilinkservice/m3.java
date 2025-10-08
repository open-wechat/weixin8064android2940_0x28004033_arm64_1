package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.wxmm.v2conference;

/* loaded from: classes13.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f140922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i4 f140923e;

    public m3(i4 i4Var, boolean z16) {
        this.f140923e = i4Var;
        this.f140922d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140923e;
        boolean z16 = i4Var.f140835p0;
        int i16 = i4Var.f140852x0;
        v2conference v2conferenceVar = g0.f140784c;
        boolean z17 = this.f140922d;
        v2conferenceVar.SwitchAV(z17 ? 1 : 0, z16 ? 1 : 0, i16);
    }
}
