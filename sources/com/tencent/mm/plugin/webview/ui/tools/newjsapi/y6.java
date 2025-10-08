package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class y6 implements Parcelable.Creator {
    public y6(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData = new JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData();
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175834d = parcel.readLong();
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175835e = parcel.readInt();
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175836f = parcel.readInt();
        return jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData[i16];
    }
}
