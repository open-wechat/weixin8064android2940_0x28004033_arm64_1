package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostVerifyUI;
import wq4.cv0;
import wq4.ic2;

/* loaded from: classes.dex */
public interface b1 {
    static /* synthetic */ void Y2(b1 b1Var, boolean z16, cv0 cv0Var, ic2 ic2Var, boolean z17, int i16, long j16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVerified");
        }
        ((FinderGameLivePostVerifyUI) b1Var).V6(z16, (i17 & 2) != 0 ? null : cv0Var, (i17 & 4) == 0 ? ic2Var : null, (i17 & 8) != 0 ? false : z17, (i17 & 16) == 0 ? i16 : 0, (i17 & 32) != 0 ? 0L : j16);
    }
}
