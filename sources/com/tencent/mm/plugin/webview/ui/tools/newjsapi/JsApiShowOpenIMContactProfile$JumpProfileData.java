package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiShowOpenIMContactProfile$JumpProfileData", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/newjsapi/ub", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class JsApiShowOpenIMContactProfile$JumpProfileData implements Parcelable {
    public static final ub CREATOR = new ub(null);

    /* renamed from: d */
    public final String f175855d;

    /* renamed from: e */
    public final int f175856e;

    /* renamed from: f */
    public final byte[] f175857f;

    /* renamed from: g */
    public final int f175858g;

    /* renamed from: h */
    public final String f175859h;

    /* renamed from: i */
    public final boolean f175860i;

    public JsApiShowOpenIMContactProfile$JumpProfileData(String str, byte[] bArr, int i16, String bizInfo, boolean z16) {
        kotlin.jvm.internal.o.g(bizInfo, "bizInfo");
        this.f175855d = str;
        this.f175857f = bArr;
        this.f175858g = i16;
        this.f175859h = bizInfo;
        this.f175856e = bArr != null ? bArr.length : 0;
        this.f175860i = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f175855d);
        dest.writeInt(this.f175856e);
        dest.writeInt(this.f175858g);
        dest.writeString(this.f175859h);
        dest.writeByteArray(this.f175857f);
        dest.writeByte(this.f175860i ? (byte) 1 : (byte) 0);
    }

    public JsApiShowOpenIMContactProfile$JumpProfileData(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        String string = src.readString();
        this.f175855d = string == null ? "" : string;
        int i16 = src.readInt();
        this.f175856e = i16;
        this.f175858g = src.readInt();
        String string2 = src.readString();
        this.f175859h = string2 != null ? string2 : "";
        byte[] bArr = new byte[i16];
        src.readByteArray(bArr);
        this.f175857f = bArr;
        this.f175860i = src.readByte() != 0;
    }
}
