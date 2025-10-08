package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Message;

/* loaded from: classes3.dex */
public final class ku implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ av f107237d;

    public ku(av avVar) {
        this.f107237d = avVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        av avVar = this.f107237d;
        if (i16 == avVar.B) {
            avVar.E = false;
        } else if (i16 == avVar.C) {
            if (!avVar.F) {
                avVar.F = true;
                ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) avVar.U).getValue()).d();
                if (!avVar.R) {
                    com.tencent.mm.sdk.platformtools.e4 e4Var = (com.tencent.mm.sdk.platformtools.e4) ((oh5.n) avVar.U).getValue();
                    long j16 = avVar.G;
                    e4Var.c(j16, j16);
                }
            }
            av.s1(this.f107237d);
            Object obj = it.obj;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            this.f107237d.M += ((Long) obj).longValue();
        } else if (i16 == avVar.D) {
            avVar.S = false;
        }
        return true;
    }
}
