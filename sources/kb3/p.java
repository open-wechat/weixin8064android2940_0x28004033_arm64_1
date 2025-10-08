package kb3;

import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;

/* loaded from: classes9.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f288240e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f288241f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f288242g;

    public p(MvTracksEditView mvTracksEditView, int i16, long j16, long j17) {
        this.f288239d = mvTracksEditView;
        this.f288240e = i16;
        this.f288241f = j16;
        this.f288242g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f288239d.d(this.f288240e, this.f288241f, this.f288242g, true);
    }
}
