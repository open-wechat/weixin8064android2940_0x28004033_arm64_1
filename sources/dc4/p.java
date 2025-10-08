package dc4;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.thumb.MultiTrackCropView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import tb4.n2;

/* loaded from: classes13.dex */
public final class p extends ki3.a implements n2, tb4.a0 {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f210047f;

    /* renamed from: g, reason: collision with root package name */
    public final EditorPanelHolder f210048g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f210049h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f210050i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f210051m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f210052n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f210053o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f210054p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f210055q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f210056r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f210057s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f210058t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f210059u;

    /* renamed from: v, reason: collision with root package name */
    public long f210060v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f210061w;

    /* renamed from: x, reason: collision with root package name */
    public tb4.c0 f210062x;

    /* renamed from: y, reason: collision with root package name */
    public final i f210063y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ViewGroup layout, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f210047f = layout;
        Context context = layout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorPanelHolder editorPanelHolder = new EditorPanelHolder(context);
        layout.addView(editorPanelHolder);
        editorPanelHolder.setVisibility(8);
        this.f210048g = editorPanelHolder;
        this.f210049h = oh5.h.a(new j(this));
        this.f210050i = oh5.h.a(new o(this));
        this.f210051m = oh5.h.a(new g(this));
        this.f210052n = oh5.h.a(new a(this));
        this.f210053o = oh5.h.a(new h(this));
        this.f210054p = oh5.h.a(new n(this));
        this.f210055q = oh5.h.a(new m(this));
        this.f210056r = oh5.h.a(new f(this));
        this.f210057s = oh5.h.a(new l(this));
        this.f210058t = oh5.h.a(new k(this));
        this.f210063y = new i(this, status);
    }

    public final MultiTrackCropView A() {
        return (MultiTrackCropView) ((oh5.n) this.f210050i).getValue();
    }

    public final void B(l65.w composition, long j16) {
        kotlin.jvm.internal.o.g(composition, "composition");
        this.f210061w = false;
        boolean z16 = this.f210059u;
        EditorPanelHolder editorPanelHolder = this.f210048g;
        if (!z16) {
            this.f210059u = true;
            editorPanelHolder.setCloseTouchOutside(false);
            A().setCallback(this.f210063y);
            vc4.c cVar = vc4.c.f380935a;
            oh5.g gVar = this.f210052n;
            ImageView imageView = (ImageView) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(imageView, "<get-cancelView>(...)");
            cVar.f(imageView);
            oh5.g gVar2 = this.f210053o;
            ImageView imageView2 = (ImageView) ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(imageView2, "<get-okView>(...)");
            cVar.f(imageView2);
            Context context = z().getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            ((TextView) ((oh5.n) this.f210054p).getValue()).setTextSize(1, (displayMetrics.density * 17.0f) / context.getResources().getDisplayMetrics().density);
            ((ImageView) ((oh5.n) gVar).getValue()).setOnClickListener(new b(this));
            ((ImageView) ((oh5.n) gVar2).getValue()).setOnClickListener(new c(this));
            ((View) ((oh5.n) this.f210058t).getValue()).setOnClickListener(new d(this));
            editorPanelHolder.setOnVisibleChangeCallback(new e(this));
        }
        this.f210060v = j16;
        editorPanelHolder.setShow(true);
        A().setTrack(composition);
        C();
    }

    public final void C() {
        long jC = fi5.d.c(Math.min(this.f210060v, A().getCutDuration()) / 1000.0f);
        oh5.g gVar = this.f210051m;
        ((TextView) ((oh5.n) gVar).getValue()).setText(this.f210048g.getContext().getString(R.string.k8_, Long.valueOf(jC)));
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(A().getSourceDuration() > this.f210060v ? 0 : 4);
    }

    @Override // tb4.a0
    public void c(long j16) {
        if (this.f210048g.h()) {
            A().setProgress(j16);
        }
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
        this.f210062x = c0Var;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f210048g;
        if (!editorPanelHolder.h()) {
            return false;
        }
        this.f210061w = false;
        editorPanelHolder.setShow(false);
        return true;
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // tb4.n2
    public void onVideoPause() {
        ((WeImageView) ((oh5.n) this.f210057s).getValue()).setImageDrawable(gk.e(this.f210047f.getContext(), R.raw.icons_filled_play, -1));
        ((View) ((oh5.n) this.f210058t).getValue()).setContentDescription(z().getContext().getString(R.string.f46329sq));
        ((WeImageView) ((oh5.n) this.f210056r).getValue()).setContentDescription(z().getContext().getString(R.string.f46329sq));
    }

    @Override // tb4.n2
    public void onVideoPlay() {
        ((WeImageView) ((oh5.n) this.f210057s).getValue()).setImageDrawable(gk.e(this.f210047f.getContext(), R.raw.icons_filled_pause, -1));
        ((View) ((oh5.n) this.f210058t).getValue()).setContentDescription(z().getContext().getString(R.string.f46482x5));
        ((WeImageView) ((oh5.n) this.f210056r).getValue()).setContentDescription(z().getContext().getString(R.string.f46482x5));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (i16 == 8) {
            this.f210061w = false;
            this.f210048g.setShow(false);
        }
    }

    public final ViewGroup z() {
        return (ViewGroup) ((oh5.n) this.f210049h).getValue();
    }
}
