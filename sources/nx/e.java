package nx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.k40;
import gf5.n40;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qx.r f314931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f314932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f314933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f314934g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(qx.r rVar, List list, l lVar, kotlinx.coroutines.q qVar) {
        super(1);
        this.f314931d = rVar;
        this.f314932e = list;
        this.f314933f = lVar;
        this.f314934g = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        qx.r rVar = this.f314931d;
        rVar.f340815d = null;
        List list2 = this.f314932e;
        boolean z16 = list != null && list.size() == list2.size();
        l lVar = this.f314933f;
        if (z16) {
            int size = list2.size();
            for (int i16 = 0; i16 < size; i16++) {
                k40 reqInfo = (k40) list2.get(i16);
                n40 productInfo = (n40) list.get(i16);
                qx.e eVar = (qx.e) lVar.f314966d;
                eVar.getClass();
                kotlin.jvm.internal.o.g(productInfo, "productInfo");
                kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
                StringBuilder sb6 = new StringBuilder();
                sb6.append(reqInfo.f241522d);
                sb6.append('_');
                sb6.append(reqInfo.f241529n[5] ? reqInfo.f241526h : "");
                String string = sb6.toString();
                qx.c cVar = new qx.c(productInfo, System.currentTimeMillis() / 1000);
                eVar.f340788a.put(string, cVar);
                m2.j("Ecs.DefaultEcsCardInfoCacheStrategy", "update product cache for key" + string + " when:" + cVar.f340785b, null);
            }
        }
        StringBuilder sb7 = new StringBuilder("batchRequestProductCardInfo done for key:");
        sb7.append(rVar.getKey());
        sb7.append(", pending size: ");
        List list3 = (List) lVar.f314968f.get(rVar.getKey());
        sb7.append(list3 != null ? Integer.valueOf(list3.size()) : null);
        m2.j("Ecs.EcsCardMgrService", sb7.toString(), null);
        l.aa(lVar, rVar);
        ((kotlinx.coroutines.r) this.f314934g).resumeWith(Result.m311constructorimpl(list));
        return oh5.f0.f319900a;
    }
}
