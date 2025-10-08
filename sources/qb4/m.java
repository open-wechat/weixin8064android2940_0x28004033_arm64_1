package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        super(2);
        this.f335339d = multiVideoFullScreenPluginLayout;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue != iIntValue2) {
            MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335339d;
            Object obj3 = multiVideoFullScreenPluginLayout.H.f165658d.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoFullScreenPluginLayout.H;
            u0Var.f165658d.remove(iIntValue);
            u0Var.f165658d.add(iIntValue2, (String) obj3);
            m2.j("MicroMsg.MultiVideoFullScreenPluginLayout", "user change image index from:" + iIntValue + " to:" + iIntValue2, null);
        }
        return oh5.f0.f319900a;
    }
}
