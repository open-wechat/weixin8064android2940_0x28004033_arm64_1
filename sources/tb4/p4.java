package tb4;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;
import com.tencent.wcdb.core.Database;

/* loaded from: classes13.dex */
public final class p4 extends ki3.a implements a0 {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f363261f;

    /* renamed from: g, reason: collision with root package name */
    public final String f363262g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363263h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f363264i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f363265m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f363266n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f363267o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f363268p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f363269q;

    /* renamed from: r, reason: collision with root package name */
    public long f363270r;

    /* renamed from: s, reason: collision with root package name */
    public long f363271s;

    /* renamed from: t, reason: collision with root package name */
    public float f363272t;

    /* renamed from: u, reason: collision with root package name */
    public long f363273u;

    /* renamed from: v, reason: collision with root package name */
    public long f363274v;

    /* renamed from: w, reason: collision with root package name */
    public long f363275w;

    /* renamed from: x, reason: collision with root package name */
    public c0 f363276x;

    /* renamed from: y, reason: collision with root package name */
    public c0 f363277y;

    /* renamed from: z, reason: collision with root package name */
    public final m4 f363278z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(EditorPanelHolder holder, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363261f = holder;
        this.f363262g = "MicroMsg.VLogTrackEditPlugin";
        this.f363263h = oh5.h.a(new n4(this));
        this.f363264i = oh5.h.a(new o4(this));
        this.f363265m = oh5.h.a(new k4(this));
        this.f363266n = oh5.h.a(new g4(this));
        this.f363267o = oh5.h.a(new l4(this));
        this.f363272t = 1.0f;
        this.f363278z = new m4(this, status);
    }

    public static void A(p4 p4Var, com.tencent.mm.plugin.vlog.model.i1 track, boolean z16, long j16, int i16, Object obj) {
        boolean z17 = (i16 & 2) != 0 ? false : z16;
        long j17 = (i16 & 4) != 0 ? Database.DictDefaultMatchValue : j16;
        p4Var.getClass();
        kotlin.jvm.internal.o.g(track, "track");
        m4 m4Var = p4Var.f363278z;
        if (z17) {
            long j18 = p4Var.f363274v;
            if (j18 != 0) {
                m4Var.b(p4Var.f363273u, j18);
                return;
            }
        }
        p4Var.f363269q = false;
        boolean z18 = p4Var.f363268p;
        EditorPanelHolder editorPanelHolder = p4Var.f363261f;
        if (!z18) {
            p4Var.f363268p = true;
            editorPanelHolder.setCloseTouchOutside(false);
            p4Var.z().setCallback(m4Var);
            ImageView imageView = (ImageView) ((oh5.n) p4Var.f363266n).getValue();
            if (imageView != null) {
                imageView.setOnClickListener(new h4(p4Var));
            }
            ImageView imageView2 = (ImageView) ((oh5.n) p4Var.f363267o).getValue();
            if (imageView2 != null) {
                imageView2.setOnClickListener(new i4(p4Var));
            }
            editorPanelHolder.setOnVisibleChangeCallback(new j4(p4Var));
        }
        com.tencent.mm.plugin.vlog.model.i1 i1Var = new com.tencent.mm.plugin.vlog.model.i1(track.f165545a, track.f165546b, 0, 4, null);
        l65.j jVar = track.f165556l;
        i1Var.c(jVar.f296195j);
        i1Var.a((long) (jVar.f296195j / jVar.f296193h));
        i1Var.b(jVar.f296193h);
        l65.j jVar2 = i1Var.f165556l;
        jVar2.f296203r = 0L;
        jVar2.f296204s = jVar2.f296190e;
        jVar2.g();
        p4Var.f363270r = jVar.f296191f;
        long jMin = Math.min(jVar.f296192g, j17);
        p4Var.f363271s = jMin;
        float f16 = jVar.f296193h;
        p4Var.f363272t = f16;
        p4Var.f363273u = (long) (p4Var.f363270r / f16);
        p4Var.f363274v = (long) (jMin / f16);
        p4Var.f363275w = jVar.f296195j;
        com.tencent.mm.plugin.vlog.model.h1 h1Var = new com.tencent.mm.plugin.vlog.model.h1(ph5.b0.c(i1Var));
        float f17 = p4Var.f363270r;
        float f18 = jVar.f296193h;
        h1Var.s((long) (f17 / f18), (long) (p4Var.f363271s / f18));
        TrackCropView trackCropViewZ = p4Var.z();
        kotlin.jvm.internal.o.f(trackCropViewZ, "<get-trackCropView>(...)");
        TrackCropView.b(trackCropViewZ, h1Var, 0L, 0L, 6, null);
        editorPanelHolder.setShow(true);
        p4Var.B();
    }

    public final void B() {
        Math.round((this.f363275w / this.f363272t) / 1000.0f);
        ((TextView) ((oh5.n) this.f363265m).getValue()).setText(this.f363261f.getContext().getString(R.string.k8_, Integer.valueOf(Math.round((this.f363274v - this.f363273u) / 1000.0f))));
    }

    @Override // tb4.a0
    public void c(long j16) {
        if (this.f363261f.h()) {
            z().setProgress(j16);
        }
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f363261f;
        if (!editorPanelHolder.h()) {
            return false;
        }
        this.f363269q = false;
        editorPanelHolder.setShow(false);
        return true;
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (i16 == 8) {
            this.f363269q = false;
            this.f363261f.setShow(false);
        }
    }

    public final TrackCropView z() {
        return (TrackCropView) ((oh5.n) this.f363264i).getValue();
    }
}
