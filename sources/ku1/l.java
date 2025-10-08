package ku1;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f294106d = new l();

    public l() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nu1.k it = (nu1.k) obj;
        kotlin.jvm.internal.o.g(it, "it");
        for (Map.Entry entry : it.f314739a.entrySet()) {
            EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
            emoticonStoreActionStructB.f53310j = ((Number) entry.getKey()).intValue();
            emoticonStoreActionStructB.f53306f = 1;
            emoticonStoreActionStructB.f53305e = 1;
            emoticonStoreActionStructB.f53304d = nu1.a.f314726a;
            nu1.j.f314734e.a(emoticonStoreActionStructB, (List) entry.getValue());
            emoticonStoreActionStructB.k();
        }
        return oh5.f0.f319900a;
    }
}
