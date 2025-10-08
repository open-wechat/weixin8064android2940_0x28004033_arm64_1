package qg3;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import rt.a0;
import rt.c0;
import rt.e0;

/* loaded from: classes7.dex */
public class h implements p1 {

    /* renamed from: d */
    public final Bitmap f336920d;

    /* renamed from: e */
    public final rj.j f336921e;

    public h(i iVar) {
        this.f336920d = null;
        try {
            this.f336920d = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
        } catch (IOException e16) {
            m2.n("MicroMsg.Facing.SubCorePwdGroup", e16, "", new Object[0]);
        }
        this.f336921e = new mn0.h(15, h.class);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f336920d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        if (t1Var instanceof e0) {
            ((w) ((a0) n0.c(a0.class))).getClass();
            b1.da().a((e0) t1Var);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        rj.j jVar = this.f336921e;
        WeakReference weakReference = (WeakReference) ((mn0.h) jVar).get(str);
        Bitmap bitmap = this.f336920d;
        if (weakReference != null && weakReference.get() != null && !((Bitmap) weakReference.get()).isRecycled() && weakReference.get() == bitmap) {
            return (Bitmap) weakReference.get();
        }
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null || bitmapA.isRecycled()) {
            return bitmap;
        }
        ((mn0.h) jVar).j(str, new WeakReference(bitmapA));
        return bitmapA;
    }
}
