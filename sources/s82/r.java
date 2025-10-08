package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class r implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353795d;

    public r(v vVar) {
        this.f353795d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        m2.j("KTVSongPlayManager", "observeVoiceVolumeChange: " + iIntValue, null);
        v vVar = this.f353795d;
        vVar.p(iIntValue);
        vVar.q(iIntValue);
        return f0.f319900a;
    }
}
