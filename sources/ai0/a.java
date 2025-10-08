package ai0;

import com.tencent.rtmp.ui.TXCloudVideoView;
import yh0.o;

/* loaded from: classes13.dex */
public abstract class a implements b {

    /* renamed from: e, reason: collision with root package name */
    public int f3625e;

    /* renamed from: f, reason: collision with root package name */
    public int f3626f;

    /* renamed from: g, reason: collision with root package name */
    public int f3627g;

    /* renamed from: i, reason: collision with root package name */
    public final o f3629i;

    /* renamed from: a, reason: collision with root package name */
    public int f3621a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f3622b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f3623c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f3624d = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3628h = false;

    /* renamed from: j, reason: collision with root package name */
    public TXCloudVideoView f3630j = null;

    public a(o oVar) {
        this.f3629i = null;
        this.f3629i = oVar;
    }

    public boolean a() {
        return getSurface() != null && getSurface().isValid();
    }

    @Override // ai0.b
    public void l(int i16, int i17) {
        if (i16 == this.f3621a && i17 == this.f3622b) {
            return;
        }
        this.f3621a = i16;
        this.f3622b = i17;
    }

    @Override // ai0.b
    public void release() {
    }

    @Override // ai0.b
    public void s(boolean z16) {
    }

    @Override // ai0.b
    public void setRenderMode(int i16) {
        this.f3626f = i16;
    }

    @Override // ai0.b
    public void setRenderRotation(int i16) {
        this.f3627g = i16;
    }

    @Override // ai0.b
    public boolean t(TXCloudVideoView tXCloudVideoView) {
        return true;
    }

    @Override // ai0.b
    public void u(TXCloudVideoView tXCloudVideoView) {
        this.f3630j = tXCloudVideoView;
    }

    @Override // ai0.b
    public void v(int i16, int i17) {
        if (this.f3623c == i16 && this.f3624d == i17) {
            return;
        }
        this.f3623c = i16;
        this.f3624d = i17;
    }
}
