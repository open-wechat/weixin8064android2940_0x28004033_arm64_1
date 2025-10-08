package com.tencent.mm.ui.chatting.adapter;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f186777d;

    public j(k kVar) {
        this.f186777d = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        k kVar = this.f186777d;
        nx4.c cVar = kVar.I;
        if (cVar == null || !cVar.f315261i) {
            return true;
        }
        m2.j("MicroMsg.ChattingDataAdapterV3", "[onTimerExpired]", null);
        kVar.L0();
        return true;
    }
}
