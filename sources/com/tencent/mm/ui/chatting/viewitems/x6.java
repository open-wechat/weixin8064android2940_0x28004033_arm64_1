package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.nm2;

/* loaded from: classes7.dex */
public abstract class x6 {
    static {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        fVar.a();
    }

    public static nm2 a(rn0.q qVar) {
        pp2.f fVar = (pp2.f) qVar.x(pp2.f.class);
        if (fVar != null) {
            return fVar.f329444b;
        }
        return null;
    }

    public static void b(Context context, com.tencent.mm.storage.i8 i8Var, nm2 nm2Var) throws JSONException {
        Intent intent = new Intent();
        intent.putExtra("TITLE_WORDING", nm2Var.getString(1));
        intent.putExtra("AUTO_REFRESH", true);
        try {
            intent.putExtra("FINDER_SHARE_ALBUM", nm2Var.toByteArray());
        } catch (IOException unused) {
        }
        intent.putExtra("GET_REL_SCENE", 14);
        intent.putExtra("STREAM_CARD_BUFFER", nm2Var.getByteString(5).g());
        intent.putExtra("COMMENT_SCENE", 51);
        intent.putExtra("CARD_ID", pw3.x0.E0(nm2Var.getString(0)));
        intent.putExtra("SHARED_USERNAME", i8Var.V0());
        intent.putExtra("FROM_SHARE_SCENE", com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 2 : 1);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("FinderRouterApi", "[enterRelatedTimelineUI] ".concat(context.getClass().getName()), null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ma(context, intent);
    }

    public static void c(Activity activity, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null) {
            Intent intent = new Intent(activity, (Class<?>) MsgRetransmitUI.class);
            intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_MsgTalker", i8Var.V0());
            intent.putExtra("Retr_Msg_Type", 22);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_Msg_content", rn0.q.t(qVarU, null, null));
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("scene_from", 17);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderAlbum", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderAlbum", "retransmit", "(Landroid/app/Activity;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
