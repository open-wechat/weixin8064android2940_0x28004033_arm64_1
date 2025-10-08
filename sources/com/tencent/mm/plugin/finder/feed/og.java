package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import wq4.k21;
import wq4.k22;
import wq4.zg0;
import wq4.zx3;

/* loaded from: classes2.dex */
public final class og implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k21 f102787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pp2.m4 f102788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f102789c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f102790d;

    public og(k21 k21Var, pp2.m4 m4Var, String str, MMActivity mMActivity) {
        this.f102787a = k21Var;
        this.f102788b = m4Var;
        this.f102789c = str;
        this.f102790d = mMActivity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        pp2.m4 m4Var = this.f102788b;
        if (!z16) {
            m4Var.a(1);
            return;
        }
        Intent intent = new Intent();
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        h4Var.getClass();
        h4Var.f433939a = "temp_13";
        String strLc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).lc(15, 2, 65);
        k22 k22Var = (k22) this.f102787a.getCustom(2);
        if (k22Var != null) {
            long j16 = k22Var.getLong(0);
            long j17 = k22Var.getLong(2);
            String string = k22Var.getString(1);
            if (string == null) {
                string = "";
            }
            zx3 zx3Var = new zx3();
            zx3Var.set(0, Long.valueOf(j16));
            zx3Var.set(1, Long.valueOf(j17));
            zx3Var.set(2, string);
            zx3Var.set(3, "");
            zx3Var.set(4, "");
            zx3Var.set(5, "");
            zx3Var.set(6, null);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, strLc);
            zg0Var.set(1, "");
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            String str2 = this.f102789c;
            kotlin.jvm.internal.o.d(str2);
            if (str2.length() > 0) {
                ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Zb(intent, str2, null);
            }
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            AppCompatActivity context = this.f102790d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((v52.f1) e0Var).sa(context, intent, zx3Var, true, zg0Var, null);
        }
        m4Var.a(2);
    }
}
