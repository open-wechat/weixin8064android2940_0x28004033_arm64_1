package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.os.MessageQueue;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes9.dex */
public class gb implements wv0.a {

    /* renamed from: d */
    public Activity f194819d;

    /* renamed from: e */
    public r3 f194820e;

    /* renamed from: f */
    public ConversationListView f194821f;

    /* renamed from: m */
    public MessageQueue.IdleHandler f194825m;

    /* renamed from: g */
    public IListener f194822g = null;

    /* renamed from: h */
    public IListener f194823h = null;

    /* renamed from: i */
    public IListener f194824i = null;

    /* renamed from: n */
    public final Runnable f194826n = new fb(this);

    @Override // wv0.a
    public void V1(String str, String str2, String str3) {
        r3 r3Var = this.f194820e;
        if (r3Var != null) {
            r3Var.notifyDataSetChanged();
        }
    }

    public void a() {
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).f(this);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = ua.f195245a;
        if (g0Var != null) {
            g0Var.dismiss();
            ua.f195245a = null;
        }
        LauncherUI launcherUI = (LauncherUI) this.f194819d;
        if (launcherUI != null) {
            HomeUI homeUI = launcherUI.getHomeUI();
            homeUI.S.remove(this.f194826n);
        }
    }
}
