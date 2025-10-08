package com.tencent.mm.network;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.PlayerException;

/* loaded from: classes11.dex */
public class k2 {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f67924b = rj.u.d(7);

    /* renamed from: a, reason: collision with root package name */
    public p0 f67925a;

    public void a(int i16, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("onNotify, datalen=");
        sb6.append(bArr == null ? 0 : bArr.length);
        sb6.append(" cmd= ");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", sb6.toString(), null);
        switch (i16) {
            case 5:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "old notify", null);
                ((CoreService) this.f67925a).e(0, 0, "", 138, f67924b);
                break;
            case 8:
                if (bArr.length > 0) {
                    ((CoreService) this.f67925a).e(0, 0, "", 10, bArr);
                    break;
                }
                break;
            case 24:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "dkpush new notify [%s]", x8.j(bArr));
                ((CoreService) this.f67925a).e(0, 0, "", 138, bArr);
                break;
            case 39:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "dkpush do synccheck", null);
                ((CoreService) this.f67925a).e(0, 0, "", 39, null);
                break;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                ((CoreService) this.f67925a).e(0, 0, "", 174, bArr);
                break;
            case 120:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "MM_PKT_VOIP_REQ", null);
                if (bArr.length > 0) {
                    ((CoreService) this.f67925a).e(0, 0, "", 120, bArr);
                    break;
                }
                break;
            case 122:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "dkpush MM_PKT_PUSH_DATA_REQ", null);
                if (bArr.length > 0) {
                    ((CoreService) this.f67925a).e(0, 0, "", 268369921, bArr);
                    break;
                }
                break;
            case 192:
                ((CoreService) this.f67925a).e(0, 0, "", 192, bArr);
                break;
            case 241:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "jacks do voice notify PUSH", null);
                ((CoreService) this.f67925a).e(0, 0, "", 241, bArr);
                break;
            case 244:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "pandy do gamesync notify", null);
                ((CoreService) this.f67925a).e(0, 0, "", 244, bArr);
                break;
            case v51.b.CTRL_INDEX /* 271 */:
                ((CoreService) this.f67925a).e(0, 0, "", v51.b.CTRL_INDEX, bArr);
                break;
            case 311:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "on notify F2F data", null);
                ((CoreService) this.f67925a).e(0, 0, "", 311, bArr);
                break;
            case 3941:
                ((CoreService) this.f67925a).e(0, 0, "", 3941, bArr);
                break;
            case 6238:
                ((CoreService) this.f67925a).e(0, 0, "", 6238, bArr);
                break;
            case 10098:
                ((CoreService) this.f67925a).e(0, 0, "", 10098, bArr);
                break;
            case 268369923:
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "dkpush do oob do notify", null);
                ((CoreService) this.f67925a).e(0, 0, "", 268369923, bArr);
                break;
            case 1000000205:
                ((CoreService) this.f67925a).e(0, 0, "", 1000000205, bArr);
                break;
            case 1000000637:
                if (bArr.length > 0) {
                    ((CoreService) this.f67925a).e(0, 0, "", 100017, bArr);
                    break;
                }
                break;
            default:
                switch (i16) {
                    case e81.f.CTRL_INDEX /* 318 */:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on silence notify", null);
                        ((CoreService) this.f67925a).e(0, 0, "", e81.f.CTRL_INDEX, bArr);
                        break;
                    case 319:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify", null);
                        ((CoreService) this.f67925a).e(0, 0, "", 319, bArr);
                        break;
                    case km.f31538e /* 320 */:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify ACTION_EVENT", null);
                        ((CoreService) this.f67925a).e(0, 0, "", km.f31538e, bArr);
                        break;
                    case 321:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify encryted ACTION_EVENT", null);
                        ((CoreService) this.f67925a).e(0, 0, "", 321, bArr);
                        break;
                    case 322:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify ACTION_EVENT_FINDER_REDDOT", null);
                        ((CoreService) this.f67925a).e(0, 0, "", 322, bArr);
                        break;
                    case ge.CTRL_INDEX /* 323 */:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify ACTION_EVENT_NEWLIFE_REDDOT", null);
                        ((CoreService) this.f67925a).e(0, 0, "", ge.CTRL_INDEX, bArr);
                        break;
                    default:
                        switch (i16) {
                            case 326:
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify ACTION_EVENT_LISTEN_REDDOT", null);
                                ((CoreService) this.f67925a).e(0, 0, "", 326, bArr);
                                break;
                            case 327:
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify BIZAPPMSG REDDOT", null);
                                ((CoreService) this.f67925a).e(0, 0, "", 327, bArr);
                                break;
                            case 328:
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetNotifyAdapter", "summerbadcr on byp notify MM_PKT_BYP_NOTIFY_ACTION_COMMON_BIZ", null);
                                ((CoreService) this.f67925a).e(0, 0, "", 328, bArr);
                                break;
                        }
                }
        }
    }
}
