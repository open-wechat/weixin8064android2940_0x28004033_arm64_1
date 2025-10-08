package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class k2 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f187637d;

    public k2(l2 l2Var) {
        this.f187637d = l2Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (str != null) {
            l2 l2Var = this.f187637d;
            if (str.equals(l2Var.f186947d.v()) || str.equals("*")) {
                l2Var.k0();
            }
        }
    }
}
