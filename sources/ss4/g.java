package ss4;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class g extends f65.d {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f358802d;

    /* renamed from: e, reason: collision with root package name */
    public final String f358803e;

    public g(String str) {
        q3 q3Var = new q3(str);
        this.f358802d = q3Var;
        this.f358803e = q3Var.getSerialTag();
    }

    @Override // f65.d
    public void a(Runnable runnable) {
        this.f358802d.post(runnable);
    }

    @Override // f65.d
    public void b(Runnable runnable, long j16) {
        this.f358802d.postDelayed(runnable, j16);
    }

    @Override // f65.d
    public void c() {
        this.f358802d.removeCallbacksAndMessages(null);
    }

    @Override // f65.d
    public String d() {
        return this.f358803e;
    }
}
