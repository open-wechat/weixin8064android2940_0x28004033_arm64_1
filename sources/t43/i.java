package t43;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import k43.k;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class i extends k implements a {

    /* renamed from: d */
    public final Map f361441d;

    /* renamed from: e */
    public final Map f361442e;

    /* renamed from: f */
    public final LifecycleScope f361443f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f361441d = new LinkedHashMap();
        this.f361442e = new LinkedHashMap();
        this.f361443f = new LifecycleScope("ScopeLiveStateManager", activity, 1);
    }

    public static void N3(i iVar, l43.k kVar, e state, f fVar, d53.c cVar, q43.f fVar2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyState");
        }
        f info = (i16 & 2) != 0 ? new f(null, null, 0, 0.0f, 15, null) : fVar;
        d53.c cVarA = (i16 & 4) != 0 ? null : cVar;
        q43.f fVar3 = (i16 & 8) != 0 ? null : fVar2;
        iVar.getClass();
        o.g(kVar, "<this>");
        o.g(state, "state");
        o.g(info, "info");
        if (cVarA == null) {
            cVarA = kVar.a();
        }
        d53.c cVar2 = cVarA;
        q43.f fVarE = fVar3 == null ? kVar.e() : fVar3;
        if (cVar2 == null || fVarE == null) {
            throw new RuntimeException("live load param is null");
        }
        String id6 = kVar.getId();
        info.f361431a = state;
        iVar.f361442e.put(iVar.L3(kVar), info);
        Map map = iVar.f361441d;
        if (!map.containsKey(id6)) {
            m2.e("MediaGallery.ScopeLiveStateManager", "notify listener error, cannot find with id: " + id6 + " , state: " + state.name(), null);
            return;
        }
        WeakReference weakReference = (WeakReference) ((LinkedHashMap) map).get(id6);
        g gVar = weakReference != null ? (g) weakReference.get() : null;
        if (gVar != null) {
            us4.i.c(iVar.f361443f, null, new h(id6, state, gVar, cVar2, fVarE, info, null), 1, null);
            return;
        }
        m2.e("MediaGallery.ScopeLiveStateManager", "notify listener error, weak ref is invalid: " + id6 + " , state: " + state.name(), null);
    }

    public abstract void K3();

    public final String L3(l43.k kVar) {
        o.g(kVar, "<this>");
        return kVar.getId() + '@' + kVar.getLevel().name();
    }

    public f M3(l43.k mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        return (f) ((LinkedHashMap) this.f361442e).get(L3(mediaInfo));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((LinkedHashMap) this.f361441d).clear();
        K3();
    }
}
