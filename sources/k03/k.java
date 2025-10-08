package k03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f285409d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285410e;

    /* renamed from: f */
    public final /* synthetic */ b f285411f;

    public k(b bVar, Map map, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285411f = bVar;
        this.f285409d = map;
        this.f285410e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.LiteAppCameraManager", "LiteAppCamera startRecord onTimer", null);
        b bVar = this.f285411f;
        bVar.I = true;
        bVar.k(this.f285409d, this.f285410e);
    }
}
