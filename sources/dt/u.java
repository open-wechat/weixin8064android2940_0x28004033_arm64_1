package dt;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderFeedMvvmView;

/* loaded from: classes7.dex */
public final class u extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010c  */
    @Override // dt.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(android.widget.FrameLayout r12, rs.b r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.u.n(android.widget.FrameLayout, rs.b, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    @Override // dt.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(android.view.View r8, rs.b r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r9, r0)
            xn4.h r9 = r9.f348870e
            xn4.m r9 = r9.x()
            if (r9 != 0) goto L18
            xn4.m r9 = new xn4.m
            r9.<init>()
        L18:
            android.content.Context r0 = r8.getContext()
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            xn4.o r2 = r9.y()
            r3 = 0
            if (r2 == 0) goto L30
            int r2 = r2.k()
            r4 = 1
            if (r2 != r4) goto L30
            goto L31
        L30:
            r4 = r3
        L31:
            r2 = 4
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r3
        L37:
            r2 = r2 & r4
            if (r2 <= 0) goto L43
            java.lang.String r2 = "member_username"
            java.lang.String r4 = r9.getUsername()
            r1.putExtra(r2, r4)
        L43:
            java.lang.String r2 = r9.A()
            long r4 = ah0.v.Y(r2)
            java.lang.String r2 = "feed_object_id"
            r1.putExtra(r2, r4)
            java.lang.String r2 = "feed_object_nonceId"
            java.lang.String r4 = r9.getObjectNonceId()
            r1.putExtra(r2, r4)
            java.lang.String r2 = "business_type"
            r1.putExtra(r2, r3)
            java.lang.String r2 = "key_from_user_name"
            java.lang.String r4 = r9.getUsername()
            r1.putExtra(r2, r4)
            java.lang.String r2 = "finder_user_name"
            java.lang.String r4 = r9.getUsername()
            r1.putExtra(r2, r4)
            java.lang.String r2 = "tab_type"
            r4 = 6
            r1.putExtra(r2, r4)
            java.lang.String r2 = "key_source_comment_scene"
            int r4 = r9.B()
            r1.putExtra(r2, r4)
            java.lang.String r2 = "feed_local_id"
            long r4 = r9.u()
            r1.putExtra(r2, r4)
            java.lang.String r9 = "key_need_related_list"
            r1.putExtra(r9, r3)
            java.lang.Class<pp2.f5> r9 = pp2.f5.class
            bv4.m r2 = bv4.n0.c(r9)
            pp2.f5 r2 = (pp2.f5) r2
            dz0.w6 r2 = (dz0.w6) r2
            boolean r2 = r2.Qe()
            b32.a1 r4 = b32.a1.f11528a
            if (r2 == 0) goto Lb0
            bv4.m r8 = bv4.n0.c(r9)
            pp2.f5 r8 = (pp2.f5) r8
            r8.getClass()
            kotlin.jvm.internal.o.d(r0)
            r4.q(r0, r1)
            goto Lce
        Lb0:
            java.lang.Class<a32.e> r2 = a32.e.class
            bv4.m r2 = bv4.n0.c(r2)
            a32.e r2 = (a32.e) r2
            r5 = 280(0x118, double:1.383E-321)
            z22.u r2 = (z22.u) r2
            r2.Na(r1, r8, r5)
            bv4.m r8 = bv4.n0.c(r9)
            pp2.f5 r8 = (pp2.f5) r8
            r8.getClass()
            kotlin.jvm.internal.o.d(r0)
            r4.w(r0, r1, r3)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.u.o(android.view.View, rs.b):void");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingFinderFeedMvvmView chattingFinderFeedMvvmView = new ChattingFinderFeedMvvmView(context, null, 0, 6, null);
        chattingFinderFeedMvvmView.setId(R.id.tr_);
        containerView.addView(chattingFinderFeedMvvmView, -2, -2);
    }
}
