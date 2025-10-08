package fx1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.h0;
import java.lang.ref.WeakReference;
import mx1.k;
import wq4.q96;
import wq4.xv2;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: d */
    public static volatile a f233978d;

    /* renamed from: c */
    public WeakReference f233981c = null;

    /* renamed from: a */
    public final c f233979a = new kx1.b();

    /* renamed from: b */
    public final e f233980b = new k();

    public a() {
        gx1.a aVar = gx1.b.f256774a;
        if (b.o()) {
            aVar.a(0, -1L);
            aVar.a(1, -1L);
        }
        jx1.c.d();
        lx1.c.a();
        ay1.c.g();
        m2.j("HABBYGE-MALI.ActivityBundleDao", "ActivityBundleDao reset", null);
        if (b.o()) {
            gx1.c.d("hell_ac_ble_mmkv_key", new byte[0]);
        }
        try {
            gx1.c.d("mmkv_key_page_se_dao", new byte[0]);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.PageStateDao", e16, "PageStateDao writeBack", new Object[0]);
        }
    }

    public static a a() {
        if (f233978d == null) {
            synchronized (a.class) {
                if (f233978d == null) {
                    f233978d = new a();
                }
            }
        }
        return f233978d;
    }

    public void b(xv2 xv2Var) {
        k kVar = (k) this.f233980b;
        kVar.getClass();
        q96 q96Var = xv2Var.f414660d;
        String str = xv2Var.f414661e;
        int i16 = xv2Var.f414663g;
        long j16 = xv2Var.f414662f;
        if (q96Var == null || TextUtils.isEmpty(q96Var.f408147d)) {
            m2.j("HABBYGE-MALI.FragmentMonitor", "_onFragmentPause, Biz", null);
            h0 h0Var = kVar.f307494b;
            if (h0Var != null) {
                ((ex1.d) h0Var).a("Biz", str, i16, j16);
                return;
            }
            return;
        }
        m2.j("HABBYGE-MALI.FragmentMonitor", "_onPause: %s, %s", q96Var.f408147d, str);
        jx1.c.d().i(q96Var.f408147d, str, i16);
        if (str.equals("com.tencent.mm.ui.MoreTabUI")) {
            m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, _onPause-1", null);
            nx1.c cVarC = nx1.c.c();
            int i17 = cVarC.f315095b;
            if (i17 == 1 || i17 == -1) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, _onPause-2", null);
            } else if (i17 == 0) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "StoryGalleryView, _onPause", null);
                cVarC.f315095b = -1;
                h0 h0Var2 = kVar.f307494b;
                if (h0Var2 != null) {
                    ((ex1.d) h0Var2).c(3, j16);
                    return;
                }
                return;
            }
        }
        h0 h0Var3 = kVar.f307494b;
        if (h0Var3 != null) {
            ((ex1.d) h0Var3).a(q96Var.f408147d, str, i16, j16);
        }
    }
}
