package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.View;

/* loaded from: classes7.dex */
public final class k5 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ q5 f61333e;

    /* renamed from: f */
    public final /* synthetic */ Context f61334f;

    /* renamed from: g */
    public final /* synthetic */ String f61335g;

    /* renamed from: h */
    public final /* synthetic */ im.c f61336h;

    /* renamed from: i */
    public final /* synthetic */ im.b f61337i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(q5 q5Var, Context context, String str, im.c cVar, im.b bVar) {
        super(1, null);
        this.f61333e = q5Var;
        this.f61334f = context;
        this.f61335g = str;
        this.f61336h = cVar;
        this.f61337i = bVar;
    }

    @Override // p53.a
    public void a(View view) {
        q5 q5Var = this.f61333e;
        Context context = this.f61334f;
        kotlin.jvm.internal.o.f(context, "$context");
        String str = this.f61335g;
        im.c cVar = this.f61336h;
        String userName = cVar.f270834d;
        kotlin.jvm.internal.o.f(userName, "userName");
        String str2 = cVar.f270835e;
        String ticket = ((im.a) this.f61337i.f270833f.get(0)).f270828e;
        kotlin.jvm.internal.o.f(ticket, "ticket");
        q5.h(q5Var, context, str, userName, str2, null, true, ticket);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("base_chatroom_invite_manage_viewinvitee", view, ph5.b1.d(new oh5.l("Invitee_username", cVar.f270834d)), 25772);
    }
}
