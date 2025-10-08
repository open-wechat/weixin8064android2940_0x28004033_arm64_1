package hd3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.booter.notification.h0;
import com.tencent.mm.booter.notification.x;
import nt0.n8;
import nt0.w7;

@cv4.b
/* loaded from: classes13.dex */
public class p extends w {

    /* renamed from: d */
    public volatile k f260696d = null;

    /* renamed from: e */
    public volatile o f260697e = null;

    public static p aa() {
        return (p) n0.c(p.class);
    }

    public static com.tencent.mm.plugin.notification.ui.a da(int i16) {
        if (i16 == 2 && aa().ga() != null) {
            return aa().ga().f143615b;
        }
        if (i16 != 1 || aa().fa() == null) {
            return null;
        }
        return aa().fa().f143615b;
    }

    public k fa() {
        if (this.f260696d == null) {
            synchronized (this) {
                if (this.f260696d == null) {
                    this.f260696d = new k();
                }
            }
        }
        return this.f260696d;
    }

    public o ga() {
        if (this.f260697e == null) {
            synchronized (this) {
                if (this.f260697e == null) {
                    this.f260697e = new o();
                }
            }
        }
        return this.f260697e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        w7 w7VarF = n8.f();
        int iB = ho.l.b();
        ((x) w7VarF).getClass();
        h0.d(iB);
        ((x) n8.f()).getClass();
        h0.c(false);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        ((x) n8.f()).getClass();
        h0.d(0);
        ((x) n8.f()).getClass();
        h0.c(true);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
    }
}
