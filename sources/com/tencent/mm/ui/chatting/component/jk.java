package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public final class jk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ kk f187625d;

    public jk(kk kkVar) {
        this.f187625d = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kk kkVar = this.f187625d;
        String str = kkVar.f187687u;
        kkVar.getClass();
        if (str.length() == 0) {
            return;
        }
        if (kkVar.i0().length() == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("TAG", "updateOriginTextInternal() called with: text = " + str + " lastTransResult = " + kkVar.f187686t + " lastOriginText = " + kkVar.f187687u, null);
        kkVar.p0(str);
        LoadableTextView loadableTextView = kkVar.f187679m;
        if (loadableTextView != null) {
            loadableTextView.setLoading(true);
        } else {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
    }
}
