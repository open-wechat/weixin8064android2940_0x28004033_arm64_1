package bw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.app.o5;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import nt0.b2;
import nt0.w6;
import vr.z1;
import wq4.ty4;

@cv4.b
/* loaded from: classes7.dex */
public final class d0 extends bv4.w implements m1 {

    /* renamed from: d */
    public final kotlinx.coroutines.x0 f18458d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f18459e;

    /* renamed from: f */
    public final kotlinx.coroutines.x0 f18460f;

    public d0() {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f18458d = kotlinx.coroutines.y0.a(kotlinx.coroutines.internal.b0.f293133a);
        this.f18459e = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c);
        this.f18460f = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293214a);
    }

    public static final void Ma(String str, String str2, int i16) {
        m2.j("MicroMsg.ChatBotRoutineService", "send chatbot command with cmdId:%d, username:%s", Integer.valueOf(i16), str);
        rg0.j1.d().g(new cw.e(str2, i16, (int) (System.currentTimeMillis() / 1000)));
    }

    public static final void Na(Runnable runnable, String str) {
        try {
            d3 d3VarQ = ((u1) bv4.n0.c(u1.class)).fa().q(str);
            if (d3VarQ == null || TextUtils.isEmpty(d3VarQ.f248426y1) || d3VarQ.J4()) {
                m2.j("MicroMsg.ChatBotRoutineService", "[+] chatbot contact was not found or needs to update, trigger get contact now.", null);
                ((w6) ((su0.p) ((z1) bv4.n0.c(z1.class))).aa()).b(str, 0, new b0(runnable));
            } else {
                m2.j("MicroMsg.ChatBotRoutineService", "[+] chatbot contact has already existed, skip get contact.", null);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChatBotRoutineService", th6, "[-] Failure.", new Object[0]);
        }
    }

    public static final com.tencent.mm.modelimage.e0 aa(d0 d0Var, String str, long j16) {
        d0Var.getClass();
        if (j16 == 0) {
            return null;
        }
        k8 k8VarKa = ((u1) bv4.n0.c(u1.class)).Ka();
        String strYa = k8VarKa.ya(str);
        Cursor cursorK = k8VarKa.f183579r.k(strYa, null, "msgSvrId=?", new String[]{"" + j16}, null, null, null, 2);
        boolean zMoveToFirst = cursorK.moveToFirst();
        cursorK.close();
        if (!zMoveToFirst) {
            return null;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return c2.ya().N2(str, j16);
    }

    public static final String da(d0 d0Var, i8 i8Var, com.tencent.mm.modelimage.e0 e0Var) {
        d0Var.getClass();
        if (!e0Var.k()) {
            return null;
        }
        String str = e0Var.f66880e;
        if (TextUtils.isEmpty(str)) {
            str = e0Var.f66881f;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return str2;
        }
        bv4.m mVarC = bv4.n0.c(p53.t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return p53.t0.X9((p53.t0) mVarC, i8Var, v55.t.f378974a.d(e0Var.l()), str2, "", "", false, false, 64, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object fa(bw.d0 r4, android.content.Context r5, int r6, android.content.DialogInterface.OnCancelListener r7, kotlin.coroutines.Continuation r8) {
        /*
            r4.getClass()
            boolean r0 = r8 instanceof bw.v
            if (r0 == 0) goto L16
            r0 = r8
            bw.v r0 = (bw.v) r0
            int r1 = r0.f18543f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f18543f = r1
            goto L1b
        L16:
            bw.v r0 = new bw.v
            r0.<init>(r4, r8)
        L1b:
            java.lang.Object r4 = r0.f18541d
            uh5.a r8 = uh5.a.f373049d
            int r1 = r0.f18543f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            bw.w r1 = new bw.w
            r3 = 0
            r1.<init>(r5, r6, r7, r3)
            r0.f18543f = r2
            java.lang.Object r4 = kotlinx.coroutines.l.g(r4, r1, r0)
            if (r4 != r8) goto L48
            goto L4f
        L48:
            java.lang.String r5 = "withContext(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r8 = r4
        L4f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.d0.fa(bw.d0, android.content.Context, int, android.content.DialogInterface$OnCancelListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object ga(bw.d0 r4, android.content.Context r5, int r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof bw.x
            if (r0 == 0) goto L16
            r0 = r7
            bw.x r0 = (bw.x) r0
            int r1 = r0.f18551f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f18551f = r1
            goto L1b
        L16:
            bw.x r0 = new bw.x
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r4 = r0.f18549d
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f18551f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L48
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            bw.y r1 = new bw.y
            r3 = 0
            r1.<init>(r5, r6, r3)
            r0.f18551f = r2
            java.lang.Object r4 = kotlinx.coroutines.l.g(r4, r1, r0)
            if (r4 != r7) goto L48
            goto L4f
        L48:
            java.lang.String r5 = "withContext(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r7 = r4
        L4f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.d0.ga(bw.d0, android.content.Context, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Ba(Context context, String url) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("forceHideShare", true);
        intent.putExtra("hide_option_menu", true);
        intent.putExtra("KRightBtn", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public l1 Ca(Context context, int i16, String chatbotUsername, boolean z16, j1 j1Var, Bundle bundle) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        if (!d3.G3(chatbotUsername)) {
            m2.e("MicroMsg.ChatBotRoutineService", "[-] username is not a chatbot", null);
            return l1.NOT_A_CHATBOT;
        }
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.putExtra("chat_from_scene", i16);
        intent.putExtra("Chat_User", chatbotUsername);
        intent.putExtra("Chat_Mode", 1);
        intent.putExtra("finish_direct", true);
        if (j1Var != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBinder("chatting_ui_callback_binder", new r(j1Var));
            intent.putExtras(bundle2);
        }
        if (z16) {
            intent.putExtra("KHalfScreenUIC", ((gx4.m) ((wm.o) bv4.n0.c(wm.o.class))).aa(5));
            intent.putExtra("kHalfScreenClearTop", false);
            ((kw.o) ((lw.e0) bv4.n0.c(lw.e0.class))).aa(context, chatbotUsername, intent);
        } else {
            Intent intent2 = new Intent();
            intent2.setClassName(context, "com.tencent.mm.ui.chatting.ChattingUI");
            intent2.putExtras(intent);
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/chatbot/ChatBotRoutineService", "openChatBotChatting", "(Landroid/content/Context;ILjava/lang/String;ZLcom/tencent/mm/feature/chatbot/IChatBotRoutine$OnChattingUICallback;Landroid/os/Bundle;)Lcom/tencent/mm/feature/chatbot/IChatBotRoutine$OpenChatBotResult;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/chatbot/ChatBotRoutineService", "openChatBotChatting", "(Landroid/content/Context;ILjava/lang/String;ZLcom/tencent/mm/feature/chatbot/IChatBotRoutine$OnChattingUICallback;Landroid/os/Bundle;)Lcom/tencent/mm/feature/chatbot/IChatBotRoutine$OpenChatBotResult;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return l1.OK;
    }

    public void Fa(Context context, String chatbotUsername, int i16, String enterSessionId, i1 i1Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        kotlin.jvm.internal.o.g(enterSessionId, "enterSessionId");
        if (!kotlin.jvm.internal.o.b("wxid_wi_1d142z0zdj03", chatbotUsername)) {
            m2.j("MicroMsg.ChatBotRoutineService", "[+] Not YuanBao user, skip YuanBao agreement dialog.", null);
            if (i1Var != null) {
                i1Var.onResult(Boolean.TRUE);
            }
        }
        String strQ = b2.q();
        boolean z16 = true;
        if (!wk5.i0.n("CN", strQ, true) && !wk5.i0.n("HK", strQ, true)) {
            m2.j("MicroMsg.ChatBotRoutineService", "[+] user reg country or region is " + strQ + ", so skip agreement dialog.", null);
            if (i1Var != null) {
                i1Var.onResult(Boolean.TRUE);
                return;
            }
            return;
        }
        g gVar = (g) ((f1) bv4.n0.c(f1.class));
        List listAa = gVar.aa(chatbotUsername);
        if (listAa.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = listAa.iterator();
            while (it.hasNext()) {
                if (((IChatBotAgreement$AgreementInfo) it.next()).f62173i) {
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            kotlinx.coroutines.l.d(this.f18458d, null, null, new t(context, listAa, chatbotUsername, i16, enterSessionId, this, i1Var, gVar, null), 3, null);
            return;
        }
        m2.j("MicroMsg.ChatBotRoutineService", "[+] privacy tos was agreed before, skip showing dialog.", null);
        if (i1Var != null) {
            i1Var.onResult(Boolean.TRUE);
        }
    }

    public h1 Ia(Context context, String chatbotUsername, long j16, String coverImgPath) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        kotlin.jvm.internal.o.g(coverImgPath, "coverImgPath");
        if (TextUtils.isEmpty(coverImgPath)) {
            return h1.IMG_MSG_LOST;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wxb8f2d39684e3fe62";
        String strA = com.tencent.mm.sdk.platformtools.z.f182636u.a("FEATURE_ID");
        if (wk5.i0.n("FLAVOR_CHATBOT", strA, true)) {
            m2.j("MicroMsg.ChatBotRoutineService", "[+] featureId:" + strA + ", open cover wxa preview version.", null);
            w0Var.f275954c = 2;
        } else {
            m2.j("MicroMsg.ChatBotRoutineService", "[+] featureId:" + strA + ", open cover wxa release version.", null);
            w0Var.f275954c = 0;
        }
        if (y1.g(coverImgPath)) {
            coverImgPath = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).da(coverImgPath, 10);
        }
        w0Var.f275960f = "pages/customEdit/index.html?channel=202598&filePath=" + eo.r0.b(coverImgPath, rv.f32703b) + "&msgid=" + ((Object) oh5.x.a(j16));
        w0Var.f275967k = 1343;
        w0Var.f275977u = chatbotUsername;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
        return h1.OK;
    }

    public final void Ka(String str, ty4 ty4Var) {
        if (o5.MATCH_MM.matches(a3.f181960a)) {
            Ma(str, str, ty4Var.f411155d);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, c4.f.a(new oh5.l("chatbotUsername", str), new oh5.l("cmd", Integer.valueOf(ty4Var.f411155d))), u.class, null);
        }
    }

    public void ma(String chatbotUsername) {
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        m2.j("MicroMsg.ChatBotRoutineService", "[+] clearChatBotHistory: ".concat(chatbotUsername), null);
        Ka(chatbotUsername, ty4.E_CMD_CLEAR_MSG);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("MicroMsg.ChatBotRoutineService", "on ChatBot Routine service init", null);
        ((rd5.t0) rd5.t0.f344539d).j(new q(this), 15000L);
    }

    public Set sa() {
        List listK;
        dw.a aVarO0 = dw.a.O0();
        aVarO0.getClass();
        HashSet hashSet = new HashSet();
        try {
            listK = gl.u1.f252766p.h(gl.u1.f252767q).a().k(aVarO0.f216536d, gl.u1.class);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ChatBotConfigStorage", th6, "getAllChatbots maybe timeout", new Object[0]);
            listK = null;
        }
        if (listK == null) {
            m2.e("MicroMsg.ChatBotConfigStorage", "[-] fail to getAllChatbots from db.", null);
        } else {
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                String str = (String) ((gl.u1) it.next()).y0().get(gl.u1.f252767q.f300442a);
                if (!TextUtils.isEmpty(str)) {
                    m2.j("MicroMsg.ChatBotConfigStorage", "[+] get getAllChatbots from db, value: %s", str);
                    hashSet.add(str);
                }
            }
        }
        return hashSet;
    }

    public void ya(Context context, int i16, String chatbotUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        ty4 ty4Var = ty4.E_CMD_ENTER_FROMSEARCH;
        ty4 ty4Var2 = ty4.E_CMD_UNKNOWN;
        if (i16 != 5) {
            if (i16 == 10) {
                ty4Var = ty4.E_CMD_ENTER_FROM_QRSCAN;
            } else if (i16 != 12) {
                switch (i16) {
                    case 14:
                        ty4Var = ty4.E_CMD_ENTER_FROMCARD;
                        break;
                    case 15:
                    case 16:
                        break;
                    default:
                        ty4Var = ty4Var2;
                        break;
                }
            } else {
                ty4Var = ty4.E_CMD_ENTER_FROMHB;
            }
        }
        if (ty4Var != ty4Var2) {
            Ka(chatbotUsername, ty4Var);
            return;
        }
        m2.s("MicroMsg.ChatBotRoutineService", "[!] unexpected scene: " + i16 + ", cmd: " + ty4Var + ", skip notifying.", null);
    }
}
