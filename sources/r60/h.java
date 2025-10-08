package r60;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.feature.openmsg.uic.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f342739a;

    public h(j jVar) {
        this.f342739a = jVar;
    }

    @Override // r60.e
    public void a(Object obj, int i16) {
        e0 item = (e0) obj;
        o.g(item, "item");
        NetworkDeviceInfo networkDeviceInfo = item.f63385d;
        int iHashCode = networkDeviceInfo.hashCode();
        j jVar = this.f342739a;
        if (jVar.f342744d.indexOfKey(iHashCode) >= 0) {
            return;
        }
        jVar.f342744d.put(iHashCode, true);
        ((va1.f) jVar.f342741a).i(1L, networkDeviceInfo.f62743d, networkDeviceInfo.f62745f, networkDeviceInfo.f62751o ? networkDeviceInfo.f62752p : 3);
    }
}
