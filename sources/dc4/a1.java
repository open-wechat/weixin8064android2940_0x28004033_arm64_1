package dc4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;

/* loaded from: classes7.dex */
public final class a1 extends ki3.a implements tb4.a0 {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f209972f;

    /* renamed from: g, reason: collision with root package name */
    public final String f209973g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f209974h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f209975i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f209976m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f209977n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f209978o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f209979p;

    /* renamed from: q, reason: collision with root package name */
    public long f209980q;

    /* renamed from: r, reason: collision with root package name */
    public long f209981r;

    /* renamed from: s, reason: collision with root package name */
    public long f209982s;

    /* renamed from: t, reason: collision with root package name */
    public long f209983t;

    /* renamed from: u, reason: collision with root package name */
    public long f209984u;

    /* renamed from: v, reason: collision with root package name */
    public final x0 f209985v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(EditorPanelHolder holder, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f209972f = holder;
        this.f209973g = "MicroMsg.VLogTrackEditPlugin";
        this.f209974h = oh5.h.a(new y0(this));
        this.f209975i = oh5.h.a(new z0(this));
        this.f209976m = oh5.h.a(new v0(this));
        this.f209977n = oh5.h.a(new r0(this));
        this.f209978o = oh5.h.a(new w0(this));
        this.f209985v = new x0(this, status);
    }

    @Override // tb4.a0
    public void c(long j16) {
        if (this.f209972f.h()) {
            ((TrackCropView) ((oh5.n) this.f209975i).getValue()).setProgress(j16);
        }
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f209972f;
        if (!editorPanelHolder.h()) {
            return false;
        }
        editorPanelHolder.setShow(false);
        return true;
    }

    @Override // tb4.a0
    public void onFinish() {
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (i16 == 8) {
            this.f209972f.setShow(false);
        }
    }

    public final void z() {
        ((TextView) ((oh5.n) this.f209976m).getValue()).setText(this.f209972f.getContext().getString(R.string.k8_, Integer.valueOf(fi5.d.b((this.f209983t - this.f209982s) / 1000.0f))));
    }
}
