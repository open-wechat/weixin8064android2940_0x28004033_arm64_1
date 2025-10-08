package com.tencent.mm.pluginsdk.ui.tools;

import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public final class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181128d;

    public d3(FileSelectorUI fileSelectorUI) {
        this.f181128d = fileSelectorUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "btn cancel", null);
        o1 o1Var = FileSelectorUI.E;
        this.f181128d.V6(true);
    }
}
