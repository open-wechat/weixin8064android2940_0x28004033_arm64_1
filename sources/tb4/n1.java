package tb4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.plugin.timecrop.TimeCropViewGroup;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class n1 implements ki3.r2, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f363216d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f363217e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.vlog.model.u0 f363218f;

    /* renamed from: g, reason: collision with root package name */
    public final k0 f363219g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f363220h;

    /* renamed from: i, reason: collision with root package name */
    public final EditorPanelHolder f363221i;

    /* renamed from: m, reason: collision with root package name */
    public final EditorPanelHolder f363222m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f363223n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f363224o;

    /* renamed from: p, reason: collision with root package name */
    public final p0 f363225p;

    /* renamed from: q, reason: collision with root package name */
    public final GridLayoutManager f363226q;

    /* renamed from: r, reason: collision with root package name */
    public final jb4.c f363227r;

    /* renamed from: s, reason: collision with root package name */
    public jb4.b f363228s;

    /* renamed from: t, reason: collision with root package name */
    public final c1 f363229t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f363230u;

    public n1(ViewGroup parent, ui3.z status, com.tencent.mm.plugin.vlog.model.u0 model, k0 previewPlugin) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(previewPlugin, "previewPlugin");
        this.f363216d = parent;
        this.f363217e = status;
        this.f363218f = model;
        this.f363219g = previewPlugin;
        ImageView imageView = (ImageView) parent.findViewById(R.id.d7m);
        this.f363220h = imageView;
        EditorPanelHolder editorPanelHolder = (EditorPanelHolder) parent.findViewById(R.id.d8k);
        this.f363221i = editorPanelHolder;
        EditorPanelHolder timePanelHolder = (EditorPanelHolder) parent.findViewById(R.id.d8l);
        this.f363222m = timePanelHolder;
        this.f363223n = oh5.h.a(new l1(this));
        this.f363224o = oh5.h.a(new m1(this));
        this.f363225p = new p0();
        this.f363226q = new GridLayoutManager(parent.getContext(), 5);
        this.f363227r = new jb4.c();
        kotlin.jvm.internal.o.f(timePanelHolder, "timePanelHolder");
        c1 c1Var = new c1(timePanelHolder, status);
        this.f363229t = c1Var;
        imageView.setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_magic, is4.a.d(parent.getContext(), R.color.a9z)));
        imageView.setOnClickListener(this);
        previewPlugin.L(c1Var);
        editorPanelHolder.setOnVisibleChangeCallback(new h1(this));
    }

    public static final void a(n1 n1Var, jb4.b bVar) {
        n1Var.f363228s = bVar;
        n1Var.f363219g.N(bVar.f279042d, bVar.f279043e);
        long j16 = bVar.f279042d;
        long j17 = bVar.f279043e;
        c1 c1Var = n1Var.f363229t;
        c1Var.f363052o = j16;
        c1Var.f363053p = j17;
        c1Var.f363054q = j16;
        c1Var.f363055r = j17;
        com.tencent.mm.plugin.vlog.model.h1 composition = n1Var.f363218f.f165671t;
        kotlin.jvm.internal.o.g(composition, "composition");
        boolean z16 = c1Var.f363051n;
        oh5.g gVar = c1Var.f363048h;
        EditorPanelHolder editorPanelHolder = c1Var.f363044d;
        if (!z16) {
            c1Var.f363051n = true;
            editorPanelHolder.setCloseTouchOutside(false);
            TimeCropViewGroup timeCropViewGroup = (TimeCropViewGroup) ((oh5.n) gVar).getValue();
            z0 z0Var = c1Var.f363057t;
            timeCropViewGroup.setCallback(z0Var);
            ((TimeCropViewGroup) ((oh5.n) gVar).getValue()).setRealTimeCallback(z0Var);
            editorPanelHolder.setOnVisibleChangeCallback(new t0(c1Var));
            ((View) ((oh5.n) c1Var.f363049i).getValue()).setOnClickListener(new u0(c1Var));
            ((View) ((oh5.n) c1Var.f363050m).getValue()).setOnClickListener(new v0(c1Var));
            c1Var.a().findViewById(R.id.j7t).setOnClickListener(new w0(c1Var));
            c1Var.a().findViewById(R.id.j7u).setOnClickListener(new x0(c1Var));
        }
        long j18 = 1000;
        if (c1Var.f363053p > composition.i().getEndUs() / j18) {
            long endUs = composition.i().getEndUs() / j18;
            c1Var.f363053p = endUs;
            c1Var.f363055r = endUs;
        }
        ((TimeCropViewGroup) ((oh5.n) gVar).getValue()).b(composition, c1Var.f363052o, c1Var.f363053p);
        editorPanelHolder.setShow(true);
        c1Var.f363056s = new i1(n1Var);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        jb4.b bVar;
        EditorPanelHolder editorPanelHolder = this.f363221i;
        if (editorPanelHolder.h()) {
            editorPanelHolder.setShow(false);
            return true;
        }
        EditorPanelHolder editorPanelHolder2 = this.f363222m;
        if (!editorPanelHolder2.h()) {
            return false;
        }
        c1 c1Var = this.f363229t;
        long j16 = c1Var.f363052o;
        c1Var.f363054q = j16;
        long j17 = c1Var.f363053p;
        c1Var.f363055r = j17;
        r0 r0Var = c1Var.f363056s;
        if (r0Var != null && (bVar = ((i1) r0Var).f363133a.f363228s) != null) {
            bVar.f279042d = j16;
            bVar.f279043e = j17;
            ra5.y yVar = bVar.f279041c;
            if (yVar != null) {
                yVar.b(j16, j17);
            }
        }
        r0 r0Var2 = c1Var.f363056s;
        if (r0Var2 != null) {
            ((i1) r0Var2).b();
        }
        editorPanelHolder2.setShow(false);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditMagicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorPanelHolder editorPanelHolder = this.f363221i;
        if (editorPanelHolder.h()) {
            editorPanelHolder.setShow(false);
        } else {
            boolean z16 = this.f363230u;
            p0 p0Var = this.f363225p;
            if (!z16) {
                this.f363230u = true;
                View view2 = (View) ((oh5.n) this.f363223n).getValue();
                kotlin.jvm.internal.o.f(view2, "<get-panelRoot>(...)");
                EditorPanelHolder.k(editorPanelHolder, view2, null, 2, null);
                editorPanelHolder.setCloseTouchOutside(true);
                oh5.g gVar = this.f363224o;
                ((RecyclerView) ((oh5.n) gVar).getValue()).setAdapter(p0Var);
                RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
                GridLayoutManager gridLayoutManager = this.f363226q;
                recyclerView.setLayoutManager(gridLayoutManager);
                gridLayoutManager.B = new j1(this);
                p0Var.f363251e = new k1(this);
            }
            p0Var.v(this.f363227r.a());
            editorPanelHolder.setShow(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditMagicPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        boolean zC = com.tencent.mm.plugin.vlog.model.v0.c();
        ImageView imageView = this.f363220h;
        if (zC) {
            imageView.setVisibility(i16);
        } else {
            imageView.setVisibility(8);
        }
    }
}
