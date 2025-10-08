package x94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes14.dex */
public class j0 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f421697d;

    public j0(k0 k0Var) {
        this.f421697d = k0Var;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        k0 k0Var = this.f421697d;
        int i17 = k0Var.f421708c;
        k0Var.f421708c = k0Var.a();
        if (k0Var.f421708c != i17) {
            m2.j("MicroMsg.TopStory.TopStoryNetworkMgr", "network change current:%d change:%d", Integer.valueOf(i17), Integer.valueOf(k0Var.f421708c));
            x3.h(new i0(this, i17));
        }
    }
}
