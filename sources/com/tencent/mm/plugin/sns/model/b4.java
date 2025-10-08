package com.tencent.mm.plugin.sns.model;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154283d;

    /* renamed from: e */
    public final /* synthetic */ long f154284e;

    /* renamed from: f */
    public final /* synthetic */ long f154285f;

    /* renamed from: g */
    public final /* synthetic */ CdnLogic.VideoInfo f154286g;

    /* renamed from: h */
    public final /* synthetic */ f4 f154287h;

    public b4(f4 f4Var, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f154287h = f4Var;
        this.f154283d = str;
        this.f154284e = j16;
        this.f154285f = j17;
        this.f154286g = videoInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$1");
        aw0.f0 f0VarE = g4.e(this.f154287h.f154404d);
        ((MMVideoView) f0VarE).e0(this.f154283d, this.f154284e, this.f154285f, this.f154286g.svrFlag);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$1");
    }
}
