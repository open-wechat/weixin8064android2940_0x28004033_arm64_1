package l31;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f295511d;

    public b(e eVar) {
        this.f295511d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j31.a aVar = new j31.a();
        e eVar = this.f295511d;
        t8 t8VarG0 = ((AppBrandRuntime) eVar.f295516b.get()).g0();
        String str = eVar.f295515a.f407928e;
        m2.j("MicroMsg.OnCanvasReportEventSampleConfigReceivedEvent", "hy: sending config; %s", str);
        aVar.u(t8VarG0);
        HashMap map = new HashMap(1);
        map.put("keyEventSampleConfig", str);
        aVar.t(map);
        aVar.m();
    }
}
