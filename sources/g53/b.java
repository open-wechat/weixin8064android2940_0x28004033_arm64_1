package g53;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import d53.c;
import d53.d;
import d53.e;
import d53.f;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import k43.k;
import kotlin.jvm.internal.o;
import us4.i;

/* loaded from: classes3.dex */
public abstract class b extends k implements d53.b {

    /* renamed from: d, reason: collision with root package name */
    public final Map f236154d;

    /* renamed from: e, reason: collision with root package name */
    public final LifecycleScope f236155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f236154d = new LinkedHashMap();
        this.f236155e = new LifecycleScope("ScopeVideoStateManager", activity, 1);
    }

    public static /* synthetic */ void M3(b bVar, l43.k kVar, d dVar, c cVar, e eVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyState");
        }
        if ((i16 & 4) != 0) {
            eVar = new e(null, 0, 0.0f, 7, null);
        }
        bVar.L3(kVar, dVar, cVar, eVar);
    }

    public abstract void K3();

    public final void L3(l43.k kVar, d state, c param, e info) {
        o.g(kVar, "<this>");
        o.g(state, "state");
        o.g(param, "param");
        o.g(info, "info");
        String id6 = kVar.getId();
        Map map = this.f236154d;
        if (!map.containsKey(id6)) {
            m2.e("MediaGallery.ScopeVideoStateManager", "notify listener error, cannot find with id: " + id6 + " , state: " + state.name(), null);
            return;
        }
        WeakReference weakReference = (WeakReference) ((LinkedHashMap) map).get(id6);
        f fVar = weakReference != null ? (f) weakReference.get() : null;
        if (fVar != null) {
            i.c(this.f236155e, null, new a(id6, state, fVar, param, info, null), 1, null);
            return;
        }
        m2.e("MediaGallery.ScopeVideoStateManager", "notify listener error, weak ref is invalid: " + id6 + " , state: " + state.name(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((LinkedHashMap) this.f236154d).clear();
        K3();
    }

    @Override // d53.b
    public void u3(l43.k mediaInfo, f listener) {
        o.g(mediaInfo, "mediaInfo");
        o.g(listener, "listener");
        this.f236154d.put(mediaInfo.getId(), new WeakReference(listener));
    }
}
