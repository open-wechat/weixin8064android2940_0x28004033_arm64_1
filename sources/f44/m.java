package f44;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import wq4.kh4;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f225891d;

    /* renamed from: e */
    public final /* synthetic */ n f225892e;

    /* renamed from: f */
    public final /* synthetic */ g44.b f225893f;

    /* renamed from: g */
    public final /* synthetic */ kh4 f225894g;

    public m(String str, n nVar, g44.b bVar, kh4 kh4Var) {
        this.f225891d = str;
        this.f225892e = nVar;
        this.f225893f = bVar;
        this.f225894g = kh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f225891d;
        Bitmap bitmapH = x.H(str, 512, 512);
        n nVar = this.f225892e;
        g44.b bVar = this.f225893f;
        if (bitmapH == null) {
            bVar.f236045e.post(new l(nVar, bVar, this.f225894g));
            return;
        }
        m2.j(nVar.f225895b, "use cover path: " + str, null);
        bVar.f236045e.post(new k(bVar, bitmapH));
    }
}
