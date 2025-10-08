package com.tencent.mm.plugin.webview.ui.tools.media;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import wq4.gd;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/media/MpVideoDataParcelable;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/webview/ui/tools/media/r0", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MpVideoDataParcelable implements Parcelable {
    public static final r0 CREATOR = new r0(null);

    /* renamed from: d, reason: collision with root package name */
    public String f175670d;

    /* renamed from: e, reason: collision with root package name */
    public String f175671e;

    /* renamed from: f, reason: collision with root package name */
    public String f175672f;

    /* renamed from: g, reason: collision with root package name */
    public int f175673g;

    /* renamed from: h, reason: collision with root package name */
    public gd f175674h;

    public MpVideoDataParcelable(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f175670d = parcel.readString();
        this.f175672f = parcel.readString();
        int i16 = parcel.readInt();
        this.f175673g = i16;
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            parcel.readByteArray(bArr);
            rn0.g1 g1Var = new rn0.g1();
            g1Var.parseFrom(bArr);
            this.f175674h = g1Var;
        }
        this.f175671e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeToParcel(android.os.Parcel r3, int r4) {
        /*
            r2 = this;
            java.lang.String r4 = "dest"
            kotlin.jvm.internal.o.g(r3, r4)
            java.lang.String r4 = r2.f175670d
            r3.writeString(r4)
            java.lang.String r4 = r2.f175672f
            r3.writeString(r4)
            wq4.gd r4 = r2.f175674h
            if (r4 == 0) goto L18
            byte[] r4 = r4.toByteArray()
            goto L19
        L18:
            r4 = 0
        L19:
            if (r4 == 0) goto L2f
            int r0 = r4.length
            r1 = 1
            if (r0 != 0) goto L21
            r0 = r1
            goto L22
        L21:
            r0 = 0
        L22:
            r0 = r0 ^ r1
            if (r0 == 0) goto L2f
            int r0 = r4.length
            r2.f175673g = r0
            r3.writeInt(r0)
            r3.writeByteArray(r4)
            goto L34
        L2f:
            int r4 = r2.f175673g
            r3.writeInt(r4)
        L34:
            java.lang.String r4 = r2.f175671e
            r3.writeString(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.media.MpVideoDataParcelable.writeToParcel(android.os.Parcel, int):void");
    }
}
