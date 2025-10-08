package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class be implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ce f187049d;

    public be(ce ceVar) {
        this.f187049d = ceVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ce ceVar = this.f187049d;
        tw4.u7.i(ceVar.f187192h.f186947d.g(), ceVar.f187192h.f186947d.q().getString(R.string.d48), R.raw.icons_outlined_done);
    }
}
