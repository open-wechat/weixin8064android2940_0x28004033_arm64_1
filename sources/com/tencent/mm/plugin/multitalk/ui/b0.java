package com.tencent.mm.plugin.multitalk.ui;

import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.modeltalkroom.VideoGroupMember;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.u0;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.q2;

/* loaded from: classes13.dex */
public final class b0 extends d05.b0 {

    /* renamed from: d, reason: collision with root package name */
    public final j0 f141447d;

    /* renamed from: e, reason: collision with root package name */
    public final g0 f141448e;

    /* renamed from: f, reason: collision with root package name */
    public final j0 f141449f;

    /* renamed from: g, reason: collision with root package name */
    public final g0 f141450g;

    /* renamed from: h, reason: collision with root package name */
    public final j0 f141451h;

    /* renamed from: i, reason: collision with root package name */
    public final g0 f141452i;

    /* renamed from: m, reason: collision with root package name */
    public final j0 f141453m;

    /* renamed from: n, reason: collision with root package name */
    public final g0 f141454n;

    /* renamed from: o, reason: collision with root package name */
    public final j0 f141455o;

    /* renamed from: p, reason: collision with root package name */
    public final g0 f141456p;

    /* renamed from: q, reason: collision with root package name */
    public final j0 f141457q;

    /* renamed from: r, reason: collision with root package name */
    public final g0 f141458r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f141459s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f141460t;

    /* renamed from: u, reason: collision with root package name */
    public final j0 f141461u;

    /* renamed from: v, reason: collision with root package name */
    public final g0 f141462v;

    /* renamed from: w, reason: collision with root package name */
    public final j0 f141463w;

    /* renamed from: x, reason: collision with root package name */
    public final j0 f141464x;

    /* renamed from: y, reason: collision with root package name */
    public final g0 f141465y;

    /* renamed from: z, reason: collision with root package name */
    public q2 f141466z;

    /* JADX WARN: Removed duplicated region for block: B:10:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b0() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.b0.<init>():void");
    }

    public static final int A3(b0 b0Var, MultiTalkGroupMember multiTalkGroupMember, List list, String str) {
        Object next;
        int i16;
        int i17;
        b0Var.getClass();
        if (kotlin.jvm.internal.o.b(multiTalkGroupMember.f67488d, str)) {
            return 1000;
        }
        boolean z16 = true;
        boolean z17 = multiTalkGroupMember.f67490f == 10;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((VideoGroupMember) next).f67495e, multiTalkGroupMember.f67488d)) {
                break;
            }
        }
        VideoGroupMember videoGroupMember = (VideoGroupMember) next;
        if (videoGroupMember == null || ((i16 = videoGroupMember.f67497g) != 3 && i16 != 2 && (i17 = videoGroupMember.f67498h) != 101 && i17 != 102)) {
            z16 = false;
        }
        if (z17) {
            return z16 ? 0 : 10;
        }
        return 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B3(java.lang.Boolean r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onCameraClick, cur state: "
            r0.<init>(r1)
            androidx.lifecycle.g0 r1 = r7.f141454n
            java.lang.Object r2 = r1.getValue()
            r0.append(r2)
            java.lang.String r2 = ", new state: "
            r0.append(r2)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.MT.MultiTalkUIViewModel"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            r0 = 0
            r4 = 1
            if (r8 == 0) goto L2e
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L3b
            r8 = r4
            goto L3c
        L2e:
            java.lang.Object r8 = r1.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L3b
            boolean r8 = r8.booleanValue()
            goto L3c
        L3b:
            r8 = r0
        L3c:
            com.tencent.mm.plugin.multitalk.model.s0 r1 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            boolean r1 = r1.c()
            r1 = r1 ^ r4
            if (r8 != r1) goto L66
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "current camera state is "
            r8.<init>(r0)
            com.tencent.mm.plugin.multitalk.model.s0 r0 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            boolean r0 = r0.c()
            r8.append(r0)
            java.lang.String r0 = ", return"
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r3)
            return
        L66:
            java.lang.String r1 = "getCameraManager(...)"
            if (r8 == 0) goto L93
            jd4.u r0 = jd4.u.f279538a
            com.tencent.mm.plugin.multitalk.model.s0 r2 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            boolean r2 = r2.e()
            r3 = 4
            r0.b(r3, r2)
            com.tencent.mm.plugin.multitalk.model.s0 r0 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            kotlin.jvm.internal.o.f(r0, r1)
            r0.i(r4)
            r0 = 6
            com.tencent.mm.plugin.multitalk.model.u0.a(r0)
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 r0 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE
            r0.F()
            k83.d4 r0 = com.tencent.mm.plugin.multitalk.model.e3.Ca()
            r0.getClass()
            goto Led
        L93:
            com.tencent.mm.plugin.multitalk.model.v0 r2 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            boolean r2 = r2.f141356i
            if (r2 == 0) goto L9e
            boolean r2 = r7.f141459s
            goto La0
        L9e:
            boolean r2 = r7.f141460t
        La0:
            androidx.lifecycle.j0 r5 = r7.f141461u
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            r5.postValue(r6)
            com.tencent.mm.plugin.multitalk.model.v0 r5 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.plugin.multitalk.model.a2 r5 = r5.n()
            if (r5 == 0) goto Lb6
            r5.i(r2)
        Lb6:
            com.tencent.mm.plugin.multitalk.model.s0 r2 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            kotlin.jvm.internal.o.f(r2, r1)
            com.tencent.mm.plugin.multitalk.model.s0.h(r2, r0, r4, r3)
            r0 = 5
            com.tencent.mm.plugin.multitalk.model.u0.a(r0)
            jd4.u r0 = jd4.u.f279538a
            com.tencent.mm.plugin.multitalk.model.s0 r1 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            boolean r1 = r1.e()
            r2 = 3
            r0.b(r2, r1)
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 r0 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE
            r0.getClass()
            java.lang.String r1 = "MicroMsg.Multitalk.ILinkService"
            java.lang.String r2 = "hy: onCameraStart"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            com.tencent.mm.plugin.multitalk.ilinkservice.n3 r1 = new com.tencent.mm.plugin.multitalk.ilinkservice.n3
            r1.<init>(r0)
            r0.H(r1)
            k83.d4 r0 = com.tencent.mm.plugin.multitalk.model.e3.Ca()
            r0.getClass()
        Led:
            androidx.lifecycle.j0 r0 = r7.f141453m
            r8 = r8 ^ r4
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r0.setValue(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ui.b0.B3(java.lang.Boolean):void");
    }

    public final void C3(boolean z16) {
        u0.f141337c++;
        if (z16) {
            u0.a(3);
            e3.fa().c(true);
        } else {
            u0.a(4);
            e3.fa().c(false);
        }
    }
}
