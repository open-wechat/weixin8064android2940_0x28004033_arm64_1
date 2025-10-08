package p23;

import com.tencent.mm.plugin.magicbrush.u3;

/* loaded from: classes8.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f323933d;

    /* renamed from: e */
    public final /* synthetic */ int f323934e;

    /* renamed from: f */
    public final /* synthetic */ float[] f323935f;

    /* renamed from: g */
    public final /* synthetic */ float[] f323936g;

    /* renamed from: h */
    public final /* synthetic */ float[] f323937h;

    /* renamed from: i */
    public final /* synthetic */ float[] f323938i;

    public y0(a1 a1Var, int i16, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        this.f323933d = a1Var;
        this.f323934e = i16;
        this.f323935f = fArr;
        this.f323936g = fArr2;
        this.f323937h = fArr3;
        this.f323938i = fArr4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u3 u3Var;
        a1 a1Var = this.f323933d;
        String str = (String) a1Var.f323786i.get(Integer.valueOf(this.f323934e));
        if (str == null || (u3Var = (u3) ((oh5.l) a1Var.f323780c.invoke(str)).f319908e) == null) {
            return;
        }
        u3Var.e9(str, this.f323934e, this.f323935f, this.f323936g, this.f323937h, this.f323938i);
    }
}
