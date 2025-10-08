package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224528a;

    public e(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        this.f224528a = honeyPayCardManagerUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224528a;
        String str = honeyPayCardManagerUI.f133794e;
        int i16 = HoneyPayCardManagerUI.Z;
        m2.j(honeyPayCardManagerUI.f133794e, "do modify notify", null);
        ay2.i iVar = new ay2.i(z16 ? 1 : 0);
        iVar.N(honeyPayCardManagerUI);
        honeyPayCardManagerUI.doSceneProgress(iVar, false);
    }
}
