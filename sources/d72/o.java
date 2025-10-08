package d72;

import androidx.lifecycle.j1;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb5.o f208536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208537e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(xb5.o oVar, LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208536d = oVar;
        this.f208537e = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        xb5.o oVar = xb5.o.f422295d;
        LiveRoomControllerStore liveRoomControllerStore = this.f208537e;
        xb5.o oVar2 = this.f208536d;
        if (oVar2 == oVar) {
            LiveRoomControllerStore.Companion.getClass();
            m2.j(LiveRoomControllerStore.TAG, ShareConstants.RES_STORE_TITLE + liveRoomControllerStore.hashCode() + " mode invalid, skip initController", null);
        } else if (liveRoomControllerStore.hasInitialized()) {
            LiveRoomControllerStore.Companion.getClass();
            m2.j(LiveRoomControllerStore.TAG, ShareConstants.RES_STORE_TITLE + liveRoomControllerStore.hashCode() + " hasInitialized, skip initController", null);
        } else {
            y yVar = y.f208552a;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(y.f208553b);
            Map map = y.f208554c;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (((List) entry.getValue()).contains(oVar2)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            arrayList.addAll(linkedHashMap.keySet());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                LiveRoomControllerStore.Companion.getClass();
                liveRoomControllerStore.getControllers().add((LiveRoomController) new j1(liveRoomControllerStore.getViewModel(), new z(liveRoomControllerStore)).b(liveRoomControllerStore.getKey(cls), cls));
            }
            Iterator<T> it5 = liveRoomControllerStore.getControllers().iterator();
            while (it5.hasNext()) {
                ((LiveRoomController) it5.next()).onLiveActivate();
            }
        }
        return oh5.f0.f319900a;
    }
}
