package com.tencent.mm.ui.tipsbar;

import bv4.n0;
import java.lang.ref.WeakReference;
import lq1.v;
import ph5.b1;
import ph5.c1;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatTipsBarGroup f196735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.p f196736e;

    public r(ChatTipsBarGroup chatTipsBarGroup, nx4.p pVar) {
        this.f196735d = chatTipsBarGroup;
        this.f196736e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nx4.p talkerInfo = this.f196736e;
        kotlin.jvm.internal.o.f(talkerInfo, "$talkerInfo");
        int i16 = ChatTipsBarGroup.f196689v;
        ChatTipsBarGroup chatTipsBarGroup = this.f196735d;
        chatTipsBarGroup.getClass();
        ((kq1.a) ((v) n0.c(v.class))).pe(chatTipsBarGroup, "group_msg_set_top_list");
        WeakReference weakReference = chatTipsBarGroup.chattingContextRef;
        if (weakReference != null && ((nx4.c) weakReference.get()) != null) {
            ((kq1.a) ((v) n0.c(v.class))).Xd(chatTipsBarGroup, c1.l(b1.d(new oh5.l("group_bar_list_length", Integer.valueOf(chatTipsBarGroup.dataList.size()))), s.a(talkerInfo)));
        }
        if (chatTipsBarGroup.f196699p.f196710a == c.f196707d) {
            chatTipsBarGroup.setListViewPaddingTop(chatTipsBarGroup.f196690d.getHeight());
        }
    }
}
