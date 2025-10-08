package tb4;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class n extends ki3.a implements n2, a0, b0 {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363199f;

    /* renamed from: g, reason: collision with root package name */
    public final EditorPanelHolder f363200g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363201h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f363202i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f363203m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f363204n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f363205o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f363206p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f363207q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f363208r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f363209s;

    /* renamed from: t, reason: collision with root package name */
    public long f363210t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f363211u;

    /* renamed from: v, reason: collision with root package name */
    public c0 f363212v;

    /* renamed from: w, reason: collision with root package name */
    public final p f363213w;

    /* renamed from: x, reason: collision with root package name */
    public final i f363214x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ViewGroup layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363199f = layout;
        Context context = layout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorPanelHolder editorPanelHolder = new EditorPanelHolder(context);
        layout.addView(editorPanelHolder);
        editorPanelHolder.setVisibility(8);
        this.f363200g = editorPanelHolder;
        this.f363201h = oh5.h.a(new j(this));
        this.f363202i = oh5.h.a(new m(this));
        this.f363203m = oh5.h.a(new g(this));
        this.f363204n = oh5.h.a(new a(this));
        this.f363205o = oh5.h.a(new h(this));
        this.f363206p = oh5.h.a(new l(this));
        this.f363207q = oh5.h.a(new f(this));
        this.f363208r = oh5.h.a(new k(this));
        this.f363213w = new p();
        this.f363214x = new i(this, status);
    }

    public static final ViewGroup z(n nVar) {
        return (ViewGroup) ((oh5.n) nVar.f363201h).getValue();
    }

    public final com.tencent.mm.plugin.vlog.model.h1 A(com.tencent.mm.plugin.vlog.model.h1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        p pVar = this.f363213w;
        pVar.getClass();
        Map map = pVar.f363249a;
        ((LinkedHashMap) map).clear();
        Iterator it = composition.f165526c.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) it.next();
            int i16 = i1Var.f165554j;
            l65.j jVar = i1Var.f165556l;
            map.put(Integer.valueOf(i1Var.f165548d), new o(i16, jVar.f296191f, jVar.f296192g));
            kb4.g.f288272a.f(i1Var, 0);
        }
        return composition;
    }

    public final MultiTrackCropView B() {
        return (MultiTrackCropView) ((oh5.n) this.f363202i).getValue();
    }

    public final com.tencent.mm.plugin.vlog.model.h1 C(com.tencent.mm.plugin.vlog.model.h1 composition, boolean z16) {
        kotlin.jvm.internal.o.g(composition, "composition");
        p pVar = this.f363213w;
        pVar.getClass();
        Iterator it = composition.f165526c.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) it.next();
            o oVar = (o) ((LinkedHashMap) pVar.f363249a).get(Integer.valueOf(i1Var.f165548d));
            if (oVar != null) {
                if (z16) {
                    i1Var.d(oVar.f363234b);
                    i1Var.c(oVar.f363235c);
                }
                kb4.g.f288272a.f(i1Var, oVar.f363233a);
            }
        }
        return composition;
    }

    public final void D(com.tencent.mm.plugin.vlog.model.h1 composition, long j16) {
        kotlin.jvm.internal.o.g(composition, "composition");
        this.f363211u = false;
        boolean z16 = this.f363209s;
        EditorPanelHolder editorPanelHolder = this.f363200g;
        if (!z16) {
            this.f363209s = true;
            editorPanelHolder.setCloseTouchOutside(false);
            B().setCallback(this.f363214x);
            ((ImageView) ((oh5.n) this.f363204n).getValue()).setOnClickListener(new b(this));
            ((ImageView) ((oh5.n) this.f363205o).getValue()).setOnClickListener(new c(this));
            ((WeImageView) ((oh5.n) this.f363208r).getValue()).setOnClickListener(new d(this));
            editorPanelHolder.setOnVisibleChangeCallback(new e(this));
        }
        this.f363210t = j16;
        editorPanelHolder.setShow(true);
        B().setTrack(composition);
        E();
    }

    public final void E() {
        fi5.d.d(B().getCutDuration() / 1000.0f);
        long jC = fi5.d.c(Math.min(this.f363210t, B().getCutDuration()) / 1000.0f);
        oh5.g gVar = this.f363203m;
        ((TextView) ((oh5.n) gVar).getValue()).setText(this.f363200g.getContext().getString(R.string.k8_, Long.valueOf(jC)));
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(B().getSourceDuration() > this.f363210t ? 0 : 4);
    }

    @Override // tb4.a0
    public void c(long j16) {
        if (this.f363200g.h()) {
            B().setProgress(j16);
        }
    }

    @Override // tb4.b0
    public void d(com.tencent.mm.plugin.vlog.model.h1 h1Var, long j16, boolean z16) {
        if (h1Var == null || j16 < 0) {
            return;
        }
        B().b(h1Var, j16);
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
        this.f363212v = c0Var;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f363200g;
        if (!editorPanelHolder.h()) {
            return false;
        }
        this.f363211u = false;
        editorPanelHolder.setShow(false);
        return true;
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // tb4.n2
    public void onVideoPause() {
        ((WeImageView) ((oh5.n) this.f363208r).getValue()).setImageDrawable(gk.e(this.f363199f.getContext(), R.raw.icons_filled_play, -1));
    }

    @Override // tb4.n2
    public void onVideoPlay() {
        ((WeImageView) ((oh5.n) this.f363208r).getValue()).setImageDrawable(gk.e(this.f363199f.getContext(), R.raw.icons_filled_pause, -1));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (i16 == 8) {
            this.f363211u = false;
            this.f363200g.setShow(false);
        }
    }
}
