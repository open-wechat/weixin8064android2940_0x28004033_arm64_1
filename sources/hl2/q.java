package hl2;

import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f263185f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f263186g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16, String str, FinderThanksUpdateEvent finderThanksUpdateEvent, s sVar) {
        super(0);
        this.f263183d = j16;
        this.f263184e = str;
        this.f263185f = finderThanksUpdateEvent;
        this.f263186g = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "thank recommend UpdateListener event objectID:"
            r0.<init>(r1)
            long r1 = r5.f263183d
            r0.append(r1)
            java.lang.String r1 = " wxUsername:"
            r0.append(r1)
            java.lang.String r1 = r5.f263184e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FinderThanksButtonViewModel"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            com.tencent.mm.autogen.events.FinderThanksUpdateEvent r0 = r5.f263185f
            dl.ld r0 = r0.f51678g
            if (r0 == 0) goto L2c
            boolean r0 = r0.f213500b
            r1 = 1
            if (r0 != r1) goto L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            hl2.s r0 = r5.f263186g
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r3 = r0.f263193c
            if (r3 != 0) goto L34
            goto L37
        L34:
            r3.setThank_flag(r1)
        L37:
            sf2.e1 r3 = r0.f263194d
            if (r3 == 0) goto L3d
            wq4.a81 r2 = r3.f355321d
        L3d:
            if (r2 != 0) goto L40
            goto L49
        L40:
            r3 = 15
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r2.set(r3, r4)
        L49:
            r0.f263196f = r1
            java.lang.ref.WeakReference r0 = r0.f263195e
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.get()
            hl2.t r0 = (hl2.t) r0
            if (r0 == 0) goto L5c
            com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton r0 = (com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton) r0
            r0.G()
        L5c:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hl2.q.invoke():java.lang.Object");
    }
}
