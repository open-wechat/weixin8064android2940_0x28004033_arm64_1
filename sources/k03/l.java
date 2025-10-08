package k03;

import java.util.Map;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f285412d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285413e;

    /* renamed from: f */
    public final /* synthetic */ b f285414f;

    public l(b bVar, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285414f = bVar;
        this.f285412d = map;
        this.f285413e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f285414f.g(this.f285412d, this.f285413e);
    }
}
