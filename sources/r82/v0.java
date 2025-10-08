package r82;

import com.tencent.trtc.TXChorusMusicPlayer;
import kotlin.coroutines.Continuation;
import wq4.pz3;

/* loaded from: classes3.dex */
public final class v0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343327d;

    public v0(o2 o2Var) {
        this.f343327d = o2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.i iVar;
        int iIntValue = ((Number) obj).intValue();
        boolean z16 = qh0.g.f336981c;
        boolean z17 = this.f343327d.P == TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVSingController", "observeBgmPitch, ktvEnableChorus: " + z16 + ", isLeadSinger: " + z17, null);
        if (z16 && z17 && (iVar = this.f343327d.e4().f2613n) != null) {
            float f16 = (float) (iIntValue / 12.0d);
            synchronized (iVar.f2629c) {
                pz3 pz3Var = iVar.f2629c;
                if (pz3Var != null) {
                    pz3Var.f407835y = f16;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
