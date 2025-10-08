package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes6.dex */
public class d implements com.tencent.mm.ipcinvoker.r {
    public d(i iVar) {
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCLong iPCLong = (IPCLong) obj;
        if (iPCLong == null || iPCLong.f64405d <= 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new c(this));
    }
}
