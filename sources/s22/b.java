package s22;

import ah0.v;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import wq4.gm6;
import wq4.vr2;
import wq4.w30;
import wq4.wt2;
import wq4.z04;
import z12.g;

/* loaded from: classes2.dex */
public final class b extends g {

    /* renamed from: f */
    public final vr2 f351492f;

    /* renamed from: g */
    public final oh5.g f351493g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity, vr2 vr2Var) {
        super(activity);
        o.g(activity, "activity");
        this.f351492f = vr2Var;
        this.f351493g = h.a(new a(this));
    }

    @Override // z12.g
    public boolean m() {
        wt2 wt2VarZ = z();
        if (((wt2VarZ != null ? wt2VarZ.getInteger(5) : 0) & 1) == 0) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((n) a20.R6).getValue()).p()).intValue() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // z12.g
    public void p() {
        gm6 gm6Var;
        w30 w30Var;
        gm6 gm6Var2;
        w30 w30Var2;
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        wt2 wt2VarZ = z();
        String str = null;
        String str2 = (wt2VarZ == null || (gm6Var2 = (gm6) wt2VarZ.getCustom(1)) == null || (w30Var2 = gm6Var2.f400054g) == null) ? null : w30Var2.f413113d;
        if (str2 == null) {
            str2 = "";
        }
        long jW = w();
        wt2 wt2VarZ2 = z();
        if (wt2VarZ2 != null && (gm6Var = (gm6) wt2VarZ2.getCustom(1)) != null && (w30Var = gm6Var.f400054g) != null) {
            str = w30Var.f413116g;
        }
        r7.K(r7Var, mMActivity, str2, 18, jW, str == null ? "" : str, x(), null, 195, null, null, null, y(), 1792, null);
    }

    @Override // z12.g
    public void r() {
        gm6 gm6Var;
        w30 w30Var;
        gm6 gm6Var2;
        w30 w30Var2;
        r7 r7Var = r7.f97042a;
        AppCompatActivity appCompatActivity = this.f441035d;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) appCompatActivity;
        wt2 wt2VarZ = z();
        String str = null;
        String str2 = (wt2VarZ == null || (gm6Var2 = (gm6) wt2VarZ.getCustom(1)) == null || (w30Var2 = gm6Var2.f400054g) == null) ? null : w30Var2.f413113d;
        if (str2 == null) {
            str2 = "";
        }
        long jW = w();
        wt2 wt2VarZ2 = z();
        if (wt2VarZ2 != null && (gm6Var = (gm6) wt2VarZ2.getCustom(1)) != null && (w30Var = gm6Var.f400054g) != null) {
            str = w30Var.f413116g;
        }
        r7.L(r7Var, mMActivity, str2, 18, jW, str == null ? "" : str, x(), null, 195, null, null, null, y(), 1792, null);
    }

    public final long w() {
        gm6 gm6Var;
        w30 w30Var;
        wt2 wt2VarZ = z();
        if (wt2VarZ == null || (gm6Var = (gm6) wt2VarZ.getCustom(1)) == null || (w30Var = gm6Var.f400054g) == null) {
            return 0L;
        }
        return w30Var.f413114e;
    }

    public final String x() throws Resources.NotFoundException {
        String string = this.f441035d.getResources().getString(R.string.f8i, w2.o((int) w(), false));
        o.f(string, "getString(...)");
        return string;
    }

    public final z04 y() {
        gm6 gm6Var;
        z04 z04Var = new z04();
        vr2 vr2Var = this.f351492f;
        int i16 = 0;
        z04Var.set(0, v.t(vr2Var != null ? vr2Var.getLong(1) : 0L));
        wt2 wt2VarZ = z();
        if (wt2VarZ != null && (gm6Var = (gm6) wt2VarZ.getCustom(1)) != null) {
            i16 = gm6Var.f400052e;
        }
        z04Var.set(1, Integer.valueOf(i16));
        return z04Var;
    }

    public final wt2 z() {
        return (wt2) ((n) this.f351493g).getValue();
    }
}
