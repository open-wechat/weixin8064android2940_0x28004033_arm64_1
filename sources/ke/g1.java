package ke;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes5.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SkylineRuntime f288609d;

    public g1(SkylineRuntime skylineRuntime) {
        this.f288609d = skylineRuntime;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("SkylinePreloader", this.f288609d + " hello task runner", null);
    }
}
