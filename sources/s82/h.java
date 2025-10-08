package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class h implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f353780d;

    public h(v vVar) {
        this.f353780d = vVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        v vVar = this.f353780d;
        boolean zF3 = ((ae2.g) vVar.f353801e.a(ae2.g.class)).F3();
        f0 f0Var = f0.f319900a;
        if (zF3) {
            m2.j("KTVSongPlayManager", "audioRouteChange: " + iIntValue, null);
            tb2.e eVar = vVar.f353801e;
            i2 i2Var = ((ae2.e) eVar.a(ae2.e.class)).f2603n;
            ((g3) i2Var).i(Boolean.valueOf(iIntValue == 2));
            p82.b bVar = vVar.f353805i;
            if (bVar != null) {
                double d16 = (iIntValue == 2 || iIntValue == 4) ? 1.0d : 0.8d;
                y82.c cVar = ((z) bVar).f353823f;
                if (cVar != null) {
                    cVar.b(d16);
                }
            }
        }
        return f0Var;
    }
}
