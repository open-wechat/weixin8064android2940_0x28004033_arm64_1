package nx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.p40;
import gf5.r40;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qx.u f314936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f314937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f314938f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f314939g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(qx.u uVar, List list, l lVar, kotlinx.coroutines.q qVar) {
        super(1);
        this.f314936d = uVar;
        this.f314937e = list;
        this.f314938f = lVar;
        this.f314939g = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        qx.u uVar = this.f314936d;
        uVar.f340822d = null;
        char c16 = 1;
        List list2 = this.f314937e;
        int i16 = 0;
        boolean z16 = list != null && list.size() == list2.size();
        l lVar = this.f314938f;
        if (z16) {
            int size = list2.size();
            while (i16 < size) {
                p40 reqInfo = (p40) list2.get(i16);
                r40 shopCard = (r40) list.get(i16);
                qx.e eVar = (qx.e) lVar.f314966d;
                eVar.getClass();
                kotlin.jvm.internal.o.g(shopCard, "shopCard");
                kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
                String str = shopCard.f243902g[c16] ? shopCard.f243899d : "";
                qx.d dVar = new qx.d(shopCard, System.currentTimeMillis() / 1000);
                eVar.f340789b.put(str, dVar);
                m2.j("Ecs.DefaultEcsCardInfoCacheStrategy", "update shopCard cache for key" + str + " when:" + dVar.f340787b, null);
                i16++;
                list2 = list2;
                c16 = 1;
            }
        }
        StringBuilder sb6 = new StringBuilder("batchRequestShopCardInfo done for key:");
        sb6.append(uVar.getKey());
        sb6.append(", pending size: ");
        List list3 = (List) lVar.f314968f.get(uVar.getKey());
        sb6.append(list3 != null ? Integer.valueOf(list3.size()) : null);
        m2.j("Ecs.EcsCardMgrService", sb6.toString(), null);
        l.aa(lVar, uVar);
        ((kotlinx.coroutines.r) this.f314939g).resumeWith(Result.m311constructorimpl(list));
        return oh5.f0.f319900a;
    }
}
