package q23;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes8.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f332610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f332611g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f332612h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f332613i;

    public k0(b1 b1Var, int i16, int i17, long j16, List list, int i18) {
        this.f332608d = b1Var;
        this.f332609e = i16;
        this.f332610f = i17;
        this.f332611g = j16;
        this.f332612h = list;
        this.f332613i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        b1 b1Var = this.f332608d;
        MagicBrush magicBrush = b1Var.f332567r;
        if (magicBrush != null) {
            int i16 = this.f332609e;
            int i17 = this.f332610f;
            long j16 = this.f332611g;
            List list = this.f332612h;
            int i18 = this.f332613i;
            magicBrush.g(i18, i18, b1Var.f332573x.c(i16, i17, j16, list, magicBrush.f30018b.device_pixel_ratio_), b1Var.f332573x.f30072c);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(b1Var.L, "post canvas touch event without magicbrush??", null);
        }
    }
}
