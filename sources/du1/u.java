package du1;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.xe3;

/* loaded from: classes5.dex */
public final class u implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f216149d;

    public u(v vVar) {
        this.f216149d = vVar;
    }

    @Override // com.tencent.mm.network.l0
    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        uu4.z zVar;
        v vVar = this.f216149d;
        xe3 xe3Var = null;
        m2.j(vVar.f216152f, "ErrType: " + i17 + ", errCode:" + i18, null);
        if (i17 == 0 && i18 == 0) {
            j1.u().d().x(y2.USERINFO_EMOJI_STORE_REC_LIST_LAST_UPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
        } else {
            j1.u().d().x(y2.USERINFO_EMOJI_STORE_REC_LIST_LAST_UPDATE_TIME_LONG, Long.valueOf((System.currentTimeMillis() - 28800000) + 600000));
        }
        if (i18 == 0) {
            m2.j(vVar.f216152f, "insertCache, type:" + vVar.f216153g, null);
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4 r4VarF = r4.f();
            synchronized (r4VarF.f183736a) {
                zVar = r4VarF.f183742g;
            }
            int i19 = vVar.f216153g;
            com.tencent.mm.modelbase.o oVar = vVar.f216150d;
            if (oVar != null) {
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                if (fVar instanceof xe3) {
                    xe3Var = (xe3) fVar;
                }
            }
            zVar.x0(i19, xe3Var);
        }
        if (i17 == 0 || i17 == 4) {
            u0 u0Var = vVar.f216151e;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, vVar);
                return;
            }
            return;
        }
        u0 u0Var2 = vVar.f216151e;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, vVar);
        }
    }
}
