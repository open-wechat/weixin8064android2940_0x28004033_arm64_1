package ow2;

import di5.p;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f322749a;

    public g(p pVar) {
        this.f322749a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        p pVar = this.f322749a;
        if (i16 == 0 && fVar.f66521b == 0) {
            ew2.i iVar = (ew2.i) fVar.f66523d;
            String str = iVar.f224381d;
            pVar.invoke(str != null ? str : "", iVar.f224382e);
        } else {
            pVar.invoke("", null);
        }
        return f0.f319900a;
    }
}
