package com.tencent.mm.plugin.card.ui;

/* loaded from: classes13.dex */
public class n3 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89712a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89713b;

    public n3(CardNewMsgUI cardNewMsgUI, int i16) {
        this.f89713b = cardNewMsgUI;
        this.f89712a = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        CardNewMsgUI cardNewMsgUI = this.f89713b;
        gm1.k kVar = (gm1.k) cardNewMsgUI.f89518f.getItem(this.f89712a);
        if (kVar != null) {
            gm1.t0.ya().b(kVar.field_msg_id);
            cardNewMsgUI.K6();
            cardNewMsgUI.f89518f.f();
        }
    }
}
