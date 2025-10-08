package com.tencent.mm.ui.chatting.component.biz;

import com.tencent.mm.R;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f187098d;

    public e0(a aVar) {
        this.f187098d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = this.f187098d;
        if (aVar.f186947d.s().u2() || !aVar.f186947d.s().o2() || d3.i4(aVar.f186947d.s().h1())) {
            return;
        }
        aVar.f186947d.f315264l.setMMSubTitle(R.string.b17);
    }
}
