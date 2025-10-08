package tw4;

import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes13.dex */
public class da implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ float f367604d;

    /* renamed from: e */
    public final /* synthetic */ long f367605e;

    /* renamed from: f */
    public final /* synthetic */ float f367606f;

    /* renamed from: g */
    public final /* synthetic */ float f367607g;

    /* renamed from: h */
    public final /* synthetic */ float f367608h;

    /* renamed from: i */
    public final /* synthetic */ float f367609i;

    /* renamed from: m */
    public final /* synthetic */ WxImageView f367610m;

    public da(WxImageView wxImageView, float f16, long j16, float f17, float f18, float f19, float f26) {
        this.f367610m = wxImageView;
        this.f367604d = f16;
        this.f367605e = j16;
        this.f367606f = f17;
        this.f367607g = f18;
        this.f367608h = f19;
        this.f367609i = f26;
    }

    @Override // java.lang.Runnable
    public void run() {
        float fCurrentTimeMillis = System.currentTimeMillis() - this.f367605e;
        float f16 = this.f367604d;
        float fMin = Math.min(f16, fCurrentTimeMillis);
        float f17 = this.f367606f + (this.f367607g * fMin);
        float f18 = this.f367608h;
        float f19 = this.f367609i;
        WxImageView wxImageView = this.f367610m;
        wxImageView.a(f17, f18, f19);
        if (fMin < f16) {
            wxImageView.f186146p0.post(this);
        }
    }
}
