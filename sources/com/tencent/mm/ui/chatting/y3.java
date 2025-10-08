package com.tencent.mm.ui.chatting;

import android.content.Intent;

/* loaded from: classes7.dex */
public class y3 implements oq4.g {

    /* renamed from: a */
    public final /* synthetic */ nx4.c f193312a;

    public y3(nx4.c cVar) {
        this.f193312a = cVar;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        hx4.x xVar = (hx4.x) this.f193312a.f315255c.a(hx4.x.class);
        if (-1 == i17 && xVar != null && ((com.tencent.mm.ui.chatting.component.e5) xVar).f187307g) {
            ((com.tencent.mm.ui.chatting.component.e5) xVar).j0();
        }
    }
}
