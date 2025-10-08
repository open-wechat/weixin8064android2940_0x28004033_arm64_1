package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f96886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96888f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f96889g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f96890h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f96891i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ al2 f96892m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f96893n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f96894o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j0 j0Var, Context context, int i16, int i17, String str, String str2, al2 al2Var, int i18, boolean z16) {
        super(0);
        this.f96886d = j0Var;
        this.f96887e = context;
        this.f96888f = i16;
        this.f96889g = i17;
        this.f96890h = str;
        this.f96891i = str2;
        this.f96892m = al2Var;
        this.f96893n = i18;
        this.f96894o = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws org.json.JSONException {
        /*
            r13 = this;
            int r0 = r13.f96888f
            com.tencent.mm.plugin.finder.assist.j0 r1 = r13.f96886d
            android.content.Context r2 = r13.f96887e
            int r3 = r13.f96889g
            java.lang.String r4 = r13.f96890h
            boolean r0 = com.tencent.mm.plugin.finder.assist.j0.aa(r1, r2, r0, r3, r4)
            if (r0 != 0) goto L69
            java.lang.String r0 = r13.f96891i
            int r1 = r0.length()
            r3 = 1
            if (r1 <= 0) goto L1b
            r1 = r3
            goto L1c
        L1b:
            r1 = 0
        L1c:
            if (r1 == 0) goto L69
            fk2.k r4 = fk2.p.f230540g
            wq4.al2 r5 = r13.f96892m
            r6 = 4
            r8 = 1
            r10 = 0
            r11 = 8
            r12 = 0
            fk2.k.a(r4, r5, r6, r8, r10, r11, r12)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            r4 = 2
            int r5 = r13.f96893n
            if (r5 != r4) goto L3c
            java.lang.String r4 = nt0.w1.s()
            goto L47
        L3c:
            if (r5 != r3) goto L43
            java.lang.String r4 = np2.c.e(r2)
            goto L47
        L43:
            java.lang.String r4 = nt0.w1.l()
        L47:
            java.lang.String r5 = "Chat_Self"
            r1.putExtra(r5, r4)
            java.lang.String r4 = "Chat_User"
            r1.putExtra(r4, r0)
            java.lang.String r0 = "finish_direct"
            r1.putExtra(r0, r3)
            java.lang.String r0 = "key_finder_disable_sendmsg_need_follow"
            boolean r3 = r13.f96894o
            r1.putExtra(r0, r3)
            com.tencent.mm.plugin.finder.viewmodel.component.fz r0 = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1
            r0.c(r2, r1)
            r0 = 0
            java.lang.String r3 = ".ui.chatting.ChattingUI"
            oq4.l.u(r2, r3, r1, r0)
            goto L78
        L69:
            fk2.k r4 = fk2.p.f230540g
            wq4.al2 r5 = r13.f96892m
            r6 = 4
            r8 = 2
            r10 = 0
            r11 = 8
            r12 = 0
            fk2.k.a(r4, r5, r6, r8, r10, r11, r12)
        L78:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.m.invoke():java.lang.Object");
    }
}
