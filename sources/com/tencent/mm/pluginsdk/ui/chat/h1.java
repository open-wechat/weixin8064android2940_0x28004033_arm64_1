package com.tencent.mm.pluginsdk.ui.chat;

import android.view.KeyEvent;
import com.tencent.mm.ui.oj;
import nt0.kc;

/* loaded from: classes7.dex */
public class h1 implements y45.i1 {

    /* renamed from: a, reason: collision with root package name */
    public long f180028a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180029b;

    public h1(ChatFooter chatFooter) {
        this.f180029b = chatFooter;
    }

    public boolean a(int i16, KeyEvent keyEvent) {
        if (i16 != 66 || kc.c() - this.f180028a <= 1000 || !oj.s0() || !oj.y() || keyEvent.isAltPressed() || keyEvent.isCtrlPressed()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "KeyCode Enter", null);
        this.f180028a = kc.c();
        this.f180029b.f179724n.performClick();
        return true;
    }
}
