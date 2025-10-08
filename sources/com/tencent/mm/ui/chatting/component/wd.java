package com.tencent.mm.ui.chatting.component;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes7.dex */
public class wd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188299d;

    public wd(ud udVar, String str) {
        this.f188299d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.q3 q3Var = (com.tencent.mm.storage.q3) nt0.n8.b().s();
        String str = this.f188299d;
        com.tencent.mm.storage.p3 p3VarP = q3Var.p(str);
        if (p3VarP != null) {
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).b0(str, TPMediaCodecProfileLevel.HEVCHighTierLevel62, false, p3VarP.D0());
        }
    }
}
