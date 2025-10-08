package s82;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes14.dex */
public final class j implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353783d;

    public j(v vVar) {
        this.f353783d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        p82.b bVar = this.f353783d.f353805i;
        if (bVar != null) {
            float f16 = iIntValue;
            z zVar = (z) bVar;
            zVar.f353828k.a(f16 / 12.0f);
            y82.c cVar = zVar.f353823f;
            if (cVar != null) {
                cVar.setKeyShift((int) f16);
            }
        }
        return f0.f319900a;
    }
}
