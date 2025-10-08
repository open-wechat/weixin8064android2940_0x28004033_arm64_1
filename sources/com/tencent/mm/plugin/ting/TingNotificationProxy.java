package com.tencent.mm.plugin.ting;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import b94.e2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import f74.k8;
import f74.u7;
import f74.v4;
import g74.a;
import gf5.ad0;
import gf5.bc0;
import gf5.cb0;
import gf5.kb0;
import gf5.vc0;
import gf5.xc0;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n84.b;
import n84.c;
import n84.d;
import n84.f;
import n84.t;
import o74.r;
import pa0.m4;
import pa0.z2;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.q8;
import wk5.i0;
import x74.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ting/TingNotificationProxy;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class TingNotificationProxy extends MMActivity {

    /* renamed from: e */
    public final String f164631e = "MicroMsg.TingNotificationProxy";

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        cb0 cb0VarB;
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("com.tent.mm.ting.PlayAppId", -1);
        String stringExtra = getIntent().getStringExtra("com.tent.mm.ting.NonPlayAppId");
        int intExtra2 = getIntent().getIntExtra("com.tent.mm.ting.TingBizType", 0);
        a aVar = a.f236588e;
        if (intExtra2 == 1) {
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            ((u7) h9VarKa).w(context, vc0.TingScene_SystemControl);
        } else {
            if (intExtra == -1) {
                boolean zO = i0.o(stringExtra, "ting", false, 2, null);
                String str = this.f164631e;
                if (zO) {
                    e2 e2VarH0 = r.f317237d.h0();
                    if (e2VarH0 == null) {
                        m2.j(str, "createPlayerIntent currentTaskId is null", null);
                    } else {
                        ad0 ad0VarD = v4.d(e2VarH0);
                        if (ad0VarD != null && v4.b(e2VarH0).i()) {
                            i9 i9Var = (i9) n0.c(i9.class);
                            kb0 kb0VarB = ad0VarD.b();
                            o.f(kb0VarB, "getPlayingItem(...)");
                            yc0 yc0VarC = ad0VarD.c();
                            ((k8) i9Var).gc(kb0VarB, (yc0VarC == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b(), new e(null, 0, 1003, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
                        }
                        if (((z2) ((q8) n0.c(q8.class))).sa() && ((m4) ((k9) n0.c(k9.class))).Ca()) {
                            m2.j(str, "enterTing from notification, gotoPlayer", null);
                            i9 i9VarMa = ((m4) ((k9) n0.c(k9.class))).Ma();
                            if (i9VarMa != null) {
                                k8 k8Var = (k8) i9VarMa;
                                h9 h9VarKa2 = k8Var.Ka();
                                Context contextMa = k8Var.Ma();
                                kb0 kb0VarHb = ((k8) ((i9) n0.c(i9.class))).Hb();
                                vc0 vc0Var = vc0.TingScene_SystemControl;
                                e eVar = new e(null, 0, 1003, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                                xc0 xc0VarJb = ((k8) ((i9) n0.c(i9.class))).Jb();
                                h9.d(h9VarKa2, contextMa, false, kb0VarHb, eVar, xc0VarJb != null ? xc0VarJb.b() : null, null, vc0Var, null, 128, null);
                            }
                        } else {
                            h9 h9VarKa3 = ((k8) ((i9) n0.c(i9.class))).Ka();
                            AppCompatActivity context2 = getContext();
                            o.f(context2, "getContext(...)");
                            h9.f(h9VarKa3, context2, null, vc0.TingScene_SystemControl, null, null, 24, null);
                        }
                    }
                } else {
                    m2.e(str, "invalid intent", null);
                }
                finish();
            }
            bc0 bc0VarA = bc0.a(intExtra);
            if (bc0VarA != null) {
                int iOrdinal = bc0VarA.ordinal();
                (iOrdinal != 0 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 7 ? iOrdinal != 8 ? iOrdinal != 9 ? c.f309406a : n84.e.f309408a : t.f309424a : d.f309407a : b.f309405a : f.f309409a : n84.a.f309404a).r();
            }
        }
        finish();
    }
}
