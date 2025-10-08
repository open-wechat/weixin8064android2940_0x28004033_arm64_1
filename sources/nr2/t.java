package nr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class t implements ITPPlayerListener.IOnStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313506d;

    public t(v vVar) {
        this.f313506d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public final void onStateChange(int i16, int i17) {
        t0 t0Var;
        v vVar = this.f313506d;
        m2.j(vVar.f313509a, vVar.f313511c + " prestate: " + i16 + ", curState: " + i17, null);
        vVar.f313518j = i17;
        if (i17 != 3 || (t0Var = vVar.f313513e) == null) {
            return;
        }
        ((j0) t0Var).a(false, 5, null);
    }
}
