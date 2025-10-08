package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.jce.rtt.RttResponse;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes11.dex */
public final class rs extends lu {

    /* renamed from: a, reason: collision with root package name */
    private static final int f32692a = 3;

    /* renamed from: b, reason: collision with root package name */
    private static rs f32693b;

    private static RttResponse b(byte[] bArr) {
        for (int i16 = 0; i16 < 3; i16++) {
            try {
                NetResponse netResponseRttData = ((df) ((du) cp.a(du.class)).i()).rttData(bArr);
                if (netResponseRttData != null && netResponseRttData.data != null) {
                    f fVar = new f();
                    fVar.a(rv.f32703b);
                    fVar.a(netResponseRttData.data);
                    return (RttResponse) fVar.b(ShareConstants.RES_PATH, true, (ClassLoader) null);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static synchronized rs c() {
        if (f32693b == null) {
            f32693b = new rs();
        }
        return f32693b;
    }

    @Override // com.tencent.mapsdk.internal.lu
    public final byte[] a(byte[] bArr) {
        RttResponse rttResponseB;
        if (bArr != null) {
            try {
                if (bArr.length == 0 || (rttResponseB = b(bArr)) == null) {
                    return null;
                }
                return rttResponseB.result;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static byte[] a(RttResponse rttResponse) {
        if (rttResponse == null) {
            return null;
        }
        return rttResponse.result;
    }
}
