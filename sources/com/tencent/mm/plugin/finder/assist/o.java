package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f96940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f96941e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96942f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96943g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f96944h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f96945i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f96946m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f96947n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f96948o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f96949p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, j0 j0Var, int i16, int i17, String str, String str2, Intent intent, String str3, boolean z16, int i18) {
        super(0);
        this.f96940d = context;
        this.f96941e = j0Var;
        this.f96942f = i16;
        this.f96943g = i17;
        this.f96944h = str;
        this.f96945i = str2;
        this.f96946m = intent;
        this.f96947n = str3;
        this.f96948o = z16;
        this.f96949p = i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws org.json.JSONException {
        /*
            r13 = this;
            com.tencent.mm.plugin.finder.viewmodel.component.fz r0 = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1
            android.content.Context r1 = r13.f96940d
            com.tencent.mm.plugin.finder.viewmodel.component.jz r2 = r0.f(r1)
            r3 = 0
            if (r2 == 0) goto L11
            wq4.al2 r2 = r2.J3()
            r5 = r2
            goto L12
        L11:
            r5 = r3
        L12:
            com.tencent.mm.plugin.finder.assist.j0 r2 = r13.f96941e
            int r4 = r13.f96942f
            int r6 = r13.f96943g
            java.lang.String r7 = r13.f96944h
            boolean r2 = com.tencent.mm.plugin.finder.assist.j0.aa(r2, r1, r4, r6, r7)
            int r4 = r13.f96949p
            r6 = 2
            if (r2 != 0) goto La2
            java.lang.String r2 = r13.f96945i
            int r7 = r2.length()
            r8 = 1
            if (r7 <= 0) goto L2e
            r7 = r8
            goto L2f
        L2e:
            r7 = 0
        L2f:
            if (r7 == 0) goto La2
            android.content.Intent r7 = r13.f96946m
            if (r7 != 0) goto L3a
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
        L3a:
            k12.b r9 = k12.b.f285577e
            q12.e r9 = r9.u1()
            r10 = 4
            int r9 = r9.getInteger(r10)
            if (r9 == r8) goto L61
            if (r9 == r6) goto L59
            r10 = 3
            if (r9 == r10) goto L54
            java.lang.String r9 = nt0.w1.s()
            kotlin.jvm.internal.o.d(r9)
            goto L68
        L54:
            java.lang.String r9 = np2.c.e(r1)
            goto L68
        L59:
            java.lang.String r9 = nt0.w1.l()
            kotlin.jvm.internal.o.d(r9)
            goto L68
        L61:
            java.lang.String r9 = nt0.w1.s()
            kotlin.jvm.internal.o.d(r9)
        L68:
            java.lang.String r10 = "Chat_Self"
            r7.putExtra(r10, r9)
            java.lang.String r9 = "Chat_User"
            r7.putExtra(r9, r2)
            java.lang.String r2 = "finish_direct"
            r7.putExtra(r2, r8)
            java.lang.String r2 = "key_finder_need_choose_id"
            r7.putExtra(r2, r8)
            java.lang.String r2 = "key_finder_talker_user_name"
            java.lang.String r8 = r13.f96947n
            r7.putExtra(r2, r8)
            java.lang.String r2 = "key_finder_disable_sendmsg_need_follow"
            boolean r8 = r13.f96948o
            r7.putExtra(r2, r8)
            r0.c(r1, r7)
            java.lang.String r0 = ".ui.chatting.ChattingUI"
            oq4.l.u(r1, r0, r7, r3)
            if (r4 != r6) goto Lb1
            fk2.k r4 = fk2.p.f230540g
            r6 = 3
            r8 = 1
            r10 = 0
            r11 = 8
            r12 = 0
            fk2.k.a(r4, r5, r6, r8, r10, r11, r12)
            goto Lb1
        La2:
            if (r4 != r6) goto Lb1
            fk2.k r4 = fk2.p.f230540g
            r6 = 3
            r8 = 2
            r10 = 0
            r11 = 8
            r12 = 0
            fk2.k.a(r4, r5, r6, r8, r10, r11, r12)
        Lb1:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.o.invoke():java.lang.Object");
    }
}
