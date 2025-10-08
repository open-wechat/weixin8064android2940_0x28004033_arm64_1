package lu2;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.RoleIcon;
import com.tencent.mm.plugin.game.autogen.chatroom.UserRole;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ UserRole f300702d;

    /* renamed from: e */
    public final /* synthetic */ w0 f300703e;

    public v0(w0 w0Var, UserRole userRole) {
        this.f300703e = w0Var;
        this.f300702d = userRole;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        RoleIcon roleIcon;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$6$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        UserRole userRole = this.f300702d;
        if (userRole != null && (roleIcon = userRole.role_icon) != null) {
            w0 w0Var = this.f300703e;
            bu2.y.h(w0Var.f300705e.f300735a.f300710g, roleIcon.jump_info);
            if (w0Var.f300705e.f300735a.f300713m != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("role", userRole.role);
                } catch (JSONException unused) {
                }
                com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                x xVar = w0Var.f300705e.f300735a;
                long j16 = xVar.f300712i;
                long j17 = xVar.f300711h;
                ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                fVar.h(21L, 2L, j16, j17, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X, jSONObject.toString());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$6$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
