package tb4;

import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.plugin.vlog.ui.widget.MultiEditCropLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class x2 implements b3, a0 {

    /* renamed from: d, reason: collision with root package name */
    public final c3 f363351d;

    /* renamed from: e, reason: collision with root package name */
    public final String f363352e;

    /* renamed from: f, reason: collision with root package name */
    public final View f363353f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.vlog.model.i1 f363354g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.vlog.model.h1 f363355h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f363356i;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f363357m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f363358n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f363359o;

    /* renamed from: p, reason: collision with root package name */
    public c0 f363360p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f363361q;

    /* renamed from: r, reason: collision with root package name */
    public final r2 f363362r;

    /* renamed from: s, reason: collision with root package name */
    public final v2 f363363s;

    public x2(c3 provider) {
        kotlin.jvm.internal.o.g(provider, "provider");
        this.f363351d = provider;
        this.f363352e = "MicroMsg.MultiVideoPreview";
        this.f363353f = new View(((y) provider).f363365a.f363151i.getContext());
        this.f363356i = new RectF();
        this.f363357m = new RectF();
        this.f363361q = new s2(this);
        this.f363362r = new r2(this);
        this.f363363s = new v2(this);
    }

    public final void a() {
        com.tencent.mm.plugin.vlog.model.i1 i1Var = this.f363354g;
        if (i1Var == null) {
            return;
        }
        int i16 = i1Var.f165550f;
        int i17 = i1Var.f165551g;
        c3 c3Var = this.f363351d;
        MultiEditCropLayout multiEditCropLayout = ((y) c3Var).f363365a.f363148f;
        com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
        multiEditCropLayout.setMaxScaleValue(yVar.f165717f);
        ((y) c3Var).f363365a.f363148f.setMinScaleValue(yVar.f165718g);
        boolean zIsEmpty = ((y) c3Var).f363365a.f363148f.getContentRect().isEmpty();
        ((y) c3Var).f363365a.f363148f.getContentRect().set(yVar.f165715d);
        ((y) c3Var).f363365a.f363148f.getContentRect().offset(0, (int) this.f363356i.top);
        ((y) c3Var).f363365a.f363148f.E(this.f363353f, i16, i17, yVar.f165712a, j55.k.f277378e, new w2(zIsEmpty));
        com.tencent.mm.sdk.platformtools.m2.j(this.f363352e, "updateVideoCrop, viewWidth:" + i16 + ", viewHeight:" + i17, null);
    }

    @Override // tb4.a0
    public void c(long j16) {
        com.tencent.mm.plugin.vlog.model.i1 i1Var;
        ra5.p pVar;
        ArrayList arrayList;
        Object next;
        if (this.f363358n) {
            com.tencent.mm.plugin.vlog.model.h1 h1Var = this.f363355h;
            if (h1Var == null || (arrayList = h1Var.f165526c) == null) {
                i1Var = null;
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    l65.j jVar = ((com.tencent.mm.plugin.vlog.model.i1) next).f165556l;
                    if (jVar.f296189d <= j16 && jVar.f296190e > j16) {
                        break;
                    }
                }
                i1Var = (com.tencent.mm.plugin.vlog.model.i1) next;
            }
            if (kotlin.jvm.internal.o.b(i1Var, this.f363354g)) {
                return;
            }
            kb4.g gVar = kb4.g.f288272a;
            kb4.a aVar = kb4.g.f288276e;
            if (((aVar == null || (pVar = aVar.f288262a) == null) ? -1L : pVar.f343884a) > 0) {
                ((y) this.f363351d).f363365a.f363163x.setText(vb4.b.f380871a.b(gVar.a(i1Var != null ? i1Var.f165545a : null)));
            }
            ah0.v.V(new t2(this, i1Var));
        }
    }

    @Override // tb4.a0
    public void h(c0 c0Var) {
    }

    @Override // tb4.a0
    public void onFinish() {
    }
}
