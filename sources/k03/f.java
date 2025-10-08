package k03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class f implements t63.f {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.lite.api.g f285402a;

    public f(b bVar, com.tencent.mm.plugin.lite.api.g gVar) {
        this.f285402a = gVar;
    }

    @Override // t63.f
    public void a() {
        m2.s("MicroMsg.LiteAppCameraManager", "LiteAppCamera InitErrorCallback", null);
        HashMap map = new HashMap();
        map.put("error", "camera init error");
        this.f285402a.f(map);
    }
}
