package rk2;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f346746d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346747e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMixSearchFeedFragment f346748f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h3 f346749g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(BaseFinderFeed baseFinderFeed, int i16, FinderMixSearchFeedFragment finderMixSearchFeedFragment, h3 h3Var) {
        super(1);
        this.f346746d = baseFinderFeed;
        this.f346747e = i16;
        this.f346748f = finderMixSearchFeedFragment;
        this.f346749g = h3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r14) throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.Number r14 = (java.lang.Number) r14
            r14.intValue()
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r14 = r13.f346746d
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r14.getFeedObject()
            boolean r0 = r0.isLiveFeed()
            r1 = 0
            if (r0 != 0) goto L28
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r14.getFeedObject()
            wq4.jp1 r0 = r0.getLiveInfo()
            if (r0 == 0) goto L25
            r2 = 2
            int r0 = r0.getInteger(r2)
            r2 = 1
            if (r0 != r2) goto L25
            goto L26
        L25:
            r2 = r1
        L26:
            if (r2 == 0) goto L49
        L28:
            java.lang.Class<pp2.qa> r0 = pp2.qa.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r2 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            r3 = r0
            pp2.qa r3 = (pp2.qa) r3
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = r13.f346746d
            int r0 = r13.f346747e
            long r5 = (long) r0
            yc2.u1 r7 = yc2.u1.f434591n
            yc2.m1 r0 = yc2.m1.f434097d
            java.lang.String r8 = "temp_4"
            r9 = 0
            r10 = 0
            r11 = 48
            r12 = 0
            pp2.qa.E1(r3, r4, r5, r7, r8, r9, r10, r11, r12)
        L49:
            md2.j4 r0 = md2.j4.f304079a
            boolean r0 = r0.C(r14)
            com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment r2 = r13.f346748f
            if (r0 == 0) goto L62
            com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter r0 = r2.f118486u
            if (r0 == 0) goto L7b
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.util.List r2 = r2.f118487v
            r0.f(r14, r1, r2)
            goto L7b
        L62:
            int r0 = r2.f121580p
            r3 = -1
            if (r0 != r3) goto L68
            goto L69
        L68:
            r1 = r0
        L69:
            com.tencent.mm.plugin.finder.search.FinderMixSearchPresenter r0 = r2.f118486u
            if (r0 == 0) goto L7b
            java.util.List r2 = r2.f118487v
            androidx.recyclerview.widget.h3 r3 = r13.f346749g
            android.view.View r3 = r3.itemView
            java.lang.String r4 = "itemView"
            kotlin.jvm.internal.o.f(r3, r4)
            r0.n(r14, r2, r1, r3)
        L7b:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: rk2.a.invoke(java.lang.Object):java.lang.Object");
    }
}
