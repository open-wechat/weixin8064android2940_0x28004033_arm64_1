package aw2;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes6.dex */
public class m implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r[] f10118a;

    public m(com.tencent.mm.ipcinvoker.r[] rVarArr) {
        this.f10118a = rVarArr;
    }

    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.GameCenterUtil", "gamelog.util, startLiteApp fail", null);
        com.tencent.mm.ipcinvoker.r[] rVarArr = this.f10118a;
        d0.h(rVarArr[0]);
        rVarArr[0] = null;
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.GameCenterUtil", "gamelog.util, startLiteApp success", null);
        com.tencent.mm.ipcinvoker.r[] rVarArr = this.f10118a;
        d0.h(rVarArr[0]);
        rVarArr[0] = null;
    }
}
