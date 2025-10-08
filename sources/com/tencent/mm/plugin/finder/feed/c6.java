package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.rj2;

/* loaded from: classes2.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f100595f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rj2 f100596g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100597h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(b7 b7Var, sf2.y0 y0Var, long j16, rj2 rj2Var, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f100593d = b7Var;
        this.f100594e = y0Var;
        this.f100595f = j16;
        this.f100596g = rj2Var;
        this.f100597h = baseFinderFeed;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r13 = this;
            com.tencent.mm.plugin.finder.feed.b7 r0 = r13.f100593d
            qp2.f r1 = r0.f100504y0
            if (r1 == 0) goto L9
            r1.b()
        L9:
            r1 = 0
            sf2.y0 r3 = r13.f100594e
            if (r3 == 0) goto L18
            com.tencent.mm.plugin.finder.storage.ld0 r4 = r3.f355659d
            if (r4 == 0) goto L18
            long r4 = r4.Y0()
            goto L19
        L18:
            r4 = r1
        L19:
            sf2.y0 r4 = r0.z(r4)
            if (r4 != 0) goto L2d
            if (r3 == 0) goto L29
            com.tencent.mm.plugin.finder.storage.ld0 r4 = r3.f355659d
            if (r4 == 0) goto L29
            long r1 = r4.d1()
        L29:
            sf2.y0 r4 = r0.z(r1)
        L2d:
            r1 = 1
            r2 = 0
            if (r4 != 0) goto L51
            com.tencent.mm.plugin.finder.feed.model.y r4 = r0.f100476g
            long r5 = r13.f100595f
            int r7 = r4.e(r5)
            int r7 = r7 + r1
            int r8 = r4.h()
            if (r7 >= r8) goto L4f
            sf2.y0 r4 = r4.f(r7)
            com.tencent.mm.plugin.finder.storage.ld0 r7 = r4.f355659d
            long r7 = r7.Y0()
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 != 0) goto L4f
            goto L54
        L4f:
            r4 = r2
            goto L54
        L51:
            r12 = r4
            r4 = r3
            r3 = r12
        L54:
            wq4.rj2 r5 = r13.f100596g
            com.tencent.mm.protobuf.g r1 = r5.getByteString(r1)
            if (r1 == 0) goto L9f
            byte[] r11 = r1.f181696a
            if (r11 == 0) goto L9f
            long r7 = r13.f100595f
            int r1 = com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment.f104287n
            if (r3 == 0) goto L70
            com.tencent.mm.plugin.finder.storage.ld0 r1 = r3.f355659d
            if (r1 == 0) goto L70
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r1 = r1.D0()
            r9 = r1
            goto L71
        L70:
            r9 = r2
        L71:
            if (r4 == 0) goto L7b
            com.tencent.mm.plugin.finder.storage.ld0 r1 = r4.f355659d
            if (r1 == 0) goto L7b
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r2 = r1.D0()
        L7b:
            r10 = r2
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r6 = r13.f100597h
            java.lang.String r1 = "feed"
            kotlin.jvm.internal.o.g(r6, r1)
            com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment r1 = new com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment
            r5 = r1
            r5.<init>(r6, r7, r9, r10, r11)
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity"
            android.content.Context r0 = r0.f100473d
            kotlin.jvm.internal.o.e(r0, r2)
            com.tencent.mm.ui.MMActivity r0 = (com.tencent.mm.ui.MMActivity) r0
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            androidx.fragment.app.i2 r0 = r0.beginTransaction()
            java.lang.String r2 = "CommentShareDialog"
            r1.show(r0, r2)
        L9f:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.c6.invoke():java.lang.Object");
    }
}
