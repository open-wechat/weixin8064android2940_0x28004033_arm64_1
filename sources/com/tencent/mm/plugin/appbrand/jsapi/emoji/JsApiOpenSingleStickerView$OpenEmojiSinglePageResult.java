package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;

/* loaded from: classes8.dex */
final class JsApiOpenSingleStickerView$OpenEmojiSinglePageResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<JsApiOpenSingleStickerView$OpenEmojiSinglePageResult> CREATOR = new c();

    /* renamed from: d */
    public boolean f76081d = false;

    public JsApiOpenSingleStickerView$OpenEmojiSinglePageResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        this.f76081d = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76081d ? 1 : 0);
    }

    public JsApiOpenSingleStickerView$OpenEmojiSinglePageResult(Parcel parcel) {
        readParcel(parcel);
    }
}
