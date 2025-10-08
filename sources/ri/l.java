package ri;

import android.os.Handler;
import android.view.FrameMetrics;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class l implements qi.c {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f346058a = new Handler(vi.g.b().getLooper());

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f346059b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f346060c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f346061d;

    public l(m mVar, e eVar) {
        this.f346061d = mVar;
    }

    @Override // qi.c
    public void a(String str, FrameMetrics frameMetrics, float f16, float f17) {
        this.f346058a.post(new k(this, str, frameMetrics, f16, f17));
    }
}
