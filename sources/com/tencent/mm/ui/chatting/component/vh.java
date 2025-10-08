package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class vh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f188252d;

    public vh(nx4.c cVar) {
        this.f188252d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nx4.c cVar = this.f188252d;
        tw4.u7.i(cVar.g(), cVar.g().getString(R.string.kds), R.raw.icons_filled_volume_off);
    }
}
