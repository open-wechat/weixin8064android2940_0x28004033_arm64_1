package ri0;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f346139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f346140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j0 j0Var, Bitmap bitmap, boolean z16) {
        super(0);
        this.f346138d = j0Var;
        this.f346139e = bitmap;
        this.f346140f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346138d.f346182p;
        if (j1Var != null) {
            boolean z16 = this.f346140f;
            if (j1Var.f346189u) {
                z16 = !z16;
            }
            Bitmap bitmap = this.f346139e;
            if (bitmap != null) {
                s0 s0Var = j1Var.f346190v;
                if (s0Var == null) {
                    j1Var.f346190v = new s0(j1Var.f328711c, j1Var.f328712d, 0, 0, 12, null);
                } else {
                    s0Var.w(j1Var.f328711c, j1Var.f328712d);
                }
                j1Var.z(j1Var.f346190v, j1Var.f328711c, j1Var.f328712d);
                s0 s0Var2 = j1Var.f346190v;
                if (s0Var2 != null) {
                    s0Var2.x(bitmap, bitmap.getWidth(), bitmap.getHeight(), z16);
                }
                j1Var.A = true;
                StringBuilder sb6 = new StringBuilder("updateBlendConfig use renderBlend:");
                s0 s0Var3 = j1Var.f346190v;
                sb6.append(s0Var3 != null ? Integer.valueOf(s0Var3.hashCode()) : null);
                sb6.append(" config:");
                sb6.append(bitmap.hashCode());
                sb6.append(",flip:");
                sb6.append(z16);
                sb6.append('\n');
                j1Var.x(sb6.toString());
            } else {
                j1Var.A = false;
                s0 s0Var4 = j1Var.f346190v;
                if (s0Var4 != null) {
                    s0Var4.x(null, 0, 0, z16);
                }
                StringBuilder sb7 = new StringBuilder("updateBlendConfig not use renderBlend:");
                s0 s0Var5 = j1Var.f346190v;
                sb7.append(s0Var5 != null ? Integer.valueOf(s0Var5.hashCode()) : null);
                sb7.append('\n');
                j1Var.x(sb7.toString());
            }
        }
        return oh5.f0.f319900a;
    }
}
