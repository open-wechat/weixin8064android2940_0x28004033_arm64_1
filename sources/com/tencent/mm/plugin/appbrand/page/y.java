package com.tencent.mm.plugin.appbrand.page;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class y implements ya {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f82176a;

    /* renamed from: b, reason: collision with root package name */
    public ya f82177b;

    @Override // com.tencent.mm.plugin.appbrand.page.ya
    public void release() {
        ya yaVar = this.f82177b;
        if (yaVar != null) {
            yaVar.release();
        }
    }
}
