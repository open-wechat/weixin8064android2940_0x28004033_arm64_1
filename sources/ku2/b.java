package ku2;

import bu2.i;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import eu2.g;
import rg0.j1;

/* loaded from: classes4.dex */
public class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public du2.e f294147d;

    /* renamed from: e, reason: collision with root package name */
    public g f294148e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f294149f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f294150g = false;

    public b(i iVar, du2.e eVar) {
        this.f294147d = eVar;
    }

    public final synchronized void a(String str, String str2) {
        boolean z16 = this.f294150g;
        if (!z16 && this.f294149f) {
            this.f294150g = true;
            this.f294148e = new g(str, str2, hashCode());
            j1.d().g(this.f294148e);
            return;
        }
        m2.j("GameChatRoom.GetChatRoomRealtimeInfoKeepAliveService", "mIsRunning\uff1a%b, mIsAlive: %b", Boolean.valueOf(z16), Boolean.valueOf(this.f294149f));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r5, int r6, java.lang.String r7, com.tencent.mm.modelbase.n1 r8) {
        /*
            r4 = this;
            int r0 = r8.getType()
            r1 = 4316(0x10dc, float:6.048E-42)
            if (r0 != r1) goto L78
            eu2.g r8 = (eu2.g) r8
            int r0 = r8.f224009f
            int r1 = r4.hashCode()
            java.lang.String r2 = "GameChatRoom.GetChatRoomRealtimeInfoKeepAliveService"
            if (r0 == r1) goto L1b
            r5 = 0
            java.lang.String r6 = "instanceId is diff"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r5)
            return
        L1b:
            com.tencent.mm.modelbase.o r8 = r8.f224008e
            com.tencent.mm.modelbase.m r0 = r8.f66620a
            com.tencent.mm.protobuf.f r0 = r0.f66594a
            com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoRequest r0 = (com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoRequest) r0
            com.tencent.mm.modelbase.n r8 = r8.f66621b
            com.tencent.mm.protobuf.f r8 = r8.f66604a
            com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoResponse r8 = (com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoResponse) r8
            if (r5 != 0) goto L4e
            if (r6 != 0) goto L4e
            if (r8 == 0) goto L4e
            java.lang.String r1 = r0.version
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L37
            java.lang.String r1 = ""
        L37:
            java.lang.String r3 = r8.next_version
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4e
            java.lang.String r1 = r8.next_version
            r0.version = r1
            du2.e r1 = r4.f294147d
            if (r1 == 0) goto L4c
            bu2.i r3 = bu2.i.KEEP_ALIVE_TYPE_GET_CHATROOM_REALTIME_INFO
            r1.s3(r3, r8)
        L4c:
            r8 = 0
            goto L4f
        L4e:
            r8 = 1
        L4f:
            java.lang.String r1 = r0.chatroom_name
            java.lang.String r3 = r0.version
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r3, r5, r6, r7}
            java.lang.String r6 = "taskCallback, chatroom:%s, newVersion:%s, errType = %d, errCode = %d, errMsg = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r5)
            rd5.u0 r5 = rd5.t0.f344539d
            ku2.a r6 = new ku2.a
            r6.<init>(r4, r0)
            if (r8 == 0) goto L71
            r7 = 2000(0x7d0, double:9.88E-321)
            goto L73
        L71:
            r7 = 0
        L73:
            rd5.t0 r5 = (rd5.t0) r5
            r5.j(r6, r7)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ku2.b.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
