package com.tencent.mm.plugin.finder.megavideo.multitask;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f113937d;

    public f(h hVar) {
        this.f113937d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f113937d;
        b93.f fVar = hVar.f13445r;
        if (fVar != null) {
            x3.h(new h93.j((h93.l) fVar, true, Boolean.valueOf(hVar.f13441n).booleanValue(), null));
        }
    }
}
