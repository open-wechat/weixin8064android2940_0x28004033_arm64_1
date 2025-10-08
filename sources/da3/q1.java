package da3;

import android.graphics.Bitmap;
import com.tencent.mm.ui.oj;
import wq4.q84;

/* loaded from: classes9.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public ia3.a f209507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f209508e;

    public q1(r1 r1Var, ia3.a aVar) {
        this.f209508e = r1Var;
        this.f209507d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ia3.a aVar;
        q84 q84Var = new q84();
        ia3.a aVar2 = this.f209507d;
        q84Var.f408099d = aVar2.field_songMediaId;
        String str = aVar2.field_songAlbumUrl;
        q84Var.f408104i = str;
        q84Var.f408106m = aVar2.field_songAlbumType;
        q84Var.f408102g = str;
        Bitmap bitmapS = ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).s(q84Var);
        if (bitmapS != null) {
            Bitmap bitmapS2 = com.tencent.mm.sdk.platformtools.x.S(bitmapS, 10);
            ia3.a aVar3 = this.f209507d;
            r1 r1Var = this.f209508e;
            r1Var.c(aVar3, bitmapS2);
            int[] iArrC = oj.c(bitmapS2, 4, 4);
            ia3.a aVar4 = this.f209507d;
            if (!(aVar4.field_songBgColor == iArrC[0] && aVar4.field_songLyricColor == iArrC[1])) {
                this.f209507d = o2.da().S0(this.f209507d.field_musicId, iArrC[0], iArrC[1]);
            }
            p1 p1Var = r1Var.f209513b;
            if (p1Var == null || (aVar = this.f209507d) == null) {
                return;
            }
            ((com.tencent.mm.plugin.music.ui.w) p1Var).d(aVar, iArrC);
        }
    }
}
