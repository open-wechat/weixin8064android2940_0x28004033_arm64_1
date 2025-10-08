package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class b0 extends HashMap {

    /* renamed from: d, reason: collision with root package name */
    public final int f208506d;

    public b0(int i16) {
        this.f208506d = i16;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized void clear() {
        LiveRoomControllerStore.Companion.getClass();
        m2.j(LiveRoomControllerStore.TAG, "clear(" + hashCode() + ')', null);
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object get(Object obj) {
        return super.get(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object put(Object obj, Object obj2) {
        LiveRoomControllerStore.Companion.getClass();
        m2.j(LiveRoomControllerStore.TAG, "put(" + hashCode() + ") ,LiveRoomController(" + this.f208506d + ") " + obj, null);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public synchronized Object remove(Object obj) {
        LiveRoomControllerStore.Companion.getClass();
        m2.j(LiveRoomControllerStore.TAG, "remove(" + hashCode() + ") " + obj, null);
        return super.remove(obj);
    }
}
