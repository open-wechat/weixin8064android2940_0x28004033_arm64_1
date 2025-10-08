package vz4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;
import com.tencent.mm.ui.tools.ShowImageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public boolean a(nx4.c cVar, i8 i8Var) {
        String strJ;
        rn0.q qVarU;
        boolean z16;
        if (i8Var == null) {
            return false;
        }
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        if (cVar == null) {
            return false;
        }
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        if (pz4.l.b(i8Var, activityG) || (strJ = i8Var.j()) == null || (qVarU = rn0.q.u(strJ)) == null) {
            return false;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        if (mVarG != null && !x8.K0(mVarG.field_appId)) {
            l5.d(cVar, qVarU, nt0.w1.s(), mVarG, i8Var.P0(), cVar.v());
        }
        if (x8.G0(qVarU.f347455n)) {
            long msgId = i8Var.getMsgId();
            String strV0 = i8Var.V0();
            String str2 = qVarU.f347459o;
            com.tencent.mm.pluginsdk.model.app.d dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(str2);
            if (dVarO0 == null || !dVarO0.y0()) {
                z16 = false;
            } else {
                i8 i8VarCh = sn0.g0.ch(strV0, msgId);
                if (i8VarCh.C2()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgTo", "openImg:: msg is clean, attachId %s, msgId: %d, msgSvrId: %d, imgPath: %s", str2, Long.valueOf(msgId), Long.valueOf(i8VarCh.P0()), i8VarCh.I0());
                    Intent intent = new Intent();
                    intent.setClassName(cVar.g(), "com.tencent.mm.ui.chatting.ResourcesExceedUI");
                    intent.putExtra("clean_view_type", 1);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo", "openImg", "(JLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar.W((Intent) arrayList.get(0));
                    ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo", "openImg", "(JLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    Intent intent2 = new Intent(cVar.g(), (Class<?>) ShowImageUI.class);
                    intent2.putExtra("key_image_path", dVarO0.field_fileFullPath);
                    intent2.putExtra("key_message_id", msgId);
                    intent2.putExtra("key_message_talker", strV0);
                    intent2.putExtra("key_favorite", true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent2);
                    Collections.reverse(arrayList2);
                    ie0.a.d(cVar, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo", "openImg", "(JLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    cVar.W((Intent) arrayList2.get(0));
                    ie0.a.f(cVar, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$ChattingItemAppMsgTo", "openImg", "(JLjava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/chatting/context/ChattingContext;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                z16 = true;
            }
            if (z16) {
                return true;
            }
        }
        dy4.a aVar = dy4.a.f217018a;
        Activity activityG2 = cVar.g();
        kotlin.jvm.internal.o.f(activityG2, "getContext(...)");
        aVar.e(activityG2, i8Var);
        return false;
    }
}
