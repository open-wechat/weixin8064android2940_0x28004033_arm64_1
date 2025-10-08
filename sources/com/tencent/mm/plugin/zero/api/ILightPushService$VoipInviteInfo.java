package com.tencent.mm.plugin.zero.api;

import android.os.Parcel;
import android.os.Parcelable;
import co4.p;

/* loaded from: classes11.dex */
public class ILightPushService$VoipInviteInfo implements Parcelable {
    public static final Parcelable.Creator<ILightPushService$VoipInviteInfo> CREATOR = new p();

    /* renamed from: d, reason: collision with root package name */
    public final int f178407d;

    /* renamed from: e, reason: collision with root package name */
    public long f178408e;

    /* renamed from: f, reason: collision with root package name */
    public long f178409f;

    public ILightPushService$VoipInviteInfo() {
        this.f178407d = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo a(byte[] r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "MicroMsg.proc.ILightPushService"
            java.lang.String r1 = ", curr=1"
            java.lang.String r2 = "ver mismatch, get="
            r3 = 0
            r4 = 0
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            int r6 = r8.length     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r5.unmarshall(r8, r3, r6)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r5.setDataPosition(r3)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            android.os.Parcelable$Creator<com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo> r8 = com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo.CREATOR     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            java.lang.Object r8 = r8.createFromParcel(r5)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo r8 = (com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo) r8     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            int r6 = r8.f178407d     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r7 = 1
            if (r6 != r7) goto L25
            r5.recycle()
            return r8
        L25:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r6.<init>(r2)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            int r8 = r8.f178407d     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r6.append(r8)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            r6.append(r1)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            java.lang.String r8 = r6.toString()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            com.tencent.mm.sdk.platformtools.m2.s(r0, r8, r4)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L3c
            goto L4c
        L3a:
            r8 = move-exception
            goto L43
        L3c:
            r8 = move-exception
            r4 = r5
            goto L50
        L3f:
            r8 = move-exception
            goto L50
        L41:
            r8 = move-exception
            r5 = r4
        L43:
            java.lang.String r1 = "decode err"
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L3c
            com.tencent.mm.sdk.platformtools.m2.n(r0, r8, r1, r2)     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L4f
        L4c:
            r5.recycle()
        L4f:
            return r4
        L50:
            if (r4 == 0) goto L55
            r4.recycle()
        L55:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo.a(byte[]):com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f178407d);
        parcel.writeLong(this.f178408e);
        parcel.writeLong(this.f178409f);
    }

    public ILightPushService$VoipInviteInfo(Parcel parcel) {
        this.f178407d = 1;
        int i16 = parcel.readInt();
        this.f178407d = i16;
        if (i16 == 1) {
            this.f178408e = parcel.readLong();
            this.f178409f = parcel.readLong();
        }
    }
}
