package kd;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.utils.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import di5.l;
import oh5.f0;

/* loaded from: classes8.dex */
public final class b implements c0 {

    /* renamed from: a */
    public final /* synthetic */ l f288412a;

    public b(c cVar, l lVar) {
        this.f288412a = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public final void a(String str) {
        f0 f0Var;
        m2.j("MicroMsg.LogoCaptureDelegate", "loadIcon, localPath: " + str, null);
        Bitmap bitmapD0 = x.d0(str);
        l lVar = this.f288412a;
        if (bitmapD0 != null) {
            lVar.invoke(x.S(bitmapD0, 3));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            lVar.invoke(null);
        }
    }
}
