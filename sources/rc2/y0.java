package rc2;

import com.tencent.mm.plugin.finder.live.plugin.ld0;
import wq4.dj1;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(e1 e1Var) {
        super(0);
        this.f344333d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e1 e1Var = this.f344333d;
        ld0 ld0Var = (ld0) e1Var.f344178f.W0(ld0.class);
        int iG1 = ld0Var != null ? ld0Var.G1(e1Var.f344176d) : 0;
        if (e1Var.f344187r != iG1) {
            dj1 dj1Var = null;
            com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "newVisibleSize:" + iG1 + ", visibleSize:" + e1Var.f344187r, null);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = e1Var.f344178f;
            dj1 dj1Var2 = (dj1) ((h62.t) iVar.P0(h62.t.class)).f259306n.getValue();
            if (dj1Var2 != null) {
                dj1Var = new dj1();
                byte[] byteArray = dj1Var2.toByteArray();
                if (byteArray != null) {
                    try {
                        dj1Var.parseFrom(byteArray);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
            }
            ((h62.t) iVar.P0(h62.t.class)).f259306n.postValue(dj1Var);
        }
        return oh5.f0.f319900a;
    }
}
