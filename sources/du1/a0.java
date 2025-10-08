package du1;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.si4;

/* loaded from: classes4.dex */
public final class a0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f216057a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f216058b;

    public a0(b0 b0Var, di5.p pVar) {
        this.f216057a = b0Var;
        this.f216058b = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        si4 si4Var = (si4) fVar.f66523d;
        b0 b0Var = this.f216057a;
        b0Var.getClass();
        m2.j("MicroMsg.emoji.StoreEmoticonGetDesignerAcctInfoCgi", "[onSceneEnd] MMFunc_MMGetDesignerAcctInfoNew: " + i16 + ", " + i17, null);
        String str = b0Var.f216059a;
        di5.p pVar = this.f216058b;
        if (i17 == 0) {
            pVar.invoke(si4Var != null ? si4Var.f409888d : null, str);
        } else {
            m2.s("MicroMsg.emoji.StoreEmoticonGetDesignerAcctInfoCgi", "get designerAccInfo failed", null);
            pVar.invoke(null, str);
        }
        return f0.f319900a;
    }
}
