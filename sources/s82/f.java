package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353777d;

    public f(v vVar) {
        this.f353777d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        m2.j("KTVSongPlayManager", "observeAccompanyVolumeChange: " + iIntValue, null);
        p82.b bVar = this.f353777d.f353805i;
        if (bVar != null) {
            z zVar = (z) bVar;
            m2.j(zVar.f353821d, "setVolume volume: " + iIntValue, null);
            zVar.f353828k.setVolume(iIntValue);
        }
        return f0.f319900a;
    }
}
