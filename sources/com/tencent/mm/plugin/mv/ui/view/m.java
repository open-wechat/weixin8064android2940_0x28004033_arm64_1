package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameListView2 f143078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FrameListView2 frameListView2) {
        super(2);
        this.f143078d = frameListView2;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        this.f143078d.f142786h = (Bitmap) obj2;
        return oh5.f0.f319900a;
    }
}
