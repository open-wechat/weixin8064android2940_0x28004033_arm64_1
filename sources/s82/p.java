package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes14.dex */
public final class p implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353792d;

    public p(v vVar) {
        this.f353792d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("KTVSongPlayManager", "voiceEarMonitorSwitch: " + zBooleanValue, null);
        v vVar = this.f353792d;
        vVar.f353802f.getAudioEffectManager().enableVoiceEarMonitor(zBooleanValue);
        vVar.q(((Number) ((g3) ((ae2.e) vVar.f353801e.a(ae2.e.class)).f2599g).getValue()).intValue());
        return f0.f319900a;
    }
}
