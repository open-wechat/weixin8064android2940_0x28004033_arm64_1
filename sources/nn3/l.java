package nn3;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import com.tencent.mm.vfs.w6;
import sn0.g0;

/* loaded from: classes10.dex */
public final class l extends p {
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a0  */
    @Override // nn3.p, nn3.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(xm3.o r29, nn3.z r30) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nn3.l.a(xm3.o, nn3.z):void");
    }

    public final void c(long j16, String str, s sVar, boolean z16) {
        int i16 = sVar.f312885a;
        if (i16 == 2) {
            sVar.f312890f = 0;
            String strB = m.f312879a.b(g0.U0.n(str, j16));
            if (strB == null) {
                strB = "";
            }
            sVar.f312886b = strB;
        } else if (i16 == 1) {
            sVar.f312890f = z16 ? 1 : 0;
        }
        String str2 = sVar.f312886b;
        Point point = null;
        if (!(str2 == null || str2.length() == 0) && w6.k(str2)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.d(str2, options);
            point = new Point(options.outWidth, options.outHeight);
        }
        sVar.f312887c = point;
        m.a(sVar, j16, str, sVar.f312890f);
    }

    @Override // nn3.p, nn3.a0
    public String name() {
        return "MicroMsg.AiScanChatImageStrategy";
    }
}
