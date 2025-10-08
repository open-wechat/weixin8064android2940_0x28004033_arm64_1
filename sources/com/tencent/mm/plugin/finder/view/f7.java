package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class f7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f124185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(FinderCommentFooter finderCommentFooter, w2 w2Var) {
        super(1);
        this.f124184d = finderCommentFooter;
        this.f124185e = w2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        FinderCommentFooter finderCommentFooter = this.f124184d;
        if (iIntValue != finderCommentFooter.getScene()) {
            FinderCommentFooter.d(finderCommentFooter);
        }
        this.f124185e.h();
        return oh5.f0.f319900a;
    }
}
