package kp2;

import com.tencent.mm.plugin.finder.widget.record.MarqueeTextView;

/* loaded from: classes12.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f293477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f293478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MarqueeTextView f293479f;

    public a(MarqueeTextView marqueeTextView, int i16, int i17) {
        this.f293479f = marqueeTextView;
        this.f293477d = i16;
        this.f293478e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        MarqueeTextView marqueeTextView = this.f293479f;
        marqueeTextView.f128772d.startScroll(marqueeTextView.f128774f, 0, this.f293477d, 0, this.f293478e);
        marqueeTextView.invalidate();
        marqueeTextView.f128775g = false;
    }
}
