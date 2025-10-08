package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class r extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f224037d;

    /* renamed from: e, reason: collision with root package name */
    public final long f224038e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f224039f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f224040g;

    public r(String chatroomName, long j16) {
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        this.f224037d = chatroomName;
        this.f224038e = j16;
        this.f224040g = oh5.h.b(oh5.i.f319905f, new q(this));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224039f = u0Var;
        Object value = this.f224040g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return dispatch(sVar, (com.tencent.mm.modelbase.o) value, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4565;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiPublishChatroomMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f224039f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
