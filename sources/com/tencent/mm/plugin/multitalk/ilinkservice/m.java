package com.tencent.mm.plugin.multitalk.ilinkservice;

import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f140895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f140896f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f140897g;

    public m(c cVar, int i16, String str, byte[] bArr) {
        this.f140897g = cVar;
        this.f140894d = i16;
        this.f140895e = str;
        this.f140896f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        int i16;
        c cVar = this.f140897g;
        if (cVar.f140713a != null) {
            int i17 = this.f140894d;
            String str = this.f140895e;
            if (i17 == 2) {
                i16 = NetError.ERR_CERT_COMMON_NAME_INVALID;
            } else if (i17 == 3) {
                i16 = NetError.ERR_CACHE_MISS;
            } else if (i17 == 4) {
                i16 = -500;
            } else if (i17 == 5) {
                i16 = NetError.ERR_INVALID_URL;
            } else if (i17 == 15) {
                i16 = NetError.ERR_DISALLOWED_URL_SCHEME;
            } else if (i17 != 16) {
                switch (i17) {
                    case 8:
                        i16 = -600;
                        break;
                    case 9:
                        i16 = -1000;
                        break;
                    case 10:
                        i16 = -1100;
                        break;
                    case 11:
                        i16 = -1300;
                        byte[] bArr = this.f140896f;
                        if (bArr != 0 && bArr.length > 0) {
                            str = bArr;
                            break;
                        }
                        break;
                    default:
                        i16 = i17;
                        break;
                }
            } else {
                i16 = -100;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onErr errorcode:%d, errType:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            cVar.f140713a.F(i16, str);
        }
    }
}
