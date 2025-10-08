package dc4;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;

/* loaded from: classes7.dex */
public final class f0 extends ki3.a implements tb4.a0 {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f210002f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f210003g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f210004h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f210005i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f210006m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f210007n;

    /* renamed from: o, reason: collision with root package name */
    public long f210008o;

    /* renamed from: p, reason: collision with root package name */
    public long f210009p;

    /* renamed from: q, reason: collision with root package name */
    public long f210010q;

    /* renamed from: r, reason: collision with root package name */
    public long f210011r;

    /* renamed from: s, reason: collision with root package name */
    public long f210012s;

    /* renamed from: t, reason: collision with root package name */
    public kj3.a f210013t;

    /* renamed from: u, reason: collision with root package name */
    public final b0 f210014u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(EditorPanelHolder holder, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f210002f = holder;
        oh5.h.a(new z(this));
        this.f210003g = oh5.h.a(new d0(this));
        this.f210004h = oh5.h.a(new e0(this));
        this.f210005i = oh5.h.a(new v(this));
        this.f210006m = oh5.h.a(new a0(this));
        this.f210014u = new b0(this, status);
    }

    @Override // tb4.a0
    public void c(long j16) {
        z().getVisibility();
        z().setProgress(j16);
    }

    @Override // tb4.a0
    public void h(tb4.c0 c0Var) {
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f210002f;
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
            this.f210002f.setShow(false);
        }
    }

    public final TimeCropViewGroup z() {
        return (TimeCropViewGroup) ((oh5.n) this.f210004h).getValue();
    }
}
