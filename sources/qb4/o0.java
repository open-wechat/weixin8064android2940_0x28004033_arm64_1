package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MultiVideoPluginLayout multiVideoPluginLayout) {
        super(2);
        this.f335346d = multiVideoPluginLayout;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue != iIntValue2) {
            MultiVideoPluginLayout multiVideoPluginLayout = this.f335346d;
            Object obj3 = multiVideoPluginLayout.G.f165658d.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoPluginLayout.G;
            u0Var.f165658d.remove(iIntValue);
            u0Var.f165658d.add(iIntValue2, (String) obj3);
            m2.j("MicroMsg.MultiVideoPluginLayout", "user change image index from:" + iIntValue + " to:" + iIntValue2, null);
        }
        return oh5.f0.f319900a;
    }
}
