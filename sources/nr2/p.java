package nr2;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class p implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313481d;

    public p(v vVar) {
        this.f313481d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        e4 e4Var;
        v vVar = this.f313481d;
        m2.j(vVar.f313509a, "FVPlayer video_status " + iTPPlayer + " prepared", null);
        vVar.f313519k = true;
        t0 t0Var = vVar.f313513e;
        if (t0Var != null) {
            ((j0) t0Var).a(false, 3, iTPPlayer);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1414, 0);
        e4 e4Var2 = vVar.f313522n;
        if (!(e4Var2 != null && e4Var2.e()) || (e4Var = vVar.f313522n) == null) {
            return;
        }
        e4Var.c(500L, 500L);
    }
}
