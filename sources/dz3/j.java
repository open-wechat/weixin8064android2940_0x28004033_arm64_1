package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f217608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(d0 d0Var) {
        super(0);
        this.f217608d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$entranceMap$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$entranceMap$2");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d0 d0Var = this.f217608d;
        d0.B3(d0Var, linkedHashMap, new g0(d0Var.getContext()));
        d0.B3(d0Var, linkedHashMap, new b(d0Var.getContext()));
        d0.B3(d0Var, linkedHashMap, new h(d0Var.getContext()));
        d0.B3(d0Var, linkedHashMap, new j0(d0Var.getContext()));
        d0.B3(d0Var, linkedHashMap, new k0(d0Var.getContext()));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$entranceMap$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$entranceMap$2");
        return linkedHashMap;
    }
}
