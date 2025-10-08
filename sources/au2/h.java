package au2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h extends n1 implements l0 {

    /* renamed from: d */
    public u0 f9306d;

    /* renamed from: e */
    public final oh5.g f9307e = oh5.h.b(oh5.i.f319905f, new g(this));

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f9306d = u0Var;
        Object value = this.f9307e.getValue();
        o.f(value, "getValue(...)");
        return dispatch(sVar, (com.tencent.mm.modelbase.o) value, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 9911;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiGetRecommendVideoList", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f9306d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
