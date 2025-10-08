package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f14073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14074e;

    public z(c3 c3Var, MusicMvMakerUI musicMvMakerUI) {
        this.f14073d = c3Var;
        this.f14074e = musicMvMakerUI;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        HashSet hashSet = (HashSet) obj;
        boolean z16 = false;
        if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ya3.c) it.next()).f433456e != 0) {
                    z16 = true;
                    break;
                }
            }
        }
        if (this.f14073d.C3()) {
            int i16 = MusicMvMakerUI.f142053v;
            this.f14074e.T6(z16);
        }
        return oh5.f0.f319900a;
    }
}
