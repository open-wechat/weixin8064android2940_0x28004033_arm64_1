package nr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class r implements ITPPlayerListener.IOnCompletionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313499d;

    public r(v vVar) {
        this.f313499d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public final void onCompletion(ITPPlayer iTPPlayer) {
        v vVar = this.f313499d;
        m2.j(vVar.f313509a, iTPPlayer + " on complete", null);
        t0 t0Var = vVar.f313513e;
        if (t0Var != null) {
            ((j0) t0Var).a(false, 4, iTPPlayer);
        }
    }
}
