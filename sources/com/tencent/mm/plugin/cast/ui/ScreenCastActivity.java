package com.tencent.mm.plugin.cast.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import cn1.o;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.cast.service.ScreenCastForegroundService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g70.f;
import gn1.c;
import h70.j;
import iw1.d0;
import iw1.e0;
import java.util.List;
import jn1.m;
import jn1.p;
import jn1.q;
import jn1.t;
import jn1.u;
import kotlin.Metadata;
import l00.e;
import oh5.g;
import oh5.h;
import oh5.n;
import rd5.t0;
import ym1.b;
import zm1.a;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/cast/ui/ScreenCastActivity;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-cast_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ScreenCastActivity extends MMActivity implements u0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f90106r = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f90107e;

    /* renamed from: f, reason: collision with root package name */
    public View f90108f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f90109g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f90110h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f90111i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f90112m;

    /* renamed from: o, reason: collision with root package name */
    public int f90114o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f90115p;

    /* renamed from: n, reason: collision with root package name */
    public final int f90113n = 1000;

    /* renamed from: q, reason: collision with root package name */
    public final g f90116q = h.a(new u(this));

    public final a K6() {
        return (a) ((n) this.f90116q).getValue();
    }

    public final void L6() {
        Button button = this.f90107e;
        if (button != null) {
            button.setOnClickListener(new m(this));
        }
        View viewFindViewById = findViewById(R.id.mb6);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new jn1.n(this));
        }
    }

    public final void M6() {
        if (((f) ((j) n0.c(j.class))).ga(this, new String[]{"android.permission.RECORD_AUDIO"}, 148, "", "")) {
            if (wm1.n.f393561e == null) {
                wm1.n.f393561e = new o();
            }
            o oVar = wm1.n.f393561e;
            if (oVar != null) {
                q qVar = new q(this);
                m2.j("MicroMsg.ScreenCastManager", "initScreenCastMgr", null);
                qVar.invoke(c.f254665e);
                oVar.f25419s = qVar;
                HandlerThread handlerThread = new HandlerThread("MicroMsg.ScreenCastManager_DataSender", 5);
                oVar.f25409i = handlerThread;
                handlerThread.start();
                HandlerThread handlerThread2 = oVar.f25409i;
                if (handlerThread2 != null) {
                    oVar.f25410j = new q3(handlerThread2.getLooper(), new cn1.h(oVar));
                }
                oVar.f25417q = new fn1.c();
                oVar.b();
            }
        }
    }

    public final void N6() {
        stopService(new Intent(this, (Class<?>) ScreenCastForegroundService.class));
        this.f90115p = false;
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new o();
        }
        o oVar = wm1.n.f393561e;
        if (oVar != null) {
            oVar.d();
        }
    }

    public final void O6(int i16) {
        m2.j("MicroMsg.ScreenCastActivity", "switchIconStatus status is " + i16, null);
        ((t0) t0.f344539d).B(new t(this, i16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44479ro;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        b bVar;
        List list;
        super.initView();
        this.f90110h = K6().f446288d;
        this.f90111i = K6().f446289e;
        this.f90112m = K6().f446287c;
        this.f90107e = K6().f446290f;
        this.f90108f = K6().f446291g;
        TextView textView = K6().f446286b;
        this.f90109g = K6().f446292h;
        L6();
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new o();
        }
        o oVar = wm1.n.f393561e;
        c cVar = oVar != null ? oVar.f25418r : null;
        if (cVar == null) {
            if (wm1.n.f393561e == null) {
                wm1.n.f393561e = new o();
            }
            o oVar2 = wm1.n.f393561e;
            if ((oVar2 == null || (bVar = oVar2.f25401a) == null || (list = bVar.f437783q) == null || !(list.isEmpty() ^ true)) ? false : true) {
                O6(3);
                return;
            } else {
                O6(7);
                N6();
                return;
            }
        }
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            O6(3);
            N6();
            return;
        }
        if (iOrdinal == 2) {
            O6(4);
            return;
        }
        if (iOrdinal == 3) {
            m2.j("MicroMsg.ScreenCastActivity", "trans to pc timeout", null);
            O6(2);
            return;
        }
        if (iOrdinal == 4) {
            m2.j("MicroMsg.ScreenCastActivity", "trans to pc ERROR", null);
            O6(5);
            return;
        }
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new o();
        }
        o oVar3 = wm1.n.f393561e;
        if (!((oVar3 == null || oVar3.f25411k) ? false : true)) {
            O6(4);
            return;
        }
        TextView textView2 = this.f90109g;
        if (textView2 != null) {
            textView2.setText(getString(R.string.ibw));
        }
        O6(3);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f90113n) {
            boolean z16 = false;
            if (i17 != -1) {
                m2.j("MicroMsg.ScreenCastActivity", "User cancelled", null);
                m2.j("MicroMsg.CastReportHelper", "markClickPermissionCancelReport", null);
                g0.INSTANCE.B(1634L, 6L, 1L);
                if (wm1.n.f393561e == null) {
                    wm1.n.f393561e = new o();
                }
                o oVar = wm1.n.f393561e;
                if (oVar != null) {
                    oVar.f25411k = false;
                }
                if (wm1.n.f393561e == null) {
                    wm1.n.f393561e = new o();
                }
                o oVar2 = wm1.n.f393561e;
                if (oVar2 != null) {
                    oVar2.d();
                }
                initView();
                return;
            }
            if (intent != null) {
                this.f90115p = false;
                if (wm1.n.f393561e == null) {
                    wm1.n.f393561e = new o();
                }
                o oVar3 = wm1.n.f393561e;
                if (oVar3 != null) {
                    oVar3.f25411k = true;
                }
                m2.o("MicroMsg.ScreenCastActivity", "bindScreenCastForegroundIfNeed", new Object[0]);
                if (!this.f90115p) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("code", i17);
                    intent2.putExtra("data", intent);
                    intent2.setClass(a3.f181960a, ScreenCastForegroundService.class);
                    try {
                        if (eo.h.c(26)) {
                            a3.f181960a.startForegroundService(intent2);
                        } else {
                            a3.f181960a.startService(intent2);
                        }
                        z16 = true;
                    } catch (Exception e16) {
                        m2.n("MicroMsg.ScreenCastActivity", e16, "using start service to bindVoipForegroundIfNeed error: %s", e16.getMessage());
                        try {
                            if (eo.h.c(26)) {
                                a3.f181960a.startForegroundService(intent2);
                            } else {
                                a3.f181960a.startService(intent2);
                            }
                        } catch (Exception e17) {
                            m2.n("MicroMsg.ScreenCastActivity", e17, "using start foreground service to bindVoipForegroundIfNeed error: %s", e17.getMessage());
                        }
                    }
                    if (z16) {
                        this.f90115p = true;
                    }
                }
                initView();
                m2.j("MicroMsg.ScreenCastActivity", "Started screen recording", null);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (((k00.f) ((e) n0.c(e.class))).sa(this).length() == 0) {
            AppCompatActivity context = getContext();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198335s = getContext().getString(R.string.awt);
            aVar.A = false;
            aVar.f198338v = c05.b.a(context).getString(R.string.i2a);
            aVar.E = new jn1.o(this);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var.e(aVar);
            a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            m2.j("MicroMsg.CastReportHelper", "markScreenCastFailedCauseNotFinderUserReport", null);
            g0.INSTANCE.B(1634L, 1L, 1L);
        } else {
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screen_cast_pc_forbidden, false)) {
                AppCompatActivity context2 = getContext();
                com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                aVar2.f198335s = getContext().getString(R.string.awr);
                aVar2.A = false;
                aVar2.f198338v = c05.b.a(context2).getString(R.string.i2a);
                aVar2.E = new p(this);
                com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context2, R.style.f50314wd);
                g0Var2.e(aVar2);
                a0 a0Var2 = aVar2.f198329m;
                if (a0Var2 != null) {
                    a0Var2.a(g0Var2.f198412r);
                }
                g0Var2.show();
            } else {
                if (wm1.n.f393561e == null) {
                    wm1.n.f393561e = new o();
                }
                o oVar = wm1.n.f393561e;
                if ((oVar != null ? oVar.f25401a : null) == null) {
                    finish();
                } else {
                    m2.j("MicroMsg.CastReportHelper", "markEnterScreenCastReport", null);
                    g0.INSTANCE.B(1634L, 0L, 1L);
                    initView();
                }
            }
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        setActionbarColor(getResources().getColor(R.color.f35332c));
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new o();
        }
        o oVar = wm1.n.f393561e;
        if ((oVar != null ? oVar.f25418r : null) != c.f254666f) {
            N6();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == this.f90113n) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                M6();
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }
}
