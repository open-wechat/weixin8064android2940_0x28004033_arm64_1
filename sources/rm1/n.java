package rm1;

import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.u90;

/* loaded from: classes4.dex */
public final class n implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f347054b;

    public n(CardHomePageNewUI cardHomePageNewUI, String str) {
        this.f347053a = cardHomePageNewUI;
        this.f347054b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.CardHomePageNewUI", "errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        CardHomePageNewUI cardHomePageNewUI = this.f347053a;
        if (i16 != 0 || fVar.f66521b != 0) {
            um1.a0.q(cardHomePageNewUI, "");
            return oh5.f0.f319900a;
        }
        com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
        u90 u90Var = (u90) fVar2;
        m2.j("MicroMsg.CardHomePageNewUI", "retCode: %s", Integer.valueOf(u90Var.f411417d));
        if (u90Var.f411417d != 0) {
            um1.a0.r(cardHomePageNewUI, u90Var.f411418e);
            return fVar2;
        }
        c cVar = cardHomePageNewUI.f89807n;
        if (cVar != null) {
            cVar.x(this.f347054b);
            return fVar2;
        }
        kotlin.jvm.internal.o.o("mHomePageAdapter");
        throw null;
    }
}
