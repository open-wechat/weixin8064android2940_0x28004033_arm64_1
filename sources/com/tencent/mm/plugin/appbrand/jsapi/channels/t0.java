package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.os.Parcelable;

/* loaded from: classes.dex */
public final class t0 implements Parcelable.Creator {
    public t0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object createFromParcel(android.os.Parcel r4) {
        /*
            r3 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.appbrand.jsapi.channels.OpenChannelsRewardedVideoAdResult r0 = new com.tencent.mm.plugin.appbrand.jsapi.channels.OpenChannelsRewardedVideoAdResult
            int r1 = r4.readInt()
            byte[] r4 = r4.createByteArray()
            if (r4 == 0) goto L21
            wq4.lu2 r2 = new wq4.lu2
            r2.<init>()
            com.tencent.mm.protobuf.f r4 = r2.parseFrom(r4)
            boolean r2 = r4 instanceof wq4.lu2
            if (r2 == 0) goto L21
            wq4.lu2 r4 = (wq4.lu2) r4
            goto L22
        L21:
            r4 = 0
        L22:
            r0.<init>(r1, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.channels.t0.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new OpenChannelsRewardedVideoAdResult[i16];
    }
}
