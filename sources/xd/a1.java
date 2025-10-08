package xd;

import com.tencent.mm.websocket.libwcwss.WcwssNative;

/* loaded from: classes8.dex */
public final class a1 implements WcwssNative.IWcWssReportListener {

    /* renamed from: a, reason: collision with root package name */
    public WcwssNative.IWcWssReportListener f422518a;

    public a1(WcwssNative.IWcWssReportListener iWcWssReportListener, com.tencent.mm.plugin.appbrand.jsruntime.y lifecycleOwner) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        this.f422518a = iWcWssReportListener;
        lifecycleOwner.r(new y0(this));
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public int getNetworkType() {
        WcwssNative.IWcWssReportListener iWcWssReportListener = this.f422518a;
        if (iWcWssReportListener != null) {
            return iWcWssReportListener.getNetworkType();
        }
        return 0;
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3) {
        WcwssNative.IWcWssReportListener iWcWssReportListener = this.f422518a;
        if (iWcWssReportListener != null) {
            iWcWssReportListener.onIdKeyStat(iArr, iArr2, iArr3);
        }
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public void onKvStat(int i16, String str) {
        WcwssNative.IWcWssReportListener iWcWssReportListener = this.f422518a;
        if (iWcWssReportListener != null) {
            iWcWssReportListener.onKvStat(i16, str);
        }
    }
}
