package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class w extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f224049d;

    /* renamed from: e, reason: collision with root package name */
    public final String f224050e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f224051f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f224052g;

    public w(String chatroomName, String str) {
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        this.f224049d = chatroomName;
        this.f224050e = str;
        this.f224052g = oh5.h.b(oh5.i.f319905f, new v(this));
    }

    public final SyncChatroomMemberRequest K() {
        Object value = this.f224052g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) value).f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberRequest");
        return (SyncChatroomMemberRequest) fVar;
    }

    public final SyncChatroomMemberResponse L() {
        Object value = this.f224052g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) value).f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.SyncChatroomMemberResponse");
        return (SyncChatroomMemberResponse) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224051f = u0Var;
        Object value = this.f224052g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return dispatch(sVar, (com.tencent.mm.modelbase.o) value, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4713;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiSyncChatroomMember", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f224051f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
