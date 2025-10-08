package lu2;

import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.luggage.m1;

/* loaded from: classes9.dex */
public class m0 implements m1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JumpInfo f300679a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f300680b;

    public m0(x xVar, JumpInfo jumpInfo) {
        this.f300680b = xVar;
        this.f300679a = jumpInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086 A[Catch: JSONException -> 0x008c, TRY_LEAVE, TryCatch #2 {JSONException -> 0x008c, blocks: (B:5:0x0021, B:7:0x004e, B:8:0x0053, B:12:0x005c, B:14:0x0062, B:16:0x0069, B:18:0x0086), top: B:31:0x0021 }] */
    @Override // com.tencent.mm.plugin.game.luggage.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r6, boolean r7) throws org.json.JSONException {
        /*
            r5 = this;
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r5.f300679a
            java.lang.String r1 = "username="
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r2, r7}
            java.lang.String r2 = "GameChatRoom.GameChatItemVH"
            java.lang.String r3 = "checkPreload,  hasPreload:[%b], result[%b]"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r7)
            lu2.x r7 = r5.f300680b
            if (r6 == 0) goto La8
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r3 = "user_name"
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack r4 = r7.f300713m     // Catch: org.json.JSONException -> L8c
            java.lang.String r4 = r4.from_username     // Catch: org.json.JSONException -> L8c
            r6.put(r3, r4)     // Catch: org.json.JSONException -> L8c
            java.lang.String r3 = r0.jump_url     // Catch: org.json.JSONException -> L8c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L8c
            r4.<init>(r1)     // Catch: org.json.JSONException -> L8c
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack r1 = r7.f300713m     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = r1.from_username     // Catch: org.json.JSONException -> L8c
            r4.append(r1)     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = r4.toString()     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = bu2.y.b(r3, r1)     // Catch: org.json.JSONException -> L8c
            r0.jump_url = r1     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = "user_data"
            du2.h r3 = r7.M     // Catch: org.json.JSONException -> L8c
            hu2.e r3 = (hu2.e) r3     // Catch: org.json.JSONException -> L8c
            byte[] r4 = r3.field_rawPbData     // Catch: org.json.JSONException -> L8c
            if (r4 == 0) goto L59
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData r4 = new com.tencent.mm.plugin.game.autogen.chatroom.ChatroomUserData     // Catch: java.io.IOException -> L59 org.json.JSONException -> L8c
            r4.<init>()     // Catch: java.io.IOException -> L59 org.json.JSONException -> L8c
            byte[] r3 = r3.field_rawPbData     // Catch: java.io.IOException -> L5a org.json.JSONException -> L8c
            r4.parseFrom(r3)     // Catch: java.io.IOException -> L5a org.json.JSONException -> L8c
            goto L5a
        L59:
            r4 = 0
        L5a:
            if (r4 == 0) goto L67
            org.json.JSONObject r3 = ah0.b0.g(r4)     // Catch: org.json.JSONException -> L8c
            if (r3 == 0) goto L67
            java.lang.String r3 = r3.toString()     // Catch: org.json.JSONException -> L8c
            goto L69
        L67:
            java.lang.String r3 = ""
        L69:
            r6.put(r1, r3)     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = "raw_url"
            du2.h r3 = r7.M     // Catch: org.json.JSONException -> L8c
            hu2.e r3 = (hu2.e) r3     // Catch: org.json.JSONException -> L8c
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r3 = r3.field_jumpInfo     // Catch: org.json.JSONException -> L8c
            java.lang.String r3 = r3.jump_url     // Catch: org.json.JSONException -> L8c
            r6.put(r1, r3)     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = "source_id"
            r3 = 1304(0x518, double:6.443E-321)
            r6.put(r1, r3)     // Catch: org.json.JSONException -> L8c
            java.lang.String r1 = r7.V     // Catch: org.json.JSONException -> L8c
            if (r1 == 0) goto L8c
            java.lang.String r3 = "premade_info"
            r6.put(r3, r1)     // Catch: org.json.JSONException -> L8c
        L8c:
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = eo.r0.a(r6)
            android.content.Context r7 = r7.f300710g
            r1 = 12
            bu2.y.i(r7, r0, r1, r6)
            java.lang.String r6 = r0.jump_url
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "use preload personal profile url: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r6)
            goto Lcc
        La8:
            android.content.Context r6 = r7.f300710g
            du2.h r0 = r7.M
            hu2.e r0 = (hu2.e) r0
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r0 = r0.field_jumpInfo
            bu2.y.h(r6, r0)
            du2.h r6 = r7.M
            r7 = r6
            hu2.e r7 = (hu2.e) r7
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r7 = r7.field_jumpInfo
            if (r7 == 0) goto Lcc
            hu2.e r6 = (hu2.e) r6
            com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo r6 = r6.field_jumpInfo
            java.lang.String r6 = r6.jump_url
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "user userdata url: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r6)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lu2.m0.a(boolean, boolean):void");
    }
}
