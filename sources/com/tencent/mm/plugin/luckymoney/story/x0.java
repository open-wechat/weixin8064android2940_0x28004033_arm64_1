package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes4.dex */
public class x0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ b1 f137240d;

    /* renamed from: e */
    public final /* synthetic */ y0 f137241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, b1 b1Var) {
        super(false);
        this.f137241e = y0Var;
        this.f137240d = b1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "click retry btn", null);
        String string = UUID.randomUUID().toString();
        b1 b1Var = this.f137240d;
        b1Var.f137133b = string;
        b1Var.f137144m.setSessionId(b1Var.f137133b);
        b1Var.f137144m.setLocal(false);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = (EnvelopeStoryVideoManager) this.f137241e.f137245f.f137249e.get();
        if (envelopeStoryVideoManager != null) {
            Set set = EnvelopeStoryVideoManager.f137112o;
            envelopeStoryVideoManager.e(b1Var);
        }
    }
}
