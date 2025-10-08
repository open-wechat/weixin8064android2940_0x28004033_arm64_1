package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes4.dex */
public class s0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f137220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(EnvelopeStoryVideoManager envelopeStoryVideoManager, b1 b1Var) {
        super(false);
        this.f137221e = envelopeStoryVideoManager;
        this.f137220d = b1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137221e;
        if (envelopeStoryVideoManager.f137114e != -1) {
            b1 b1Var = this.f137220d;
            if (b1Var.f137144m != null) {
                envelopeStoryVideoManager.getClass();
                EnvelopeStoryVideoView envelopeStoryVideoView = b1Var.f137144m;
                if (envelopeStoryVideoView == null) {
                    return;
                }
                boolean z16 = !envelopeStoryVideoView.I1;
                envelopeStoryVideoManager.f137115f = z16;
                m2.j("MicroMsg.EnvelopeStoryVideoManager", "click to mute: %s", Boolean.valueOf(z16));
                b1Var.f137144m.setMute(envelopeStoryVideoManager.f137115f);
                boolean z17 = envelopeStoryVideoManager.f137115f;
                eo.e eVar = envelopeStoryVideoManager.f137117h;
                if (!z17) {
                    eVar.b();
                    envelopeStoryVideoManager.f137118i = true;
                } else if (envelopeStoryVideoManager.f137118i) {
                    eVar.a();
                    envelopeStoryVideoManager.f137118i = false;
                }
                envelopeStoryVideoManager.i(b1Var);
            }
        }
    }
}
