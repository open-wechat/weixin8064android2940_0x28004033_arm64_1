package xb4;

import android.widget.ImageView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import tb4.a0;
import tb4.c0;
import ui3.z;

/* loaded from: classes13.dex */
public final class s extends ki3.a implements a0 {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f422252f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f422253g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f422254h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f422255i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f422256m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f422257n;

    /* renamed from: o, reason: collision with root package name */
    public long f422258o;

    /* renamed from: p, reason: collision with root package name */
    public long f422259p;

    /* renamed from: q, reason: collision with root package name */
    public long f422260q;

    /* renamed from: r, reason: collision with root package name */
    public long f422261r;

    /* renamed from: s, reason: collision with root package name */
    public long f422262s;

    /* renamed from: t, reason: collision with root package name */
    public kj3.a f422263t;

    /* renamed from: u, reason: collision with root package name */
    public final o f422264u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(EditorPanelHolder holder, z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f422252f = holder;
        oh5.h.a(new m(this));
        this.f422253g = oh5.h.a(new q(this));
        this.f422254h = oh5.h.a(new r(this));
        this.f422255i = oh5.h.a(new i(this));
        this.f422256m = oh5.h.a(new n(this));
        this.f422264u = new o(this, status);
    }

    public final void A(h1 composition) {
        kotlin.jvm.internal.o.g(composition, "composition");
        kj3.a aVar = this.f422263t;
        if (aVar != null) {
            boolean z16 = this.f422257n;
            EditorPanelHolder editorPanelHolder = this.f422252f;
            if (!z16) {
                this.f422257n = true;
                editorPanelHolder.setCloseTouchOutside(true);
                TimeCropViewGroup timeCropViewGroupZ = z();
                o oVar = this.f422264u;
                timeCropViewGroupZ.setCallback(oVar);
                z().setRealTimeCallback(oVar);
                editorPanelHolder.setOnVisibleChangeCallback(new j(this));
                ((ImageView) ((oh5.n) this.f422255i).getValue()).setOnClickListener(new k(this));
                ((ImageView) ((oh5.n) this.f422256m).getValue()).setOnClickListener(new l(this));
            }
            long j16 = 1000;
            long startUs = composition.i().getStartUs() / j16;
            this.f422258o = composition.i().getEndUs() / j16;
            mj3.d dVar = aVar.f290587c;
            long jB = dVar.b();
            long j17 = this.f422258o;
            if (jB > j17) {
                mj3.c cVar = dVar.f305626b;
                cVar.c(cVar.f305622c + (j17 - cVar.a()));
            }
            this.f422259p = dVar.c();
            long jB2 = dVar.b();
            this.f422260q = jB2;
            this.f422261r = this.f422259p;
            this.f422262s = jB2;
            mj3.d dVar2 = new mj3.d(0L, false, 3, null);
            dVar2.d(this.f422261r, this.f422262s);
            aVar.f290586b = dVar2;
            m2.j("MicroMsg.VLogTimeEditPlugin", "time range:" + dVar, null);
            TimeCropViewGroup timeCropViewGroupZ2 = z();
            kj3.a aVar2 = this.f422263t;
            kotlin.jvm.internal.o.d(aVar2);
            long jC = aVar2.f290587c.c();
            kj3.a aVar3 = this.f422263t;
            kotlin.jvm.internal.o.d(aVar3);
            timeCropViewGroupZ2.b(composition, jC, aVar3.f290587c.b());
            editorPanelHolder.setShow(true);
        }
    }

    @Override // tb4.a0
    public void c(long j16) {
        z().setProgress(j16);
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f422252f;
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
            this.f422252f.setShow(false);
        }
    }

    public final TimeCropViewGroup z() {
        return (TimeCropViewGroup) ((oh5.n) this.f422254h).getValue();
    }
}
