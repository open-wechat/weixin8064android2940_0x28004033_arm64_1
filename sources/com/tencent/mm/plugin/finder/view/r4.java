package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f124904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderItem f124905f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(s4 s4Var, FinderItem finderItem, Continuation continuation) {
        super(2, continuation);
        this.f124904e = s4Var;
        this.f124905f = finderItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f124904e, this.f124905f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f124903d
            r2 = 0
            com.tencent.mm.plugin.finder.view.s4 r3 = r7.f124904e
            r4 = 1
            if (r1 == 0) goto L18
            if (r1 != r4) goto L10
            kotlin.ResultKt.throwOnFailure(r8)
            goto L30
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            com.tencent.mm.plugin.finder.view.FinderCommentDrawer r8 = r3.f124980a
            if (r8 == 0) goto L37
            com.tencent.mm.plugin.finder.feed.b7 r8 = r8.getPresenter()
            if (r8 == 0) goto L37
            r7.f124903d = r4
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r7.f124905f
            java.lang.Object r8 = r8.F0(r1, r7)
            if (r8 != r0) goto L30
            return r0
        L30:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            goto L38
        L37:
            r8 = r2
        L38:
            if (r8 == 0) goto Lba
            com.tencent.mm.plugin.finder.view.FinderCommentDrawer r8 = r3.f124980a
            if (r8 == 0) goto Lba
            com.tencent.mm.plugin.finder.feed.b7 r8 = r8.getPresenter()
            if (r8 == 0) goto Lba
            tn2.n r0 = r8.f100482o
            if (r0 == 0) goto Lba
            android.widget.TextView r0 = r0.f366022f
            r1 = 0
            if (r0 == 0) goto Lb4
            com.tencent.mm.plugin.finder.feed.g7 r3 = r8.Y
            java.lang.String r5 = "Finder.DrawerPresenter"
            if (r3 == 0) goto L77
            com.tencent.mm.plugin.finder.feed.f7 r3 = r3.f100931a
            com.tencent.mm.plugin.finder.feed.f7 r6 = com.tencent.mm.plugin.finder.feed.f7.f100846e
            if (r3 != r6) goto L5b
            r3 = r4
            goto L5c
        L5b:
            r3 = r2
        L5c:
            if (r3 != r4) goto L60
            r3 = r4
            goto L61
        L60:
            r3 = r2
        L61:
            if (r3 != 0) goto L77
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "showEducationPopupWindow but curCommentSelectType="
            r0.<init>(r2)
            com.tencent.mm.plugin.finder.feed.g7 r8 = r8.Y
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r5, r8, r1)
            goto Lba
        L77:
            rg0.b0 r3 = rg0.j1.u()
            com.tencent.mm.storage.r2 r3 = r3.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_FEED_COMMENT_SELECT_EDUCATION_INT
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r3.m(r6, r2)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r2, r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r2 > 0) goto Lae
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1.x(r6, r2)
            com.tencent.mm.plugin.finder.feed.k6 r1 = new com.tencent.mm.plugin.finder.feed.k6
            r1.<init>(r8, r0)
            r0.post(r1)
            goto Lba
        Lae:
            java.lang.String r8 = "showEducationPopupWindow but have show!"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r8, r1)
            goto Lba
        Lb4:
            java.lang.String r8 = "headerTitleTv"
            kotlin.jvm.internal.o.o(r8)
            throw r1
        Lba:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.r4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
