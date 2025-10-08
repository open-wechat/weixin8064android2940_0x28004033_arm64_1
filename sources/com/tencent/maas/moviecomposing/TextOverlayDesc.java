package com.tencent.maas.moviecomposing;

import com.tencent.maas.model.MJLayerStyle;
import com.tencent.maas.model.MJSpatialInfo;
import com.tencent.maas.model.MJTextStyle;

/* loaded from: classes6.dex */
public class TextOverlayDesc extends zf.d {

    /* renamed from: c, reason: collision with root package name */
    public final String f29851c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29852d;

    /* renamed from: e, reason: collision with root package name */
    public final MJTextStyle f29853e;

    /* renamed from: f, reason: collision with root package name */
    public final MJLayerStyle f29854f;

    public TextOverlayDesc(MJSpatialInfo mJSpatialInfo, String str, float f16, MJTextStyle mJTextStyle, MJLayerStyle mJLayerStyle) {
        super(mJSpatialInfo, 0);
        this.f29851c = str;
        this.f29852d = f16;
        this.f29853e = mJTextStyle;
        this.f29854f = mJLayerStyle;
    }

    public MJLayerStyle getLayerStyle() {
        return this.f29854f;
    }

    public float getMaximumWidth() {
        return this.f29852d;
    }

    public String getText() {
        return this.f29851c;
    }

    public MJTextStyle getTextStyle() {
        return this.f29853e;
    }
}
