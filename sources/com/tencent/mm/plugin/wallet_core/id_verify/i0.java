package com.tencent.mm.plugin.wallet_core.id_verify;

import com.tencent.rtmp.TXLiveConstants;
import wq4.lm;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f169371d;

    public i0(lm lmVar) {
        this.f169371d = lmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lm lmVar = this.f169371d;
        com.tencent.mm.wallet_core.ui.r1.e0(lmVar.f404216i, lmVar.f404217m, 0, TXLiveConstants.PUSH_EVT_ROOM_OUT, new h0(lmVar));
    }
}
