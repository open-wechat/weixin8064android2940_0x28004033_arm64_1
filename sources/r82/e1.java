package r82;

import com.tencent.trtc.TXChorusMusicPlayer;
import kotlin.coroutines.Continuation;
import wq4.pz3;

/* loaded from: classes3.dex */
public final class e1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343169d;

    public e1(o2 o2Var) {
        this.f343169d = o2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.i iVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z16 = qh0.g.f336981c;
        int i16 = 1;
        boolean z17 = this.f343169d.P == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "observeOriginalSwitch, ktvEnableChorus: " + z16 + ", isLeadSinger: " + z17, null);
        if (z16 && z17 && (iVar = this.f343169d.e4().f2613n) != null) {
            synchronized (iVar.f2629c) {
                pz3 pz3Var = iVar.f2629c;
                if (pz3Var != null) {
                    if (!zBooleanValue) {
                        i16 = 0;
                    }
                    pz3Var.f407833w = i16;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
