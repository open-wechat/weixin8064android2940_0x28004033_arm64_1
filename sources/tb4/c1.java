package tb4;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;

/* loaded from: classes7.dex */
public final class c1 implements ki3.r2, a0 {

    /* renamed from: d, reason: collision with root package name */
    public final EditorPanelHolder f363044d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f363045e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f363046f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f363047g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363048h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f363049i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f363050m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f363051n;

    /* renamed from: o, reason: collision with root package name */
    public long f363052o;

    /* renamed from: p, reason: collision with root package name */
    public long f363053p;

    /* renamed from: q, reason: collision with root package name */
    public long f363054q;

    /* renamed from: r, reason: collision with root package name */
    public long f363055r;

    /* renamed from: s, reason: collision with root package name */
    public r0 f363056s;

    /* renamed from: t, reason: collision with root package name */
    public final z0 f363057t;

    public c1(EditorPanelHolder holder, ui3.z status) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363044d = holder;
        this.f363045e = status;
        this.f363047g = oh5.h.a(new a1(this));
        this.f363048h = oh5.h.a(new b1(this));
        this.f363049i = oh5.h.a(new s0(this));
        this.f363050m = oh5.h.a(new y0(this));
        this.f363057t = new z0(this);
    }

    public final View a() {
        return (View) ((oh5.n) this.f363047g).getValue();
    }

    @Override // tb4.a0
    public void c(long j16) {
        ((TimeCropViewGroup) ((oh5.n) this.f363048h).getValue()).setProgress(j16);
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
        this.f363046f = c0Var;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f363044d;
        if (!editorPanelHolder.h()) {
            return false;
        }
        r0 r0Var = this.f363056s;
        if (r0Var != null) {
            ((i1) r0Var).b();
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
            r0 r0Var = this.f363056s;
            if (r0Var != null) {
                ((i1) r0Var).b();
            }
            this.f363044d.setShow(false);
        }
    }
}
