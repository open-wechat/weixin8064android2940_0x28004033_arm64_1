package r43;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import k43.k;
import kotlin.jvm.internal.o;
import q43.e;
import q43.f;
import q43.j;
import us4.i;

/* loaded from: classes3.dex */
public abstract class b extends k implements e {

    /* renamed from: d, reason: collision with root package name */
    public final Map f341959d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f341960e;

    /* renamed from: f, reason: collision with root package name */
    public final LifecycleScope f341961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f341959d = new LinkedHashMap();
        this.f341960e = new LinkedHashMap();
        this.f341961f = new LifecycleScope("ScopeImageStateManager", activity, 1);
    }

    public void G2(l43.k mediaInfo, q43.k listener) {
        o.g(mediaInfo, "mediaInfo");
        o.g(listener, "listener");
        this.f341960e.put(mediaInfo.getId(), new WeakReference(listener));
    }

    @Override // q43.e
    public j I2(l43.k mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        j jVar = (j) ((LinkedHashMap) this.f341959d).get(mediaInfo.getId());
        return jVar == null ? j.f333080o : jVar;
    }

    public abstract void K3();

    public final void L3(l43.k kVar, j state, f param) {
        o.g(kVar, "<this>");
        o.g(state, "state");
        o.g(param, "param");
        String id6 = kVar.getId();
        this.f341959d.put(id6, state);
        m2.e("MediaGallery.ScopeImageStateManager", "update stateMap: id: " + id6 + ", state: " + state.name(), null);
        Map map = this.f341960e;
        if (!map.containsKey(id6)) {
            m2.e("MediaGallery.ScopeImageStateManager", "notify listener error, cannot find with id: " + id6 + " , state: " + state.name(), null);
            return;
        }
        WeakReference weakReference = (WeakReference) ((LinkedHashMap) map).get(id6);
        q43.k kVar2 = weakReference != null ? (q43.k) weakReference.get() : null;
        if (kVar2 != null) {
            i.c(this.f341961f, null, new a(id6, state, kVar2, param, null), 1, null);
            return;
        }
        m2.e("MediaGallery.ScopeImageStateManager", "notify listener error, weak ref is invalid: " + id6 + " , state: " + state.name(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((LinkedHashMap) this.f341960e).clear();
        K3();
    }
}
