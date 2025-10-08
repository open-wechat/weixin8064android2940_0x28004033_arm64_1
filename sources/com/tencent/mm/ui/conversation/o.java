package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class o implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ p f195017d;

    public o(p pVar) {
        this.f195017d = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f195017d.f195070e.h();
        return false;
    }
}
