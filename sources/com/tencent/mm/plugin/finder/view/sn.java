package com.tencent.mm.plugin.finder.view;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class sn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125024d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f125024d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return com.tencent.mm.ui.ad.b(this.f125024d.getContext()).inflate(R.layout.e3j, (ViewGroup) null);
    }
}
