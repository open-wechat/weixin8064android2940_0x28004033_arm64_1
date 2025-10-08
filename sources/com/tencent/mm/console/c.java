package com.tencent.mm.console;

import tw4.u7;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f61716d;

    public c(d dVar, String str) {
        this.f61716d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f61716d, 1).show();
    }
}
