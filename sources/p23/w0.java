package p23;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f323920d;

    /* renamed from: e */
    public final /* synthetic */ int f323921e;

    /* renamed from: f */
    public final /* synthetic */ int f323922f;

    /* renamed from: g */
    public final /* synthetic */ int f323923g;

    /* renamed from: h */
    public final /* synthetic */ int f323924h;

    /* renamed from: i */
    public final /* synthetic */ int f323925i;

    /* renamed from: m */
    public final /* synthetic */ int f323926m;

    public w0(a1 a1Var, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f323920d = a1Var;
        this.f323921e = i16;
        this.f323922f = i17;
        this.f323923g = i18;
        this.f323924h = i19;
        this.f323925i = i26;
        this.f323926m = i27;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a1 a1Var = this.f323920d;
        String str = (String) a1Var.f323786i.get(Integer.valueOf(this.f323921e));
        if (str == null) {
            return;
        }
        u3 u3Var = (u3) ((oh5.l) a1Var.f323780c.invoke(str)).f319908e;
        if (u3Var != null) {
            u3Var.w8(str, this.f323921e, this.f323922f, this.f323923g, this.f323924h, this.f323925i, this.f323926m);
        }
        m2.j("MagicBrushPublicService", "onCanvasViewCreated ipc cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }
}
