package tw4;

import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f367801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f367802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f367803f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f367804g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f367805h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f367806i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MultiTouchImageView f367807m;

    public t8(MultiTouchImageView multiTouchImageView, float f16, long j16, float f17, float f18, float f19, float f26) {
        this.f367807m = multiTouchImageView;
        this.f367801d = f16;
        this.f367802e = j16;
        this.f367803f = f17;
        this.f367804g = f18;
        this.f367805h = f19;
        this.f367806i = f26;
    }

    @Override // java.lang.Runnable
    public void run() {
        float fCurrentTimeMillis = System.currentTimeMillis() - this.f367802e;
        float f16 = this.f367801d;
        float fMin = Math.min(f16, fCurrentTimeMillis);
        float f17 = this.f367803f + (this.f367804g * fMin);
        float f18 = this.f367805h;
        float f19 = this.f367806i;
        MultiTouchImageView multiTouchImageView = this.f367807m;
        multiTouchImageView.a(f17, f18, f19);
        multiTouchImageView.h();
        if (fMin < f16) {
            multiTouchImageView.V.post(this);
        }
    }
}
