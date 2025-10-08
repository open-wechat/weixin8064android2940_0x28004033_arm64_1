package fg;

import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f228859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f228860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228861f;

    public n(MBRuntime mBRuntime, int i16, boolean z16) {
        this.f228861f = mBRuntime;
        this.f228859d = i16;
        this.f228860e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MagicBrushView magicBrushViewFindOrNull = this.f228861f.getF30029m().findOrNull(this.f228859d);
        if (magicBrushViewFindOrNull != null) {
            magicBrushViewFindOrNull.setOpaque(!this.f228860e);
        }
    }
}
