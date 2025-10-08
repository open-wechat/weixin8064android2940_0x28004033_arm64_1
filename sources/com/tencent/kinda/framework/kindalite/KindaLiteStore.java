package com.tencent.kinda.framework.kindalite;

import bv4.n0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.r;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J,\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteStore;", "Lcom/tencent/mm/plugin/lite/r;", "", "initStore", "", "sessionId", "Lcom/tencent/kinda/framework/kindalite/KindaLiteStoreCallback;", "callback", "Loh5/f0;", "addStoreCallback", "", "instanceId", "actionName", "", "data", "", "callbackId", "onDispatch", "Lcom/tencent/mm/plugin/lite/s;", "store", "Lcom/tencent/mm/plugin/lite/s;", "", "Ljava/lang/ref/WeakReference;", "storeCallbacks", "Ljava/util/Map;", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaLiteStore implements r {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile KindaLiteStore INSTANCE = null;
    public static final String STORE_APP_ID = "wxalitenative35516dec8343edbd2a6b57fe2bd3d498@pay";
    private static final String TAG = "KindaLiteStore";
    private s store;
    private Map<String, WeakReference<KindaLiteStoreCallback>> storeCallbacks;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/KindaLiteStore$Companion;", "", "()V", "INSTANCE", "Lcom/tencent/kinda/framework/kindalite/KindaLiteStore;", "STORE_APP_ID", "", "TAG", "getInstance", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final KindaLiteStore getInstance() {
            KindaLiteStore kindaLiteStore = KindaLiteStore.INSTANCE;
            if (kindaLiteStore == null) {
                synchronized (this) {
                    kindaLiteStore = KindaLiteStore.INSTANCE;
                    if (kindaLiteStore == null) {
                        kindaLiteStore = new KindaLiteStore(null);
                        KindaLiteStore.INSTANCE = kindaLiteStore;
                    }
                }
            }
            return kindaLiteStore;
        }
    }

    private KindaLiteStore() {
    }

    public /* synthetic */ KindaLiteStore(i iVar) {
        this();
    }

    public final void addStoreCallback(String sessionId, KindaLiteStoreCallback callback) {
        o.g(sessionId, "sessionId");
        o.g(callback, "callback");
        if (this.storeCallbacks == null) {
            this.storeCallbacks = new WeakHashMap();
        }
        Map<String, WeakReference<KindaLiteStoreCallback>> map = this.storeCallbacks;
        if (map != null) {
            map.put(sessionId, new WeakReference<>(callback));
        }
    }

    public final boolean initStore() {
        if (this.store != null) {
            return true;
        }
        s sVar = new s();
        this.store = sVar;
        sVar.f135536d = this;
        g0 g0Var = (g0) n0.c(g0.class);
        s sVar2 = this.store;
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        LiteAppCenter.addGlobalStore(STORE_APP_ID, sVar2);
        return true;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long instanceId, String actionName, Object data, int callbackId) {
        JSONObject jSONObject;
        m2.j(TAG, "onDispatch instanceId: " + instanceId + " actionName: " + actionName + " data: " + data + " callbackId: " + callbackId, null);
        try {
            if (data instanceof String) {
                jSONObject = new JSONObject((String) data);
            } else {
                if (!(data instanceof JSONObject)) {
                    m2.j(TAG, "data invalid, require JSONObject", null);
                    return false;
                }
                jSONObject = (JSONObject) data;
            }
            JSONObject jSONObject2 = jSONObject;
            Map<String, WeakReference<KindaLiteStoreCallback>> map = this.storeCallbacks;
            if (map != null) {
                map.size();
            }
            String strOptString = jSONObject2.optString("sessionId");
            o.d(strOptString);
            if (strOptString.length() == 0) {
                m2.e(TAG, "sessionId not found", null);
                return false;
            }
            Map<String, WeakReference<KindaLiteStoreCallback>> map2 = this.storeCallbacks;
            WeakReference<KindaLiteStoreCallback> weakReference = map2 != null ? map2.get(strOptString) : null;
            KindaLiteStoreCallback kindaLiteStoreCallback = weakReference != null ? weakReference.get() : null;
            if (kindaLiteStoreCallback != null) {
                return kindaLiteStoreCallback.onStoreDispatch(instanceId, actionName, jSONObject2, callbackId);
            }
            m2.e(TAG, "callback not found, sessionId: ".concat(strOptString), null);
            return false;
        } catch (Exception e16) {
            m2.e(TAG, "JSON parse failed", e16);
            return false;
        }
    }
}
