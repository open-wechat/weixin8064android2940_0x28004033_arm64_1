package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes6.dex */
public final class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176843d;

    public w4(String str) {
        this.f176843d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        df0.a.b(new IPCString(this.f176843d), new v4(), null);
    }
}
