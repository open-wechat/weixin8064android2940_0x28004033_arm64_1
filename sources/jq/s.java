package jq;

import com.tencent.mm.storage.y2;
import java.util.List;
import rg0.j1;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f281997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f281998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f281999f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y2 y2Var, y2 y2Var2, t tVar) {
        super(3);
        this.f281997d = y2Var;
        this.f281998e = y2Var2;
        this.f281999f = tVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        List needInfoList = (List) obj2;
        com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) obj3;
        kotlin.jvm.internal.o.g(needInfoList, "needInfoList");
        y2 y2Var = this.f281997d;
        y2 y2Var2 = this.f281998e;
        if (zBooleanValue) {
            j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis() + 86400000));
            j1.u().d().x(y2Var2, Boolean.FALSE);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(164L, 0L, 1L, false);
            new h(needInfoList, gVar, new r(this.f281999f, y2Var2));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(164L, 1L, 1L, false);
            j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis() + 3600000));
            j1.u().d().x(y2Var2, Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
