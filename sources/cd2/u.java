package cd2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import dz0.w6;
import java.lang.ref.WeakReference;
import pp2.f5;
import s00.x0;
import v52.p3;
import wq4.s12;

/* loaded from: classes9.dex */
public final class u extends s44.o0 {

    /* renamed from: c */
    public int f23023c;

    /* renamed from: d */
    public WeakReference f23024d;

    /* renamed from: e */
    public s12 f23025e;

    /* renamed from: f */
    public e64.e0 f23026f;

    /* renamed from: g */
    public final /* synthetic */ v f23027g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, v vVar) {
        super(str);
        this.f23027g = vVar;
        this.f23023c = 1;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        kotlin.jvm.internal.o.g(context, "context");
        e64.e0 e0Var = this.f23026f;
        if (e0Var == null || !kotlin.jvm.internal.o.b(this.f351847b.f219189d, "18")) {
            return false;
        }
        String strLc = ((w6) ((f5) bv4.n0.c(f5.class))).lc(11, 8, 65);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        p3.f378610a.i(0, new Intent(), e0Var.f219070d, ah0.v.Y(e0Var.f219073g), e0Var.f219072f, strLc, "");
        return true;
    }

    @Override // s44.o0
    public CharSequence i() {
        s12 s12Var = this.f23025e;
        String string = s12Var != null ? s12Var.getString(4) : null;
        return string == null ? "" : string;
    }

    @Override // s44.o0
    public boolean j() {
        return true;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        super.m(str, j0Var);
        if (j0Var == null) {
            return;
        }
        if (!kotlin.jvm.internal.o.b(j0Var.f219189d, "18")) {
            m2.j("MicroMsg.Finder3rdLiveStatusService", "jumpInfo type check fail,type:" + j0Var.f219189d, null);
            return;
        }
        byte[] bArrDecode = Base64.decode(j0Var.f219192g, 0);
        e64.e0 e0Var = new e64.e0();
        e0Var.parseFrom(bArrDecode);
        this.f23026f = e0Var;
        v vVar = this.f23027g;
        if (vVar.f23029e.containsKey(e0Var.f219073g)) {
            this.f23025e = (s12) vVar.f23029e.get(e0Var.f219073g);
            r();
            return;
        }
        m2.j("MicroMsg.Finder3rdLiveStatusService", "start cgi to get finderinfo,live id:" + e0Var.f219073g, null);
        bv4.m mVarC = bv4.n0.c(m00.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        m00.h0 h0Var = (m00.h0) mVarC;
        String str2 = e0Var.f219071e;
        String username = e0Var.f219072f;
        kotlin.jvm.internal.o.f(username, "username");
        String export_id = e0Var.f219070d;
        kotlin.jvm.internal.o.f(export_id, "export_id");
        m00.h0.M9(h0Var, 0L, str2, 65, 2, username, true, null, null, 0L, null, false, false, export_id, null, 0, null, 53184, null).j().s(new t(e0Var, vVar, this));
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(container, "container");
        r();
        ImageView imageView = new ImageView(container.getContext());
        s(imageView);
        container.addView(imageView);
        container.setVisibility(0);
        this.f23024d = new WeakReference(imageView);
        return true;
    }

    public final void r() {
        String string;
        s12 s12Var = this.f23025e;
        if (s12Var == null || (string = s12Var.getString(0)) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0.g9((x0) mVarC, x8.E1(string), false, null, new s(this), 0, null, null, null, 246, null);
    }

    public final void s(ImageView imageView) throws Resources.NotFoundException {
        Drawable drawable;
        if (this.f23023c == 2) {
            drawable = a3.f181960a.getResources().getDrawable(R.raw.finder_live_icon);
            gk.f(drawable, -1);
        } else {
            drawable = a3.f181960a.getResources().getDrawable(R.raw.finder_live_icon);
        }
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }
}
