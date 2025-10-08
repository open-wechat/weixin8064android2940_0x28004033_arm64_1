package hp2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f264262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f264263e;

    public s(t tVar, ArrayList arrayList) {
        this.f264262d = tVar;
        this.f264263e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str;
        t tVar = this.f264262d;
        ArrayList arrayList = tVar.f264267s;
        if (arrayList != null) {
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str2 = (String) obj;
                boolean z16 = i16 == 0;
                ArrayList arrayList2 = this.f264263e;
                String strE = (arrayList2 == null || arrayList2.size() <= i16 || x8.K0((String) arrayList2.get(i16))) ? im2.q.f271016a.e(str2, null) : (String) arrayList2.get(i16);
                ArrayList arrayList3 = tVar.f264270v;
                String strE2 = (arrayList3 == null || (str = (String) ph5.n0.Y(arrayList3, i16)) == null) ? null : im2.q.f271016a.e(str, null);
                if (!x8.K0(strE)) {
                    Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(strE, null);
                    Bitmap bitmapF2 = com.tencent.mm.sdk.platformtools.x.F(strE2, null);
                    tVar.f264269u.add(strE);
                    if (strE2 != null && bitmapF2 != null) {
                        tVar.f264271w.add(strE2);
                    }
                    if (bitmapF != null) {
                        ah0.v.V(new r(i16, z16, tVar, bitmapF));
                    }
                }
                ArrayList arrayList4 = tVar.f264267s;
                if (i16 == (arrayList4 != null ? arrayList4.size() : 0) - 1) {
                    tVar.j();
                }
                i16 = i17;
            }
        }
    }
}
