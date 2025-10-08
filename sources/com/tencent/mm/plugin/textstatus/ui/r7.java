package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.autogen.events.StatusIconConfigUpdateEvent;

/* loaded from: classes7.dex */
public final class r7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusIconConfigUpdateEvent f164296d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164297e;

    public r7(StatusIconConfigUpdateEvent statusIconConfigUpdateEvent, TextStatusEditActivity textStatusEditActivity) {
        this.f164296d = statusIconConfigUpdateEvent;
        this.f164297e = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("config update old");
        StatusIconConfigUpdateEvent statusIconConfigUpdateEvent = this.f164296d;
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214301a);
        sb6.append(" new:");
        sb6.append(statusIconConfigUpdateEvent.f52206g.f214302b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusEditActivity", sb6.toString(), null);
        h7 h7Var = TextStatusEditActivity.f163629p2;
        TextStatusEditActivity textStatusEditActivity = this.f164297e;
        textStatusEditActivity.B7();
        textStatusEditActivity.q7();
    }
}
