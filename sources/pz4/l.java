package pz4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.chatting.viewitems.pi;
import com.tencent.mm.ui.chatting.viewitems.ri;
import com.tencent.mm.ui.container.MMCommonActivity;
import f74.k8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import p53.r1;
import pa0.m4;
import qb2.nc;
import rg0.j1;
import v52.f1;
import vj.i9;
import vj.k9;
import vj.o6;
import wq4.jp1;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f331996a = new l();

    public static final void a(String str, nx4.c context, i8 msgInfo, qn4.c commonMsg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(commonMsg, "commonMsg");
        ((rd5.t0) rd5.t0.f344539d).g(new j(str, context, msgInfo, commonMsg));
    }

    public static final boolean b(i8 i8Var, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (i8Var == null || !r1.a(i8Var)) {
            return false;
        }
        m2.j("MicroMsg.ChattingItemHelperKt", "unread media expired", null);
        Intent intent = new Intent(context, (Class<?>) MMCommonActivity.class);
        d05.j0.a(intent, fn.d.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "checkUnreadMediaExpired", "(Lcom/tencent/mm/storage/MsgInfo;Landroid/content/Context;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "checkUnreadMediaExpired", "(Lcom/tencent/mm/storage/MsgInfo;Landroid/content/Context;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public static final String c(String str) {
        String strFa;
        if (str != null) {
            bv4.m mVarC = bv4.n0.c(o6.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            return ((f74.a) ((o6) mVarC)).sa(0, null, str, null, null);
        }
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        if (i9VarMa == null || (strFa = ((k8) i9VarMa).Fa(0)) == null) {
            return null;
        }
        return strFa;
    }

    public static final void d(nx4.c ui6, i8 i8Var) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        if (i8Var == null) {
            return;
        }
        rs.f fVar = new rs.f();
        fVar.z(i8Var.getMsgId());
        fVar.B(Long.valueOf(i8Var.P0()));
        String strV0 = i8Var.V0();
        boolean z16 = x8.f182599a;
        if (strV0 == null) {
            strV0 = "";
        }
        fVar.C(strV0);
        String strY1 = i8Var.Y1();
        if (strY1 == null) {
            strY1 = i8Var.G0();
        }
        fVar.A(strY1 != null ? strY1 : "");
        fVar.y(0);
        Intent intent = new Intent(ui6.g(), (Class<?>) RecordDetailUI.class);
        intent.putExtra("params", fVar.toJson().toString());
        Activity activityG = ui6.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "handleRecordClickNew", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "handleRecordClickNew", "(Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void e(View v16, dn4.m finderObject, String msgContent) {
        zd2.x0 x0Var;
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        long jY = ah0.v.Y(finderObject.E());
        long jY2 = ah0.v.Y(finderObject.C());
        ((f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).getClass();
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean z16 = false;
        if (activity != null && !activity.isFinishing() && (x0Var = (zd2.x0) ncVar.i(zd2.x0.class)) != null && (jp1Var = x0Var.f444317q) != null && jp1Var.getLong(0) == jY2) {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.ChattingItemHelperKt", "isLiveActivityExist, liveId:".concat(ah0.v.t(jY2)), null);
            return;
        }
        kotlinx.coroutines.x0 x0VarB = y0.b();
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new k(finderObject, jY, v16, jY2, msgContent, null), 2, null);
    }

    public final void f(Context context, String str, String str2, String str3) {
        if (kotlin.jvm.internal.o.b(str, "-1")) {
            m2.e("MicroMsg.ChattingItemHelperKt", "showEmoji fail cause md5 is no valid", null);
            return;
        }
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(str);
        if (emojiInfoX1 == null) {
            m2.e("MicroMsg.ChattingItemHelperKt", "showEmoji fail cause md5 is no valid", null);
            return;
        }
        if (str == null) {
            str = "";
        }
        vj.u uVar = new vj.u(str, emojiInfoX1);
        if (str2 != null) {
            uVar.f383005f = str2;
        } else {
            String str4 = emojiInfoX1.field_app_id;
            if (str4 == null) {
                str4 = "";
            }
            uVar.f383005f = str4;
        }
        if (str3 == null) {
            str3 = "";
        }
        uVar.f383006g = str3;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            m2.e("MicroMsg.ChattingItemHelperKt", "emoticon liteapp service not found", null);
        } else {
            ((t3) p6Var).aa(context, uVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.content.Context r20, ku0.c r21, ju0.r r22) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pz4.l.g(android.content.Context, ku0.c, ju0.r):void");
    }

    public final void h(Context context, ku0.c viewHolder, ju0.s sVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        if (sVar == null) {
            return;
        }
        String str = sVar.f284264c;
        List list = pi.f192083a;
        if (x8.K0(str)) {
            return;
        }
        if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).o(sVar.f284262a) && sVar.f284263b >= 0) {
            View view = viewHolder.f294052a;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "tryFillSourceForBiz", "(Landroid/content/Context;Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;Lcom/tencent/mm/modelchatting/UrlViewSourceParamsBiz;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/utils/ChattingItemHelperKt", "tryFillSourceForBiz", "(Landroid/content/Context;Lcom/tencent/mm/modelchatting/basiswidget/SourceViewHolder;Lcom/tencent/mm/modelchatting/UrlViewSourceParamsBiz;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ri.f192305a.a(context, sVar.f284264c, viewHolder.f294053b, viewHolder.f294054c);
        }
    }
}
