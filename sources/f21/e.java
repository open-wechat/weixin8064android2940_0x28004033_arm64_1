package f21;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f225711a = new HashMap();

    public void a(b bVar) {
        if (bVar == null || x8.K0(bVar.f225701a)) {
            m2.e("MicroMsg.AppbrandMediaCdnItemManager", "item is null or local id is null, ignore this add", null);
        } else {
            m2.j("MicroMsg.AppbrandMediaCdnItemManager", "add cdn item, local id : %s, file path : %s", bVar.f225701a, bVar.f225702b);
            this.f225711a.put(bVar.f225701a, bVar);
        }
    }
}
