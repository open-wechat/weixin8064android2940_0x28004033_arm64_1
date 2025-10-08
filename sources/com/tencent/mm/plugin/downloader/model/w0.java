package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.d4;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public class w0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ y0 f91826d;

    public w0(y0 y0Var) {
        this.f91826d = y0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        y0 y0Var = this.f91826d;
        y0Var.getClass();
        rg0.j1.e().j(new x0(y0Var));
        CopyOnWriteArraySet copyOnWriteArraySet = y0Var.f91840e;
        if (!(copyOnWriteArraySet == null || copyOnWriteArraySet.size() == 0)) {
            y0Var.f91841f.c(1000L, 1000L);
        }
        return false;
    }
}
