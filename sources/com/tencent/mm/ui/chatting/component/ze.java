package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes7.dex */
public final class ze implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final ze f188408d = new ze();

    @Override // java.lang.Runnable
    public final void run() {
        LauncherUI.getInstance().closeChatting(false);
    }
}
