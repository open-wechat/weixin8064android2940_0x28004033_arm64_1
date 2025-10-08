package as0;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.maas.MJMaasVersion;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import e80.x0;
import es0.b1;
import j1.d5;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import pp2.f5;
import rg0.j1;
import wq4.vt2;
import wq4.za6;

/* loaded from: classes6.dex */
public abstract class y extends UIComponent implements os0.k {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f8902d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f8903e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceView f8904f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f8905g;

    /* renamed from: h, reason: collision with root package name */
    public b1 f8906h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f8907i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8908m;

    /* renamed from: n, reason: collision with root package name */
    public final cs0.e f8909n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f8902d = oh5.h.a(new c(this));
        this.f8903e = oh5.h.a(new t(this));
        this.f8905g = oh5.h.a(new j(this));
        cs0.e eVar = new cs0.e(getMainScope());
        new x(this, eVar, null);
        this.f8909n = eVar;
    }

    public abstract oh5.l B3();

    public final f0 C3() {
        return (f0) ((oh5.n) this.f8905g).getValue();
    }

    public abstract void D3();

    @Override // os0.k
    public Object E1(String str, Continuation continuation) {
        return oh5.f0.f319900a;
    }

    public void E3(String path, String str) {
        d5 d5Var;
        kotlin.jvm.internal.o.g(path, "path");
        ((f5) n0.c(f5.class)).getClass();
        Activity context = getContext();
        Intent intent = new Intent();
        x0 x0VarB = MultiMediaVideoChecker.f147146a.b(path);
        boolean z16 = (x0VarB != null ? x0VarB.f219713d : 0L) > 60000;
        intent.putExtras(getIntent());
        intent.putExtra("ORIGIN_MUSIC_INFO", getIntent().getByteArrayExtra("KEY_FINDER_POST_ORIGIN_MUSIC_INFO"));
        intent.putExtra("ORIGIN_MUSIC_ID", getIntent().getStringExtra("KEY_FINDER_POST_ORIGIN_MUSIC_ID"));
        if (!intent.hasExtra("post_id")) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j1.b().j());
            sb6.append('_');
            boolean z17 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            intent.putExtra("post_id", sb6.toString());
        }
        intent.putExtra("postType", 4);
        intent.putExtra("postMediaList", ph5.c0.d(path));
        intent.putExtra("postTypeList", ph5.c0.d(4));
        vt2 vt2Var = new vt2();
        oh5.l lVarB3 = B3();
        vt2Var.f412819d = (String) lVarB3.f319907d;
        vt2Var.f412820e = 1;
        vt2Var.f412821f = MJMaasVersion.VERSION_NUMBER_INT_VALUE;
        vt2Var.f412823h = getIntent().getIntExtra("key_maas_entrance", 0);
        b1 b1Var = this.f8906h;
        za6 za6Var = null;
        if ((b1Var == null || (d5Var = b1Var.f223353d) == null || ((Boolean) d5Var.getValue()).booleanValue()) ? false : true) {
            m2.j("MaasBaseUILogicUIC", "performPost has music id", null);
            vt2Var.f412825m = (String) lVarB3.f319908e;
        }
        if (str != null) {
            za6Var = new za6();
            za6Var.f415905i = str;
        }
        vt2Var.f412835w = za6Var;
        intent.putExtra("KEY_POST_VIDEO_TEMPLATE", vt2Var.toByteArray());
        intent.putExtra("isLongVideoPost", z16);
        intent.putExtra("edit_id", ms0.a.f306465a);
        kotlin.jvm.internal.o.g(context, "context");
        ((j0) n0.c(j0.class)).de(context, intent);
    }

    public final void F3(int i16) {
        if (this.f8908m) {
            return;
        }
        ms0.f fVar = ms0.f.f306478a;
        ms0.f.f306481d = kotlinx.coroutines.l.d(ms0.f.f306479b, null, null, new ms0.e(ms0.f.f306481d, i16, null), 3, null);
        this.f8908m = true;
    }

    @Override // os0.k
    public void R0() {
        SurfaceHolder holder;
        m2.j("MaasBaseUILogicUIC", "onMovieSessionCreated: ", null);
        SurfaceView surfaceView = new SurfaceView(getActivity());
        this.f8904f = surfaceView;
        surfaceView.setVisibility(4);
        SurfaceView surfaceView2 = this.f8904f;
        if (surfaceView2 != null && (holder = surfaceView2.getHolder()) != null) {
            holder.addCallback(new k(this));
        }
        ((FrameLayout) ((oh5.n) this.f8903e).getValue()).addView(this.f8904f, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // os0.k
    public void g1() {
        ((MMComposeView) ((oh5.n) this.f8902d).getValue()).setVisibility(0);
        SurfaceView surfaceView = this.f8904f;
        if (surfaceView != null) {
            surfaceView.setVisibility(0);
        }
        C3().dismiss();
    }

    @Override // os0.k
    public Object h1(Continuation continuation) {
        return oh5.f0.f319900a;
    }

    @Override // os0.k
    public void m(float f16) throws Resources.NotFoundException {
        f0 f0VarC3 = C3();
        String string = getResources().getString(R.string.gvr, Integer.valueOf(fi5.d.b(f16 * 100)));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        f0VarC3.d(string);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        super.onBeforeFinish(intent);
        F3(1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        D3();
        C3().e(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        os0.l lVar = (os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class);
        ((MaasSdkUIC) lVar).f65693w = a.f8838a;
        ((MaasSdkUIC) lVar).f65679f = this;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f8904f = null;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).f65679f = null;
        F3(5);
    }

    @Override // os0.k
    public Object y3(Continuation continuation) {
        return oh5.f0.f319900a;
    }
}
