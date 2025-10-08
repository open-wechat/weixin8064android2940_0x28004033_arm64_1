package ff;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f228471d;

    /* renamed from: e, reason: collision with root package name */
    public int f228472e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f228473f;

    public c1(i0 i0Var) {
        this.f228473f = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f228472e + 1;
        this.f228472e = i16;
        m2.j("MicroMsg.SameLayer.LivePusherPluginHandler", "[CheckRotateTask] number:%s, angle:%s", Integer.valueOf(i16), Integer.valueOf(this.f228471d));
        i0 i0Var = this.f228473f;
        int iY = i0Var.y();
        if (iY == this.f228471d) {
            i0Var.z(iY);
        } else if (this.f228472e < 8) {
            i0Var.f228523z.postDelayed(this, 250L);
        }
    }
}
