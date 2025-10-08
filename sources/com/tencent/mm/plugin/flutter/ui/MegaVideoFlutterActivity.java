package com.tencent.mm.plugin.flutter.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bd0.b1;
import bv4.n0;
import by0.a;
import by0.c;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.na0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nc;
import dz0.d2;
import dz0.pa;
import fk2.x0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l52.p1;
import mr2.u;
import mr2.w;
import mr2.x;
import mr2.y;
import mr2.z;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import ph5.q1;
import qq2.h0;
import we2.q;
import xh1.m;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/flutter/ui/MegaVideoFlutterActivity;", "Lcom/tencent/mm/plugin/flutter/ui/MMFlutterViewActivity;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class MegaVideoFlutterActivity extends MMFlutterViewActivity {
    public static Bitmap C;
    public c A;
    public boolean B;

    /* renamed from: y, reason: collision with root package name */
    public boolean f129127y;

    /* renamed from: v, reason: collision with root package name */
    public final g f129124v = h.a(new x(this));

    /* renamed from: w, reason: collision with root package name */
    public final g f129125w = h.a(new z(this));

    /* renamed from: x, reason: collision with root package name */
    public final g f129126x = h.a(new y(this));

    /* renamed from: z, reason: collision with root package name */
    public a f129128z = a.NONE;

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity
    public boolean M6() {
        boolean zG = m.g(((u) d05.z.f207384a.a(this).a(u.class)).getActivity().getIntent());
        m2.j("MicroMsg.MegaVideoFlutterActivity", "interceptEnterActivityStyle needEnterFloatBallAnimation " + zG, null);
        if (zG) {
            overridePendingTransition(-1, nc.f196246b);
            return true;
        }
        if (!((Boolean) ((n) this.f129126x).getValue()).booleanValue()) {
            return false;
        }
        overridePendingTransition(-1, -1);
        return true;
    }

    public final void Q6(boolean z16) {
        super.finish();
        if (z16) {
            overridePendingTransition(-1, -1);
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, bd0.b1
    public void Y3(b1 host) {
        o.g(host, "host");
        super.Y3(host);
        if (this.B) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        c1 c1VarA = d05.z.f207384a.a(this).a(u.class);
        o.f(c1VarA, "get(...)");
        u uVar = (u) c1VarA;
        if (!uVar.f306360q && uVar.f306354h && uVar.f306355i && !p1.L.a().B1()) {
            boolean z16 = this.f129127y;
            u.F3(uVar, z16, z16, false, null, 12, null);
        } else {
            super.finish();
            if (((Boolean) ((n) this.f129125w).getValue()).booleanValue()) {
                overridePendingTransition(-1, -1);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return getRequestedOrientation();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, ph5.z.y0(new Class[]{u.class, mr2.n.class, FinderProfileDrawerUIC.class, na0.class, jz.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        Window window;
        super.onCreate(bundle);
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onCreate", null);
        d05.z zVar = d05.z.f207384a;
        mr2.n nVar = (mr2.n) zVar.a(this).a(mr2.n.class);
        nVar.getClass();
        q qVar = nVar.f306338f;
        if (qVar != null) {
            qVar.f391401g = "PlayerDetailF";
        }
        jz jzVar = (jz) zVar.a(this).a(jz.class);
        if (jzVar != null) {
            jz.X3(jzVar, 162, 6, null, 4, null);
        }
        boolean zBooleanValue = ((Boolean) ((n) this.f129124v).getValue()).booleanValue();
        a aVar = a.LANDSCAPE;
        if (zBooleanValue) {
            setRequestedOrientation(0);
        } else {
            setRequestedOrientation(getIntent().getIntExtra("from_page_orientation", 1));
            if (getRequestedOrientation() != 0) {
                aVar = a.PORTRAIT;
            }
        }
        this.f129128z = aVar;
        if (this.A == null) {
            this.A = new c(this, new w(this));
        }
        c cVar = this.A;
        if (cVar != null) {
            cVar.enable();
        }
        try {
            AppCompatActivity context = getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            if (context != null && (window = context.getWindow()) != null) {
                window.addFlags(128);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MegaVideoFlutterActivity", e16, "keepScreenOn", new Object[0]);
        }
        Bitmap bitmap = C;
        g gVar = this.f129125w;
        if (bitmap != null) {
            if (((Boolean) ((n) gVar).getValue()).booleanValue() && !bitmap.isRecycled()) {
                L6().setBackground(new BitmapDrawable(getResources(), bitmap));
            }
            C = null;
        }
        if (((Boolean) ((n) gVar).getValue()).booleanValue()) {
            overridePendingTransition(-1, -1);
        }
        jz jzVar2 = (jz) d05.z.f207384a.a(this).a(jz.class);
        Object objN3 = jzVar2 != null ? jzVar2.N3(-1) : null;
        x0 x0Var = objN3 instanceof x0 ? (x0) objN3 : null;
        if (x0Var == null) {
            return;
        }
        x0Var.f230684z = true;
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Window window;
        super.onDestroy();
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onDestroy", null);
        try {
            AppCompatActivity context = getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            if (context != null && (window = context.getWindow()) != null) {
                window.clearFlags(128);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MegaVideoFlutterActivity", e16, "releaseScreenOn", new Object[0]);
        }
        ((h0) ((n00.o) n0.c(n00.o.class))).f339056o = null;
        c cVar = this.A;
        if (cVar != null) {
            cVar.disable();
        }
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onPause", null);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        o.g(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onRestoreInstanceState", null);
    }

    @Override // com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onResume", null);
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        o.g(outState, "outState");
        super.onSaveInstanceState(outState);
        m2.j("MicroMsg.MegaVideoFlutterActivity", "onSaveInstanceState", null);
        this.B = true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        ((d2) ((pa) n0.c(pa.class))).Mb(this);
        super.onStart();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((d2) ((pa) n0.c(pa.class))).Jb(this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean onSwipeBackFinish() {
        this.f129127y = true;
        return super.onSwipeBackFinish();
    }
}
