package tg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.NewEntranceItemConvertFactory;
import qb2.y9;
import ug2.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewEntranceItemConvertFactory f364335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(NewEntranceItemConvertFactory newEntranceItemConvertFactory) {
        super(3);
        this.f364335d = newEntranceItemConvertFactory;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        y9 option = (y9) obj;
        int iIntValue = ((Number) obj2).intValue();
        f0 item = (f0) obj3;
        kotlin.jvm.internal.o.g(option, "option");
        kotlin.jvm.internal.o.g(item, "item");
        this.f364335d.outsideOperator.h(option, iIntValue, item);
        return oh5.f0.f319900a;
    }
}
