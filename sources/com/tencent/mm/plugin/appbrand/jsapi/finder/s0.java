package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class s0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        JsApiShareFinderProduct$ShareFinderProductResult jsApiShareFinderProduct$ShareFinderProductResult = new JsApiShareFinderProduct$ShareFinderProductResult(parcel);
        m2.j("MicroMsg.Finder.JsApiShareFinderProduct", "create from parcel data = " + jsApiShareFinderProduct$ShareFinderProductResult.f76393d, null);
        return jsApiShareFinderProduct$ShareFinderProductResult;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiShareFinderProduct$ShareFinderProductResult[i16];
    }
}
