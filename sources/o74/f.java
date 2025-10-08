package o74;

import b94.e2;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import gf5.ad0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f317218d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e2 e2Var) {
        super(0);
        this.f317218d = e2Var;
    }

    @Override // di5.a
    public Object invoke() {
        gi1.b bVarH;
        i iVar = i.f317223a;
        ad0 ad0VarD = v4.d(this.f317218d);
        if (ad0VarD == null) {
            bVarH = null;
        } else if (iVar.f(ad0VarD)) {
            bVarH = v4.h(ad0VarD);
        } else {
            m2.e("MicroMsg.Ting.FloatBallController", "getPanelPlayInfo invalid taskSnapshot", null);
            bVarH = null;
        }
        if (bVarH != null) {
            e2 e2Var = this.f317218d;
            i.f317225c = null;
            bVarH.f394653f = v4.b(e2Var).h();
            bVarH.f394654g = i.f317227e;
            ((vt.b) iVar.c()).aa(bVarH);
        }
        return f0.f319900a;
    }
}
