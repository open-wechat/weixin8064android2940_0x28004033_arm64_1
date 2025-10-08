package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.Set;

/* loaded from: classes4.dex */
public class r0 extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f137217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137218e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(EnvelopeStoryVideoManager envelopeStoryVideoManager, b1 b1Var) {
        super(false);
        this.f137218e = envelopeStoryVideoManager;
        this.f137217d = b1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "click play btn", null);
        b1 b1Var = this.f137217d;
        EnvelopeStoryVideoView envelopeStoryVideoView = b1Var.f137144m;
        if (envelopeStoryVideoView == null || !envelopeStoryVideoView.isPlaying()) {
            b1Var.f137147p.setVisibility(4);
            Set set = EnvelopeStoryVideoManager.f137112o;
            this.f137218e.e(b1Var);
        }
    }
}
