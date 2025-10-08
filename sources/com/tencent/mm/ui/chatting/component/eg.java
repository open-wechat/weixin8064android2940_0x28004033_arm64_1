package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.sdk.event.IListener;

@ym.c(exportInterface = hx4.i1.class)
/* loaded from: classes7.dex */
public class eg extends a implements hx4.i1 {

    /* renamed from: e */
    public long f187325e;

    /* renamed from: f */
    public final IListener f187326f = new RemittanceSearchComponent$1(this, com.tencent.mm.app.b0.f50648d);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        this.f187326f.alive();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187326f.dead();
        this.f186947d.f315268p = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187326f.dead();
        this.f186947d.f315268p = false;
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }
}
