package com.tencent.mm.feature.finder.live;

import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f62953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f62954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(di5.l lVar, ImageView imageView) {
        super(0);
        this.f62953d = lVar;
        this.f62954e = imageView;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f62953d;
        if (lVar != null) {
            lVar.invoke(null);
        }
        this.f62954e.setVisibility(8);
        return oh5.f0.f319900a;
    }
}
