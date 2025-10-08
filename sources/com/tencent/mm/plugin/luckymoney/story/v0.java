package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes4.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b1 f137229d;

    /* renamed from: e */
    public final /* synthetic */ String f137230e;

    /* renamed from: f */
    public final /* synthetic */ long f137231f;

    /* renamed from: g */
    public final /* synthetic */ long f137232g;

    /* renamed from: h */
    public final /* synthetic */ CdnLogic.VideoInfo f137233h;

    public v0(w0 w0Var, b1 b1Var, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f137229d = b1Var;
        this.f137230e = str;
        this.f137231f = j16;
        this.f137232g = j17;
        this.f137233h = videoInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f137229d.f137144m.e0(this.f137230e, this.f137231f, this.f137232g, this.f137233h.svrFlag);
    }
}
