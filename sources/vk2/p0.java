package vk2;

import android.graphics.Bitmap;
import dz0.d2;
import dz0.pa;
import java.io.IOException;

/* loaded from: classes.dex */
public final class p0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f383867a;

    public p0(us4.n nVar) {
        this.f383867a = nVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) throws IOException {
        oh5.f0 f0Var;
        Bitmap bitmap = (Bitmap) obj;
        us4.n nVar2 = this.f383867a;
        if (bitmap != null) {
            String strKa = ((d2) ((pa) bv4.n0.c(pa.class))).Ka();
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 80, Bitmap.CompressFormat.JPEG, strKa, false);
            nVar2.a(strKa);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            nVar2.a(null);
        }
    }
}
