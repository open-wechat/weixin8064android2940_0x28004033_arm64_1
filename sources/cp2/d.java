package cp2;

import com.tencent.mm.sdk.platformtools.m2;
import zd2.v0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f205148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f205148d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f205148d;
        if (((v0) eVar.P0(v0.class)).W4()) {
            if (((v0) eVar.P0(v0.class)).Q5) {
                a aVar = eVar.f205151r;
                if (aVar != null) {
                    ah0.v.V(new t((u) aVar));
                }
                ((v0) eVar.P0(v0.class)).Q5 = false;
            } else {
                a aVar2 = eVar.f205151r;
                if (aVar2 != null) {
                    u uVar = (u) aVar2;
                    if (uVar.f205196n && ((v0) uVar.f205190e.a(v0.class)).O5 != null) {
                        uVar.f205196n = false;
                        m2.j(uVar.f205192g, "updateHelpShowBubble", null);
                        com.tencent.mm.plugin.finder.live.view.k0 k0VarC = uVar.c();
                        if (k0VarC != null) {
                            ld2.u.o(k0VarC, null, null, new s(uVar, null), 3, null);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
