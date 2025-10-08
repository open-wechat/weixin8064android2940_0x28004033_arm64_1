package com.tencent.mm.plugin.finder.view;

import android.view.View;
import wq4.rh2;

/* loaded from: classes.dex */
public final class np extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np(View view) {
        super(4);
        this.f124711d = view;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj).intValue();
        int iIntValue = ((Number) obj2).intValue();
        rh2 resp = (rh2) obj4;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (iIntValue != 0) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            com.tencent.mm.sdk.platformtools.m2.j("LiveCommentPopupWindowItemClick", "tickle failed ,errCode " + iIntValue, null);
        }
        return oh5.f0.f319900a;
    }
}
