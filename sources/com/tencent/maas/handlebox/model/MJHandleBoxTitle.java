package com.tencent.maas.handlebox.model;

import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import com.tencent.maas.moviecomposing.TextOverlayDesc;

/* loaded from: classes6.dex */
public class MJHandleBoxTitle {

    /* renamed from: a, reason: collision with root package name */
    public final MJHandleBoxItem.MJRectCorner f29549a;

    /* renamed from: b, reason: collision with root package name */
    public final TextOverlayDesc f29550b;

    public MJHandleBoxTitle(MJHandleBoxItem.MJRectCorner mJRectCorner, TextOverlayDesc textOverlayDesc) {
        this.f29549a = mJRectCorner;
        this.f29550b = textOverlayDesc;
    }

    public MJHandleBoxItem.MJRectCorner getCorner() {
        return this.f29549a;
    }

    public int getCornerValue() {
        return this.f29549a.getValue();
    }

    public TextOverlayDesc getOverlayDesc() {
        return this.f29550b;
    }
}
