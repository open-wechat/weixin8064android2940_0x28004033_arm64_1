package jm2;

import com.tencent.mm.plugin.finder.assist.h2;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import g32.j3;
import g32.p4;
import g32.y6;
import wq4.al2;
import wq4.jx0;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: b */
    public static final d1 f281081b = new d1();

    /* renamed from: a */
    public final h2 f281082a = new h2(30);

    public static void a(d1 d1Var, FinderItem feed, boolean z16, int i16, al2 contextObj, int i17, String str, jx0 jx0Var, int i18, Object obj) {
        int i19 = (i18 & 16) != 0 ? 0 : i17;
        String str2 = (i18 & 32) != 0 ? null : str;
        jx0 newLifeReportInfo = (i18 & 64) != 0 ? new jx0() : jx0Var;
        d1Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        m2.j("Finder.InteractActionMgr", "modFavStatus id:" + ((Object) oh5.x.a(feed.getId())) + ' ' + feed.getUserName() + ' ' + z16, null);
        int favCount = feed.getFavCount();
        int favFlag = feed.getFavFlag();
        d1Var.d(feed, z16);
        m0 m0Var = new m0(feed, favFlag, favCount, contextObj, z16, d1Var);
        h2.a(d1Var.f281082a, 600L, "feedFav_" + feed.getId() + '_' + feed.getObjectNonceId() + '_' + i16, new l0(feed, z16, contextObj, str2, i16, i19, newLifeReportInfo, m0Var), null, kotlinx.coroutines.p1.f293216c, 8, null);
    }

    public static void b(d1 d1Var, FinderItem feed, boolean z16, boolean z17, int i16, int i17, al2 contextObj, String str, int i18, Object obj) {
        int i19 = (i18 & 16) != 0 ? 0 : i17;
        String str2 = (i18 & 64) != 0 ? "" : str;
        d1Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        int likeCount = feed.getLikeCount();
        int likeFlag = feed.getLikeFlag();
        d1Var.e(feed, z16, z17);
        v0 v0Var = new v0(feed, likeFlag, likeCount, contextObj, z16, z17, d1Var);
        p4 p4Var = new p4(feed.getId(), feed.getObjectNonceId(), z16, z17, i16, i19, feed.getEncryptedObjectId(), str2);
        h2.a(d1Var.f281082a, 600L, "feedLike_" + feed.getId() + '_' + feed.getObjectNonceId() + '_' + i16, new u0(p4Var, contextObj, v0Var), null, kotlinx.coroutines.p1.f293216c, 8, null);
    }

    public static void c(d1 d1Var, boolean z16, long j16, String wxUsername, int i16, int i17, String finderUsername, al2 al2Var, boolean z17, xm2 xm2Var, int i18, Object obj) {
        boolean z18 = (i18 & 128) != 0 ? true : z17;
        xm2 xm2Var2 = (i18 & 256) != 0 ? null : xm2Var;
        d1Var.getClass();
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        y6 y6Var = new y6(z16, finderUsername, wxUsername, i16, i17, null, Long.valueOf(j16), xm2Var2, 32, null);
        y6Var.a(false);
        if (z18) {
            new j3(y6Var, al2Var).j().K(new y0(y6Var));
        }
        h2.a(d1Var.f281082a, 600L, "{" + i16 + "}_" + j16, new a1(y6Var, al2Var), null, null, 24, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x001d A[PHI: r2
  0x001d: PHI (r2v1 int) = (r2v0 int), (r2v14 int) binds: [B:59:0x0019, B:55:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.plugin.finder.storage.FinderItem r13, boolean r14) {
        /*
            r12 = this;
            r0 = 1
            r1 = 0
            if (r14 == 0) goto L11
            int r2 = r13.getFavCount()
            int r3 = r13.getFavFlag()
            if (r3 != r0) goto Lf
            goto L1d
        Lf:
            r3 = r0
            goto L1e
        L11:
            int r2 = r13.getFavCount()
            int r3 = r13.getFavFlag()
            if (r3 != r0) goto L1d
            r3 = -1
            goto L1e
        L1d:
            r3 = r1
        L1e:
            int r2 = r2 + r3
            jm2.b1 r3 = jm2.b1.f281070d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r3.invoke(r13, r4, r5)
            cl2.k r4 = cl2.k.f24702a
            long r5 = r13.getExpectId()
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = r4.h(r5)
            if (r4 == 0) goto L9a
            com.tencent.mm.protocal.protobuf.FinderObject r5 = r4.getFeedObject()
            wq4.zd2 r5 = r5.getObject_extend()
            r6 = 4
            r7 = 12
            r8 = -1
            if (r5 == 0) goto L64
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r7)
            wq4.le2 r5 = (wq4.le2) r5
            if (r5 == 0) goto L64
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r1)
            wq4.id2 r5 = (wq4.id2) r5
            if (r5 == 0) goto L64
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r6)
            wq4.ff2 r5 = (wq4.ff2) r5
            if (r5 == 0) goto L64
            long r10 = r5.getLong(r1)
            goto L65
        L64:
            r10 = r8
        L65:
            com.tencent.mm.protocal.protobuf.FinderObject r5 = r13.getFeedObject()
            wq4.zd2 r5 = r5.getObject_extend()
            if (r5 == 0) goto L8b
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r7)
            wq4.le2 r5 = (wq4.le2) r5
            if (r5 == 0) goto L8b
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r1)
            wq4.id2 r5 = (wq4.id2) r5
            if (r5 == 0) goto L8b
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r6)
            wq4.ff2 r5 = (wq4.ff2) r5
            if (r5 == 0) goto L8b
            long r8 = r5.getLong(r1)
        L8b:
            int r5 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r5 != 0) goto L9a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.invoke(r4, r5, r2)
        L9a:
            com.tencent.mm.autogen.events.FeedUpdateEvent r2 = new com.tencent.mm.autogen.events.FeedUpdateEvent
            r2.<init>()
            long r3 = r13.getId()
            dl.ka r5 = r2.f51600g
            r5.f213389a = r3
            if (r14 == 0) goto Lab
            r14 = r0
            goto Lac
        Lab:
            r14 = 2
        Lac:
            r5.f213391c = r14
            r5.f213392d = r0
            r14 = 5
            r5.f213390b = r14
            r2.e()
            com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent r14 = new com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent
            r14.<init>()
            long r2 = r13.getId()
            java.lang.String r2 = ah0.v.t(r2)
            dl.qm r3 = r14.f51917g
            r3.f213927a = r2
            int r2 = r13.getFavCount()
            r3.f213931e = r2
            int r2 = r13.getFavFlag()
            if (r2 != r0) goto Ld5
            r2 = r0
            goto Ld6
        Ld5:
            r2 = r1
        Ld6:
            r3.f213930d = r2
            int r2 = r13.getLikeCount()
            r3.f213929c = r2
            int r13 = r13.getLikeFlag()
            if (r13 == 0) goto Le5
            goto Le6
        Le5:
            r0 = r1
        Le6:
            r3.f213928b = r0
            r14.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.d1.d(com.tencent.mm.plugin.finder.storage.FinderItem, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x001e A[PHI: r3
  0x001e: PHI (r3v1 int) = (r3v0 int), (r3v16 int) binds: [B:66:0x001a, B:62:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.plugin.finder.storage.FinderItem r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.d1.e(com.tencent.mm.plugin.finder.storage.FinderItem, boolean, boolean):void");
    }
}
