package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardDetailUI;
import wq4.s45;

/* loaded from: classes4.dex */
public class d implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.m f224525a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayCardDetailUI f224526b;

    public d(HoneyPayCardDetailUI honeyPayCardDetailUI, ay2.m mVar) {
        this.f224526b = honeyPayCardDetailUI;
        this.f224525a = mVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        s45 s45Var = this.f224525a.f10326r;
        HoneyPayCardDetailUI honeyPayCardDetailUI = this.f224526b;
        honeyPayCardDetailUI.f133811r = s45Var;
        honeyPayCardDetailUI.M6();
    }
}
