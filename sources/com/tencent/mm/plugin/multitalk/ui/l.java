package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.o2;
import com.tencent.mm.plugin.multitalk.model.v0;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141482d;

    public l(MultiTalkMainUI multiTalkMainUI) {
        this.f141482d = multiTalkMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        v0 v0VarSa = e3.sa();
        if ((v0VarSa.f141369s1 ? false : o2.g(v0VarSa.f141355h)) && e3.aa().b() && !e3.sa().f141358m && !e3.aa().c()) {
            MultiTalkMainUI multiTalkMainUI = this.f141482d;
            if (multiTalkMainUI.f141432s) {
                multiTalkMainUI.f141435v.B3(Boolean.TRUE);
            } else {
                multiTalkMainUI.f141422f.u(true);
            }
        }
        e3.sa().W();
        e3.sa().T();
    }
}
