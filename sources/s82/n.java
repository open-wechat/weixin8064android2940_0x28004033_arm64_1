package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class n implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353789d;

    public n(v vVar) {
        this.f353789d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.k kVar = (ae2.k) obj;
        m2.j("KTVSongPlayManager", "voiceEarMonitorSwitch: " + kVar, null);
        v vVar = this.f353789d;
        vVar.f353811r.b(kVar);
        vVar.f353812s.b(kVar);
        return f0.f319900a;
    }
}
