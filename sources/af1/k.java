package af1;

import com.tencent.live2.V2TXLiveDef;

/* loaded from: classes14.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f2851d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f2852e;

    /* renamed from: f */
    public final /* synthetic */ int f2853f;

    /* renamed from: g */
    public final /* synthetic */ int f2854g;

    /* renamed from: h */
    public final /* synthetic */ int f2855h;

    /* renamed from: i */
    public final /* synthetic */ ze.f f2856i;

    public k(s sVar, byte[] bArr, int i16, int i17, int i18, ze.f fVar) {
        this.f2851d = sVar;
        this.f2852e = bArr;
        this.f2853f = i16;
        this.f2854g = i17;
        this.f2855h = i18;
        this.f2856i = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f2851d;
        sVar.getClass();
        V2TXLiveDef.V2TXLiveVideoFrame v2TXLiveVideoFrame = new V2TXLiveDef.V2TXLiveVideoFrame();
        v2TXLiveVideoFrame.pixelFormat = V2TXLiveDef.V2TXLivePixelFormat.V2TXLivePixelFormatI420;
        v2TXLiveVideoFrame.bufferType = V2TXLiveDef.V2TXLiveBufferType.V2TXLiveBufferTypeByteArray;
        v2TXLiveVideoFrame.data = this.f2852e;
        v2TXLiveVideoFrame.width = this.f2853f;
        v2TXLiveVideoFrame.height = this.f2854g;
        v2TXLiveVideoFrame.rotation = this.f2855h;
        sVar.f2872e.c(v2TXLiveVideoFrame);
        this.f2856i.h(f51.f.f225946a);
    }
}
