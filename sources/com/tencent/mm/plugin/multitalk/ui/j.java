package com.tencent.mm.plugin.multitalk.ui;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class j extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141480a;

    public j(MultiTalkMainUI multiTalkMainUI) {
        this.f141480a = multiTalkMainUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(43);
        } else {
            int i17 = MultiTalkMainUI.E;
            MultiTalkMainUI multiTalkMainUI = this.f141480a;
            multiTalkMainUI.getClass();
            multiTalkMainUI.getClass();
        }
    }
}
