package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class y1 implements com.tencent.mm.storage.d8 {

    /* renamed from: d, reason: collision with root package name */
    public final rn0.q f193078d;

    public y1(com.tencent.mm.storage.i8 i8Var) {
        String strX1 = i8Var.X1();
        if (strX1 != null) {
            this.f193078d = rn0.q.u(strX1);
        } else {
            this.f193078d = null;
        }
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        rn0.q qVar;
        y1 y1Var = (y1) obj;
        rn0.q qVar2 = this.f193078d;
        return (qVar2 == null || (qVar = y1Var.f193078d) == null || qVar2.f347447l != qVar.f347447l) ? false : true;
    }
}
