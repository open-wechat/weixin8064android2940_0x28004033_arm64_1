package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.mj6;
import wq4.th1;

/* loaded from: classes.dex */
public final class iz implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f112125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ th1 f112126b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f112127c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f112128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f112129e;

    public iz(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, th1 th1Var, kotlinx.coroutines.x0 x0Var, di5.l lVar, di5.a aVar) {
        this.f112125a = finderLiveVisitorFinderDetailWidget;
        this.f112126b = th1Var;
        this.f112127c = x0Var;
        this.f112128d = lVar;
        this.f112129e = aVar;
    }

    @Override // pp2.m4
    public final void a(Object obj) {
        if (obj instanceof mj6) {
            String str = this.f112125a.f111190d;
            StringBuilder sb6 = new StringBuilder("request finderUserpagePreview username: ");
            FinderContact finderContact = (FinderContact) this.f112126b.getCustom(0);
            sb6.append(finderContact != null ? finderContact.getUsername() : null);
            sb6.append(" success: ");
            sb6.append(((mj6) obj).toJSON());
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            kotlinx.coroutines.x0 x0Var = this.f112127c;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new hz(this.f112125a, obj, this.f112128d, this.f112129e, null), 2, null);
        }
    }
}
