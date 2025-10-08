package i31;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import p31.l0;

/* loaded from: classes6.dex */
public final /* synthetic */ class i$$e implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f266566a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f266567b;

    public /* synthetic */ i$$e(i iVar, c0 c0Var) {
        this.f266566a = iVar;
        this.f266567b = c0Var;
    }

    public final void a(long j16) {
        i iVar = this.f266566a;
        iVar.getClass();
        m2.j("MicroMsg.WAGameJsApiScreenRecorderOperate", "hy: relative ticks in ms: %d", Long.valueOf(j16));
        a aVar = iVar.f266553g;
        aVar.u(this.f266567b);
        m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch stamp change: %d", Long.valueOf(j16));
        HashMap map = new HashMap(2);
        map.put("state", "timeUpdate");
        map.put("currentTime", Long.valueOf(j16));
        aVar.t(map);
        aVar.m();
    }
}
