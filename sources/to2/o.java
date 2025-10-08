package to2;

import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.af2;
import wq4.at0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f366313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar) {
        super(1);
        this.f366313d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        at0 at0Var;
        FinderItem item = (FinderItem) obj;
        kotlin.jvm.internal.o.g(item, "item");
        af2 af2Var = this.f366313d.f366359e;
        if (af2Var != null && (at0Var = (at0) af2Var.getCustom(11)) != null) {
            item.setColumnId(at0Var.getInteger(0));
        }
        k4.f118310d.put(Long.valueOf(item.getId()), item);
        t42.n2.f361110b.a().a(ph5.b0.c(item));
        return oh5.f0.f319900a;
    }
}
