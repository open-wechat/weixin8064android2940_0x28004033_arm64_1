package com.tencent.mm.ui.chatting;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes7.dex */
public class r7 implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a */
    public final nx4.c f190091a;

    /* renamed from: b */
    public final com.tencent.mm.storage.d3 f190092b;

    /* renamed from: c */
    public final String f190093c;

    /* renamed from: d */
    public int f190094d;

    public r7(nx4.c cVar, com.tencent.mm.storage.d3 d3Var, String str) {
        this.f190091a = cVar;
        this.f190092b = d3Var;
        this.f190093c = str;
        com.tencent.mm.storage.d3.E3(str);
        com.tencent.mm.storage.d3.j4(str);
        com.tencent.mm.storage.d3.w4(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        nx4.c cVar = this.f190091a;
        ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
        if (z16) {
            this.f190094d = chatFooter.getCurrentScrollHeight();
            chatFooter.I0(vj.y9.a(cVar.g()) + i16, true, 0, 0);
            chatFooter.Y1 = false;
            chatFooter.setIgnoreScroll(Boolean.TRUE);
            return;
        }
        int i17 = this.f190094d;
        if (i17 > 0) {
            chatFooter.I0(i17, true, 0, 0);
        } else {
            chatFooter.I0(vj.y9.a(cVar.g()) + i16, true, 0, 0);
        }
        chatFooter.Y1 = true;
        chatFooter.setIgnoreScroll(Boolean.FALSE);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        boolean zF = nt0.n8.b().F();
        nx4.c cVar = this.f190091a;
        if (!zF) {
            tw4.u7.k(cVar.g(), cVar.f315264l.getContentView());
            return;
        }
        if (iEmojiInfo == null) {
            return;
        }
        com.tencent.mm.storage.d3 d3Var = this.f190092b;
        if (!(d3Var.h1().equals("medianote") && (nt0.w1.q() & 16384) == 0)) {
            ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
            com.tencent.mm.pluginsdk.ui.tools.p0.a();
            ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
            wn4.b quoteSendExtCommonInfo = chatFooter != null ? chatFooter.getQuoteSendExtCommonInfo() : null;
            uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
            String strH1 = this.f190093c;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strH1)) {
                strH1 = d3Var.h1();
            }
            ((cu1.h) aVarAa).Z(strH1, (EmojiInfo) iEmojiInfo, null, quoteSendExtCommonInfo);
            if (quoteSendExtCommonInfo != null) {
                zc1.k0.b(new Runnable() { // from class: com.tencent.mm.ui.chatting.r7$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) this.f190095d.f190091a.f315255c.a(hx4.k0.class))).f187816e.T0(false, true);
                    }
                });
            }
            cVar.H(true);
            return;
        }
        iEmojiInfo.a1(0);
        iEmojiInfo.w1(3);
        ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ya(iEmojiInfo);
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.setType(47);
        i8Var.G1("medianote");
        i8Var.p1(1);
        if (iEmojiInfo.k()) {
            i8Var.g1(com.tencent.mm.storage.c4.e(nt0.w1.s(), 0L, false, iEmojiInfo.getMd5(), false, ""));
        }
        if (!sn0.g0.U0.e()) {
            i8Var.m1(iEmojiInfo.getMd5());
        }
        i8Var.h1(nt0.g9.o(i8Var.V0()));
        i8Var.C1(2);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).Ka(i8Var);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public void d(IEmojiInfo iEmojiInfo) throws Throwable {
        InputStream inputStreamF;
        if (!nt0.n8.b().F()) {
            nx4.c cVar = this.f190091a;
            tw4.u7.k(cVar.g(), cVar.f315264l.getContentView());
            return;
        }
        if (iEmojiInfo == null) {
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        String str = nt0.n8.b().e() + iEmojiInfo.getMd5();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        ?? r46 = "_thumb";
        sb6.append("_thumb");
        if (com.tencent.mm.vfs.w6.k(sb6.toString())) {
            wXMediaMessage.thumbData = com.tencent.mm.vfs.w6.O(str + "_thumb", 0, (int) com.tencent.mm.vfs.w6.l(str + "_thumb"));
        } else {
            Closeable closeable = null;
            try {
                try {
                    inputStreamF = com.tencent.mm.vfs.w6.F(str);
                } catch (Exception e16) {
                    e = e16;
                    inputStreamF = null;
                } catch (Throwable th6) {
                    th = th6;
                    com.tencent.mm.sdk.platformtools.x8.v1(closeable);
                    throw th;
                }
                try {
                    wXMediaMessage.setThumbImage(com.tencent.mm.sdk.platformtools.j.c(inputStreamF, 1.0f));
                    r46 = inputStreamF;
                } catch (Exception e17) {
                    e = e17;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingSmileyPanelImpl", e, "", new Object[0]);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingSmileyPanelImpl", "sendAppMsgEmoji Fail cause there is no thumb", null);
                    r46 = inputStreamF;
                    com.tencent.mm.sdk.platformtools.x8.v1(r46);
                    wXMediaMessage.mediaObject = new WXEmojiObject(str);
                    com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, iEmojiInfo.Y(), null, this.f190093c, 1, iEmojiInfo.getMd5());
                }
                com.tencent.mm.sdk.platformtools.x8.v1(r46);
            } catch (Throwable th7) {
                th = th7;
                closeable = r46;
                com.tencent.mm.sdk.platformtools.x8.v1(closeable);
                throw th;
            }
        }
        wXMediaMessage.mediaObject = new WXEmojiObject(str);
        com.tencent.mm.pluginsdk.model.app.t0.D(wXMediaMessage, iEmojiInfo.Y(), null, this.f190093c, 1, iEmojiInfo.getMd5());
    }
}
