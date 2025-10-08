package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class wp implements com.tencent.mm.storage.d8 {

    /* renamed from: d */
    public Boolean f192991d = null;

    /* renamed from: e */
    public int f192992e;

    /* renamed from: f */
    public final boolean f192993f;

    public wp(com.tencent.mm.storage.i8 i8Var) {
        this.f192992e = 0;
        this.f192993f = gx2.g.G(i8Var);
        this.f192992e = gn.d.f254624a.d(i8Var.V0(), i8Var.getMsgId());
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        wp wpVar = (wp) obj;
        if (this.f192993f != wpVar.f192993f || this.f192992e != wpVar.f192992e) {
            return false;
        }
        Boolean bool = this.f192991d;
        Boolean bool2 = wpVar.f192991d;
        return (bool == null && bool2 == null) || (bool != null && bool2 != null && bool.booleanValue() == bool2.booleanValue());
    }
}
