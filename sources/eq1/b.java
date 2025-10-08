package eq1;

import com.tencent.mm.plugin.crashfix.jni.BitmapReleaseImmediately;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import cq1.d;
import dq1.f;
import iw1.d0;

/* loaded from: classes6.dex */
public class b implements f {
    @Override // dq1.f
    public boolean a(int i16) {
        return pg.a.g(d0.clicfg_bitmap_recycle_release_native_v2, true) && a3.q() && i16 >= 26 && i16 <= 30;
    }

    @Override // dq1.f
    public boolean b() {
        d.f205265a = new a(this);
        try {
            BitmapReleaseImmediately.work();
            m2.j("MicroMsg.BitmapReleaseX", "work succ", null);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.BitmapReleaseX", "work error", null);
            m2.n("MicroMsg.BitmapReleaseX", e16, "", new Object[0]);
            return false;
        }
    }
}
