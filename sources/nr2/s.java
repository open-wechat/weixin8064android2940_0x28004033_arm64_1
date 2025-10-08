package nr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class s implements ITPPlayerListener.IOnSeekCompleteListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313505d;

    public s(v vVar) {
        this.f313505d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public final void onSeekComplete(ITPPlayer iTPPlayer) {
        v vVar = this.f313505d;
        m2.j(vVar.f313509a, iTPPlayer + " on seek", null);
        t0 t0Var = vVar.f313513e;
        if (t0Var != null) {
            ((j0) t0Var).a(false, 9, iTPPlayer);
        }
    }
}
