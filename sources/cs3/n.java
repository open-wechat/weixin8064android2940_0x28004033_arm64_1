package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.p f205801e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.p pVar, int i16) {
        super(i16);
        this.f205801e = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ot3.s
    public void b(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$followRequest$2");
        di5.p pVar = this.f205801e;
        if (i16 != 0) {
            pVar.invoke(Integer.valueOf(i16), "");
            SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$followRequest$2");
            return;
        }
        if (n1Var instanceof gr.l) {
            String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
            pVar.invoke(0, strL != null ? strL : "");
        } else if (n1Var instanceof o60.s) {
            String str = ((ox0.o) ((o60.s) n1Var)).f322932f;
            pVar.invoke(0, str != null ? str : "");
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$followRequest$2");
    }
}
