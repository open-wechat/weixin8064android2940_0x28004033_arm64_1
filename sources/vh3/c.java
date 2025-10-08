package vh3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f381788d;

    public c(h hVar) {
        this.f381788d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = this.f381788d.f381805f;
        o.f(map, "access$getViewMap$p(...)");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((BasePluginLayout) ((Map.Entry) it.next()).getValue()).onDetach();
        }
    }
}
