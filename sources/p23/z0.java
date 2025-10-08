package p23;

import com.tencent.mm.plugin.magicbrush.u3;

/* loaded from: classes8.dex */
public final class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f323940d;

    /* renamed from: e */
    public final /* synthetic */ int f323941e;

    /* renamed from: f */
    public final /* synthetic */ int f323942f;

    /* renamed from: g */
    public final /* synthetic */ int f323943g;

    /* renamed from: h */
    public final /* synthetic */ int f323944h;

    /* renamed from: i */
    public final /* synthetic */ int f323945i;

    /* renamed from: m */
    public final /* synthetic */ int f323946m;

    public z0(a1 a1Var, int i16, int i17, int i18, int i19, int i26, int i27) {
        this.f323940d = a1Var;
        this.f323941e = i16;
        this.f323942f = i17;
        this.f323943g = i18;
        this.f323944h = i19;
        this.f323945i = i26;
        this.f323946m = i27;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u3 u3Var;
        a1 a1Var = this.f323940d;
        String str = (String) a1Var.f323786i.get(Integer.valueOf(this.f323941e));
        if (str == null || (u3Var = (u3) ((oh5.l) a1Var.f323780c.invoke(str)).f319908e) == null) {
            return;
        }
        u3Var.Af(str, this.f323941e, this.f323942f, this.f323943g, this.f323944h, this.f323945i, this.f323946m);
    }
}
