package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class s implements o4 {

    /* renamed from: d */
    public final /* synthetic */ FloatBallProxyUI f87936d;

    public s(FloatBallProxyUI floatBallProxyUI) {
        this.f87936d = floatBallProxyUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        FloatBallProxyUI floatBallProxyUI = this.f87936d;
        g4Var.d(0, -65536, floatBallProxyUI.getString(R.string.fas));
        g4Var.d(1, -16777216, floatBallProxyUI.getString(R.string.faq));
    }
}
