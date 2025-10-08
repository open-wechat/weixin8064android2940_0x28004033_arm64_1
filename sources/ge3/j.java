package ge3;

import android.os.Looper;
import android.view.View;
import android.view.ViewConfiguration;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.c0;
import com.tencent.mm.sdk.platformtools.q3;
import iw1.d0;
import iw1.e0;
import tw4.h3;

/* loaded from: classes7.dex */
public class j implements b {

    /* renamed from: f */
    public static final int f237790f = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_pat_double_click_avatar_delay_interval, ViewConfiguration.getDoubleTapTimeout());

    /* renamed from: a */
    public de3.l f237791a;

    /* renamed from: b */
    public de3.m f237792b;

    /* renamed from: c */
    public fe3.c f237793c;

    /* renamed from: d */
    public final View.OnClickListener f237794d = new c(this);

    /* renamed from: e */
    public final q3 f237795e = new d(this, Looper.getMainLooper());

    public void a() {
        this.f237795e.removeMessages(292);
        this.f237793c = null;
    }

    public void b() {
        this.f237795e.removeMessages(c0.CTRL_INDEX);
    }

    public final void c(String str, String str2) {
        h3 h3Var = new h3(((View) this.f237791a).getContext());
        h3Var.L.setText(str);
        h3Var.M.setText(str2);
        h3Var.N.setOnClickListener(new e(this, h3Var));
        h3Var.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 989
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ge3.j.d():void");
    }
}
