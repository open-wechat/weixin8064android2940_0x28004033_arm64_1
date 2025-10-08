package cd2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b32.a1;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import dz0.w6;
import f12.y0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oe2.o1;
import oe2.p1;
import ph5.c1;
import pp2.f5;
import pp2.h4;
import pp2.qa;
import s00.x0;
import v52.f1;
import wq4.s12;
import wq4.zg0;
import wq4.zx3;
import yc2.m1;
import yc2.s1;
import yc2.u1;

/* loaded from: classes9.dex */
public final class i0 extends s44.o0 {

    /* renamed from: c */
    public s12 f22986c;

    /* renamed from: d */
    public int f22987d;

    /* renamed from: e */
    public WeakReference f22988e;

    /* renamed from: f */
    public final /* synthetic */ j0 f22989f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, j0 j0Var) {
        super(str);
        this.f22989f = j0Var;
        this.f22987d = 1;
    }

    @Override // s44.o0
    public boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        s12 s12Var = this.f22986c;
        if (s12Var == null) {
            return false;
        }
        Intent intent = new Intent();
        boolean zB = kotlin.jvm.internal.o.b(s12Var.getString(1), np2.c.e(context));
        intent.putExtra("finder_username", s12Var.getString(1));
        a1 a1Var = a1.f11528a;
        if (zB) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1Var.u(context, intent, 20, 2);
        } else {
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(20, 2, 32, intent);
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1Var.t(context, intent);
        }
        return true;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        boolean z16;
        kotlin.jvm.internal.o.g(context, "context");
        e64.j0 j0Var = this.f351847b;
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "2")) {
            return false;
        }
        Map mapC = da.c(j0Var.f219191f, "finderLive", null);
        if (mapC != null) {
            s12 s12VarM = h4.m("", mapC);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            long jY = ah0.v.Y(s12VarM.getString(2));
            long jY2 = ah0.v.Y(s12VarM.getString(0));
            String string = s12VarM.getString(1);
            u1 u1Var = u1.f434591n;
            m1 m1Var = m1.f434097d;
            qa.Le((qa) mVarC, jY, jY2, string, -1L, 0L, u1Var, "temp_16", null, 0, null, 384, null);
            m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("share_scene", String.valueOf(s12VarM.getInteger(44)));
            z16 = true;
            lVarArr[1] = new oh5.l("liveid", String.valueOf(s12VarM.getString(0)));
            String string2 = s12VarM.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            lVarArr[2] = new oh5.l("feedid", string2);
            ((y0) i0Var).fa(false, c1.h(lVarArr));
            if (x8.D0(np2.c.e(context), s12VarM.getString(1))) {
                Intent intent = new Intent();
                intent.putExtra("KEY_PARAMS_SOURCE_TYPE", s12VarM.getInteger(15));
                x0 x0Var = (x0) bv4.n0.c(x0.class);
                Context context2 = a3.f181960a;
                long jY3 = ah0.v.Y(s12VarM.getString(2));
                Long lValueOf = Long.valueOf(ah0.v.Y(s12VarM.getString(0)));
                String string3 = s12VarM.getString(12);
                ((v4) x0Var).Ta(intent, context2, jY3, lValueOf, string3 == null ? "" : string3, s12VarM.getString(4), "", "", "");
            } else {
                Intent intent2 = new Intent();
                String string4 = s12VarM.getString(16);
                if (string4 == null) {
                    string4 = "";
                }
                intent2.putExtra("key_enter_live_param_ecsource", string4);
                int i16 = xb5.z.f422320a;
                intent2.putExtra("KEY_ENTER_LIVE_PARAM_LIVE_EVENT_SOURCE", 3);
                zx3 zx3Var = new zx3();
                zx3Var.set(0, Long.valueOf(ah0.v.Y(s12VarM.getString(2))));
                zx3Var.set(1, Long.valueOf(ah0.v.Y(s12VarM.getString(0))));
                String string5 = s12VarM.getString(12);
                if (string5 == null) {
                    string5 = "";
                }
                zx3Var.set(2, string5);
                String string6 = s12VarM.getString(1);
                if (string6 == null) {
                    string6 = "";
                }
                zx3Var.set(3, string6);
                zx3Var.set(4, "");
                zx3Var.set(5, s12VarM.getString(4));
                zx3Var.set(6, null);
                zg0 zg0Var = new zg0();
                zg0Var.set(0, "");
                zg0Var.set(1, "");
                zg0Var.set(3, -1);
                zg0Var.set(4, -1);
                zg0Var.set(5, 1);
                zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
                Context context3 = a3.f181960a;
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                ((f1) e0Var).sa(context3, intent2, zx3Var, true, zg0Var, null);
            }
        } else {
            z16 = true;
        }
        return z16;
    }

    @Override // s44.o0
    public CharSequence f() {
        s12 s12Var = this.f22986c;
        String string = s12Var != null ? s12Var.getString(3) : null;
        return string == null ? "" : string;
    }

    @Override // s44.o0
    public String h() {
        s12 s12Var = this.f22986c;
        String string = s12Var != null ? s12Var.getString(2) : null;
        return string == null ? "" : string;
    }

    @Override // s44.o0
    public CharSequence i() {
        s12 s12Var = this.f22986c;
        String string = s12Var != null ? s12Var.getString(4) : null;
        return string == null ? "" : string;
    }

    @Override // s44.o0
    public boolean j() {
        return true;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        Map mapC;
        super.m(str, j0Var);
        this.f22987d = 1;
        if (j0Var != null && (mapC = da.c(j0Var.f219191f, "finderLive", null)) != null) {
            this.f22986c = h4.m("", mapC);
        }
        s();
        s12 s12Var = this.f22986c;
        if (s12Var != null) {
            r(this.f22986c, s12Var.getInteger(13));
        }
    }

    @Override // s44.o0
    public void n() {
        this.f22986c = null;
    }

    @Override // s44.o0
    public boolean o(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        ImageView imageView = (ImageView) container.findViewWithTag("Finder.TextStatusProvider");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.removeAllViews();
        container.addView(imageView);
        s12 s12Var = this.f22986c;
        String string = s12Var != null ? s12Var.getString(11) : null;
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new oe2.w(string, null, 2, null), imageView, p1Var.h(o1.f319029h));
        return true;
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(container, "container");
        s();
        ImageView imageView = new ImageView(container.getContext());
        t(imageView);
        container.addView(imageView);
        container.setVisibility(0);
        this.f22988e = new WeakReference(imageView);
        return true;
    }

    @Override // s44.o0
    public boolean q(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        j0 j0Var = this.f22989f;
        if (!j0Var.f22992e) {
            return true;
        }
        j0Var.f22992e = false;
        s12 s12Var = this.f22986c;
        String string = s12Var != null ? s12Var.getString(5) : null;
        if (string == null || wk5.n0.K(string)) {
            return false;
        }
        ImageView imageView = (ImageView) container.findViewWithTag("Finder.TextStatusProvider");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
            imageView.setTag("Finder.TextStatusProvider");
            container.removeAllViews();
            container.addView(imageView);
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.post(new h0(string, imageView));
        return true;
    }

    public final void r(s12 s12Var, int i16) {
        if (s12Var != null) {
            ux1.i iVar = ux1.o.f376758a;
            ConcurrentHashMap concurrentHashMap = ux1.o.P;
            concurrentHashMap.clear();
            m1 m1Var = m1.f434097d;
            oh5.l[] lVarArr = new oh5.l[9];
            lVarArr[0] = new oh5.l("feed_id", s12Var.getString(2));
            lVarArr[1] = new oh5.l("live_id", s12Var.getString(0));
            lVarArr[2] = new oh5.l("comment_scene", "temp_16");
            lVarArr[3] = new oh5.l("finder_username", s12Var.getString(1));
            String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            lVarArr[4] = new oh5.l("behaviour_session_id", strYa);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            lVarArr[5] = new oh5.l("finder_context_id", fx1.b.c());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            lVarArr[6] = new oh5.l("finder_tab_context_id", fx1.b.d());
            lVarArr[7] = new oh5.l("session_buffer", "");
            lVarArr[8] = new oh5.l("share_scene", Integer.valueOf(s12Var.getInteger(44)));
            concurrentHashMap.putAll(c1.j(lVarArr));
        }
        if (i16 == 1) {
            ux1.i iVar2 = ux1.o.f376758a;
            ConcurrentHashMap concurrentHashMap2 = ux1.o.P;
            s1 s1Var = s1.f434493e;
            concurrentHashMap2.put("live_enter_status", 1L);
            return;
        }
        ux1.i iVar3 = ux1.o.f376758a;
        ConcurrentHashMap concurrentHashMap3 = ux1.o.P;
        s1 s1Var2 = s1.f434493e;
        concurrentHashMap3.put("live_enter_status", 2L);
    }

    public final void s() {
        String string;
        s12 s12Var = this.f22986c;
        if (s12Var == null || (string = s12Var.getString(0)) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0.g9((x0) mVarC, x8.E1(string), false, null, new e0(this), 0, null, null, null, 246, null);
    }

    public final void t(ImageView imageView) throws Resources.NotFoundException {
        Drawable drawable;
        if (this.f22987d == 2) {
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
