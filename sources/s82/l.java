package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class l implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353786d;

    public l(v vVar) {
        this.f353786d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p82.b bVar = this.f353786d.f353805i;
        if (bVar != null) {
            q82.p pVar = zBooleanValue ? q82.p.f333671e : q82.p.f333670d;
            z zVar = (z) bVar;
            m2.j(zVar.f353821d, "switchMusicChannel channel: " + pVar, null);
            zVar.f353828k.e(pVar);
        }
        return f0.f319900a;
    }
}
