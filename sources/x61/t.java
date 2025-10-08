package x61;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes8.dex */
public class t implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f420976a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f420977b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f420978c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f420979d;

    public t(z zVar, Map map, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f420979d = zVar;
        this.f420976a = map;
        this.f420977b = lVar;
        this.f420978c = i16;
    }

    @Override // x61.v
    public void a(int i16) {
        m2.j("MicroMsg.JsApiGetNetworkType", "onGetSignalStrength, dbm: " + i16, null);
        Map map = this.f420976a;
        if (Integer.MAX_VALUE != i16) {
            map.put("signalStrength", Integer.valueOf(i16));
        }
        this.f420977b.a(this.f420978c, this.f420979d.r("ok", map));
    }
}
