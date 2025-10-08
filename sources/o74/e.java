package o74;

import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import gf5.ad0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ad0 f317217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ad0 ad0Var) {
        super(0);
        this.f317217d = ad0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = i.f317223a;
        if (iVar.f(this.f317217d)) {
            gi1.b bVarH = v4.h(this.f317217d);
            if (bVarH != null) {
                bVarH.f394653f = false;
                bVarH.f394654g = i.f317227e;
                ((vt.b) iVar.c()).aa(bVarH);
            }
        } else {
            m2.e("MicroMsg.Ting.FloatBallController", "getPanelPlayInfo invalid taskSnapshot", null);
        }
        return f0.f319900a;
    }
}
