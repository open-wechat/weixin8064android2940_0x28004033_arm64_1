package rv2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes6.dex */
public class i0 implements xu0.h {
    public i0(k0 k0Var) {
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        if (bVar == null || bVar.f439715d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameHaowanRecycleView", "load thumb:%s, from:%d", str, Integer.valueOf(bVar.f439713b));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
