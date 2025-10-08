package ao2;

import ah0.v;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import mj0.n;

/* loaded from: classes3.dex */
public final class e implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ f f8250a;

    /* renamed from: b */
    public final /* synthetic */ f f8251b;

    public e(f fVar, f fVar2) {
        this.f8250a = fVar;
        this.f8251b = fVar2;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            if (!(!bitmap.isRecycled())) {
                bitmap = null;
            }
            if (bitmap != null) {
                f fVar = this.f8250a;
                m2.j(fVar.f8253b, "loaded, " + this.f8251b.f8252a, null);
                v.V(new d(fVar, bitmap));
            }
        }
    }
}
