package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public class y8 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mv0.e f193323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f193324e;

    public y8(c9 c9Var, mv0.e eVar) {
        this.f193324e = c9Var;
        this.f193323d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jt1.b bVar = (jt1.b) obj;
        mv0.e eVar = this.f193323d;
        if (eVar.f307209o.f307199x == null && eVar.f307214t != 1) {
            return null;
        }
        c9.b(this.f193324e, eVar, bVar);
        return null;
    }
}
