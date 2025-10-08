package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import com.tencent.mm.autogen.events.MainUIShowListviewEvent;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BakChatBanner$1 f87087d;

    public a(BakChatBanner$1 bakChatBanner$1) {
        this.f87087d = bakChatBanner$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f87087d.f87061d;
        eVar.getClass();
        eVar.f87098n = ng1.a.h().k().d();
        int i16 = ng1.a.h().k().f311128q;
        if (eVar.m(false)) {
            new MainUIShowListviewEvent().e();
        }
    }
}
