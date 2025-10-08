package ei0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes13.dex */
public final class f0 implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d */
    public final /* synthetic */ v0 f221398d;

    /* renamed from: e */
    public final /* synthetic */ String f221399e;

    public f0(v0 v0Var, String str) {
        this.f221398d = v0Var;
        this.f221399e = str;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        int videoHeight;
        int videoWidth;
        v0 v0Var = this.f221398d;
        ITPPlayer iTPPlayer2 = v0Var.W;
        if (iTPPlayer2 != null) {
            iTPPlayer2.start();
        }
        m2.j("MicroMsg.LiveCore", "startPushLocalVideo success", null);
        ri0.j0 j0Var = v0Var.f221499r;
        wm0.c cVar = wm0.c.f393521a;
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(this.f221399e, true);
        if (bVarC != null) {
            videoHeight = bVarC.f152633d;
        } else {
            ITPPlayer iTPPlayer3 = v0Var.W;
            videoHeight = iTPPlayer3 != null ? iTPPlayer3.getVideoHeight() : 0;
        }
        wm0.c.f393522b = videoHeight;
        if (bVarC != null) {
            videoWidth = bVarC.f152632c;
        } else {
            ITPPlayer iTPPlayer4 = v0Var.W;
            videoWidth = iTPPlayer4 != null ? iTPPlayer4.getVideoWidth() : 0;
        }
        wm0.c.f393523c = videoWidth;
        wm0.c.f393524d = bVarC != null ? bVarC.f152643n : 0;
        wm0.c.f393528h = false;
        j0Var.p(cVar);
        v0Var.f221499r.setOnDrawListener(new e0(v0Var));
    }
}
