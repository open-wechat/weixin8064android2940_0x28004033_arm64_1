package uh2;

import com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherBulletView f372993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(PlayTogetherBulletView playTogetherBulletView) {
        super(0);
        this.f372993d = playTogetherBulletView;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r8 = this;
            com.tencent.mm.plugin.finder.nearby.ui.bullet.PlayTogetherBulletView r0 = r8.f372993d
            wq4.z81 r1 = r0.f115173d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 0
            if (r1 == 0) goto L4f
            wq4.d91 r1 = r1.f415839x
            if (r1 == 0) goto L4f
            java.util.LinkedList r1 = r1.f397234d
            if (r1 == 0) goto L4f
            boolean r4 = r1.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto L1a
            goto L1b
        L1a:
            r1 = r3
        L1b:
            if (r1 == 0) goto L4f
            kh0.i r4 = r0.f115174e
            if (r4 == 0) goto L4f
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = ph5.d0.q(r1, r6)
            r5.<init>(r6)
            java.util.Iterator r1 = r1.iterator()
        L30:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L48
            java.lang.Object r6 = r1.next()
            wq4.c91 r6 = (wq4.c91) r6
            uh2.a r7 = new uh2.a
            kotlin.jvm.internal.o.d(r6)
            r7.<init>(r6)
            r5.add(r7)
            goto L30
        L48:
            java.lang.String r1 = "onDataEmpty"
            r4.a(r1, r5)
            r1 = r2
            goto L50
        L4f:
            r1 = r3
        L50:
            if (r1 != 0) goto L71
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "onDataEmpty: error, msg list is empty, msg_list="
            r1.<init>(r4)
            wq4.z81 r0 = r0.f115173d
            if (r0 == 0) goto L64
            wq4.d91 r0 = r0.f415839x
            if (r0 == 0) goto L64
            java.util.LinkedList r0 = r0.f397234d
            goto L65
        L64:
            r0 = r3
        L65:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "PlayTogetherBulletView"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r0, r3)
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uh2.e.invoke():java.lang.Object");
    }
}
