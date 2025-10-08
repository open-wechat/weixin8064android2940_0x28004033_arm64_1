package fs4;

import com.tencent.mm.cache.ArtistCacheManager;
import java.util.Iterator;
import java.util.Stack;
import vj.k6;
import vj.y7;

/* loaded from: classes13.dex */
public class n implements y7 {

    /* renamed from: a */
    public final qq4.q f233265a;

    public n(qq4.q qVar) {
        this.f233265a = qVar;
    }

    public int a() {
        ul.e eVar = (ul.e) ArtistCacheManager.a().c(gk.a.DOODLE);
        if (eVar == null) {
            return 0;
        }
        return eVar.T(true);
    }

    public int b() {
        ul.g gVar = (ul.g) ArtistCacheManager.a().c(gk.a.EMOJI_AND_TEXT);
        if (gVar == null) {
            return 0;
        }
        return gVar.c(true)[0];
    }

    public int c() {
        ul.s sVar = (ul.s) ArtistCacheManager.a().c(gk.a.MOSAIC);
        if (sVar == null) {
            return 0;
        }
        return sVar.T(true);
    }

    public int d() {
        ul.e eVar = (ul.e) ArtistCacheManager.a().c(gk.a.DOODLE);
        if (eVar == null) {
            return 0;
        }
        int[] iArr = x65.c.D;
        int[] iArr2 = new int[8];
        Stack stack = eVar.f373950d;
        if (stack != null) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                gf0.d dVar = (gf0.d) it.next();
                int[] iArr3 = x65.c.D;
                int i16 = 0;
                while (true) {
                    if (i16 >= 8) {
                        break;
                    }
                    if (dVar.f237904e == iArr3[i16]) {
                        iArr2[i16] = iArr2[i16] + 1;
                        break;
                    }
                    i16++;
                }
            }
        }
        int i17 = 0;
        for (int i18 = 0; i18 < 8; i18++) {
            if (iArr2[i18] > 0) {
                i17++;
            }
        }
        return i17;
    }

    public int e() {
        ul.g gVar = (ul.g) ArtistCacheManager.a().c(gk.a.EMOJI_AND_TEXT);
        if (gVar == null) {
            return 0;
        }
        return gVar.c(true)[1];
    }

    public int f() {
        ul.e eVar = (ul.e) ArtistCacheManager.a().c(gk.a.DOODLE);
        int i16 = eVar != null ? 0 + eVar.f373952f : 0;
        ul.s sVar = (ul.s) ArtistCacheManager.a().c(gk.a.MOSAIC);
        return sVar != null ? i16 + sVar.f373971g : i16;
    }

    public boolean g() {
        ul.e eVar = (ul.e) ArtistCacheManager.a().c(gk.a.DOODLE);
        ul.s sVar = (ul.s) ArtistCacheManager.a().c(gk.a.MOSAIC);
        ul.d dVar = (ul.d) ArtistCacheManager.a().c(gk.a.CROP_PHOTO);
        ul.g gVar = (ul.g) ArtistCacheManager.a().c(gk.a.EMOJI_AND_TEXT);
        return (eVar != null && eVar.T(true) > 0) || (sVar != null && sVar.T(true) > 0) || ((gVar != null && gVar.T(true) > 0) || (dVar != null && dVar.T(true) > 0));
    }

    public boolean h() {
        gk.b bVarD = ((qq4.n) this.f233265a).d(k6.CROP_PHOTO);
        return (bVarD == null || bVarD.m() != gk.a.CROP_PHOTO || ((gk.u) bVarD).i() == 0.0f) ? false : true;
    }
}
