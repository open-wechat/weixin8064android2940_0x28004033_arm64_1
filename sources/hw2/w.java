package hw2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class w implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dw2.w f265442a;

    public w(dw2.w wVar) {
        this.f265442a = wVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        oh5.f0 f0Var = oh5.f0.f319900a;
        dw2.w wVar = this.f265442a;
        if (i16 != 0 || fVar.f66520a != 0) {
            m2.e("GameLife.ContactService", "setBlackListAssociateWithWAGame errCode:%d,errType:%d", Integer.valueOf(i16), Integer.valueOf(fVar.f66520a));
            if (wVar != null) {
                wVar.a(false);
                return f0Var;
            }
        } else if (wVar != null) {
            wVar.a(true);
            return f0Var;
        }
        return null;
    }
}
