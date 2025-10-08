package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import java.util.List;

/* loaded from: classes7.dex */
public class q8 implements nt0.f8 {

    /* renamed from: a, reason: collision with root package name */
    public final nx4.c f190066a;

    public q8(nx4.c cVar) {
        this.f190066a = cVar;
    }

    @Override // nt0.f8
    public void a(com.tencent.mm.storage.i8 i8Var) throws Resources.NotFoundException {
        nl.w.e("notifyFirstChat");
        nx4.c cVar = this.f190066a;
        if (cVar.f315255c.a(hx4.r0.class) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUIKeywordChecker", "chatting ui maybe has exit!", null);
        } else {
            ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class))).B();
            ((com.tencent.mm.ui.chatting.component.tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class))).I0();
        }
    }

    @Override // nt0.f8
    public void b(int i16, String str, String str2, String str3, String str4, Bundle bundle) {
    }

    @Override // nt0.f8
    public void c(List list) {
    }

    @Override // nt0.f8
    public Looper getLooper() {
        return Looper.getMainLooper();
    }
}
