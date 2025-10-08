package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class n extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f224026d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f224027e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f224028f;

    public n(String chatroomName) {
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        this.f224026d = chatroomName;
        this.f224028f = oh5.h.b(oh5.i.f319905f, new m(this));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224027e = u0Var;
        return dispatch(sVar, getCommReqResp(), this);
    }

    public final com.tencent.mm.modelbase.o getCommReqResp() {
        Object value = this.f224028f.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (com.tencent.mm.modelbase.o) value;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5069;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiGetUserAtMemberList", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f224027e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
