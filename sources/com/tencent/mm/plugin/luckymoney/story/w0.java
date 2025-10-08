package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class w0 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f137235d;

    public w0(b1 b1Var) {
        this.f137235d = new WeakReference(b1Var);
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "download finish: %s", str);
            EnvelopeStoryVideoManager.b().putInt(str, 1);
        }
        b1 b1Var = (b1) this.f137235d.get();
        if (b1Var == null) {
            return;
        }
        b1Var.f137144m.n(str, i16);
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        b1 b1Var = (b1) this.f137235d.get();
        if (b1Var == null) {
            return;
        }
        b1Var.f137144m.f(str, j16, j17);
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        b1 b1Var = (b1) this.f137235d.get();
        if (b1Var == null) {
            return;
        }
        b1Var.f137144m.onDataAvailable(str, j16, j17);
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        b1 b1Var = (b1) this.f137235d.get();
        if (b1Var == null) {
            return;
        }
        x3.h(new v0(this, b1Var, str, j16, j17, videoInfo));
    }
}
