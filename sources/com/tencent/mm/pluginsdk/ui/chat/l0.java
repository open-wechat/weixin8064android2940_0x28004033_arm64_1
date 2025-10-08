package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.NotifyChatRoomStatusChangeEvent;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotifyChatRoomStatusChangeEvent f180082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f180083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter.AnonymousClass108 f180084f;

    public l0(ChatFooter.AnonymousClass108 anonymousClass108, NotifyChatRoomStatusChangeEvent notifyChatRoomStatusChangeEvent, com.tencent.mm.storage.d3 d3Var) {
        this.f180084f = anonymousClass108;
        this.f180082d = notifyChatRoomStatusChangeEvent;
        this.f180083e = d3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        String str = this.f180082d.f51884g.f213288a;
        ChatFooter.AnonymousClass108 anonymousClass108 = this.f180084f;
        if (com.tencent.mm.sdk.platformtools.x8.D0(str, ChatFooter.this.D2.c())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "try to refresh footer.", null);
            j4 j4Var = ChatFooter.this.D2;
            if (j4Var != null) {
                ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) j4Var.a().f315255c.a(hx4.k0.class))).j0(this.f180083e);
            }
            d55.g gVar = ChatFooter.this.f179719m;
            if (gVar != null) {
                gVar.setText("");
            }
        }
    }
}
