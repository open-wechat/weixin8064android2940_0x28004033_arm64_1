package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class e implements f0 {

    /* renamed from: a */
    public final int f303122a;

    /* renamed from: b */
    public final List f303123b;

    public e(int i16, List list) {
        this.f303122a = i16;
        if (!c(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.h(null, MimeTypes.APPLICATION_CEA608, 0, null, null));
        }
        this.f303123b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final y a(e0 e0Var) {
        int i16;
        String str;
        boolean zC = c(32);
        List list = this.f303123b;
        if (zC) {
            return new y(list);
        }
        j9.p pVar = new j9.p(e0Var.f303126c);
        ArrayList arrayList = list;
        while (pVar.f278623c - pVar.f278622b > 0) {
            int iM = pVar.m();
            int iM2 = pVar.f278622b + pVar.m();
            if (iM == 134) {
                arrayList = new ArrayList();
                int iM3 = pVar.m() & 31;
                for (int i17 = 0; i17 < iM3; i17++) {
                    String strK = pVar.k(3);
                    int iM4 = pVar.m();
                    if ((iM4 & 128) != 0) {
                        i16 = iM4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        i16 = 1;
                        str = MimeTypes.APPLICATION_CEA608;
                    }
                    arrayList.add(Format.i(null, str, null, -1, 0, strK, i16, null, Database.DictDefaultMatchValue, Collections.emptyList()));
                    pVar.x(2);
                }
            }
            pVar.w(iM2);
            arrayList = arrayList;
        }
        return new y(arrayList);
    }

    public h0 b(int i16, e0 e0Var) {
        if (i16 == 2) {
            return new t(new j());
        }
        if (i16 == 3 || i16 == 4) {
            return new t(new r(e0Var.f303124a));
        }
        if (i16 == 15) {
            if (c(2)) {
                return null;
            }
            return new t(new d(false, e0Var.f303124a));
        }
        if (i16 == 21) {
            return new t(new q());
        }
        if (i16 == 27) {
            if (c(4)) {
                return null;
            }
            return new t(new n(a(e0Var), c(1), c(8)));
        }
        if (i16 == 36) {
            return new t(new p(a(e0Var)));
        }
        if (i16 == 89) {
            return new t(new g(e0Var.f303125b));
        }
        if (i16 != 138) {
            if (i16 != 129) {
                if (i16 != 130) {
                    if (i16 == 134) {
                        if (c(16)) {
                            return null;
                        }
                        return new x(new z());
                    }
                    if (i16 != 135) {
                        return null;
                    }
                }
            }
            return new t(new b(e0Var.f303124a));
        }
        return new t(new f(e0Var.f303124a));
    }

    public final boolean c(int i16) {
        return (i16 & this.f303122a) != 0;
    }
}
