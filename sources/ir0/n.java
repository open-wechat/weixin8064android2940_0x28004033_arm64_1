package ir0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f272127a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f272128b;

    /* renamed from: c, reason: collision with root package name */
    public final i f272129c;

    /* renamed from: d, reason: collision with root package name */
    public final float f272130d;

    /* renamed from: e, reason: collision with root package name */
    public fj3.u f272131e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f272132f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f272133g;

    /* renamed from: h, reason: collision with root package name */
    public l f272134h;

    /* renamed from: i, reason: collision with root package name */
    public j f272135i;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f272136j;

    public n(ViewGroup viewGroup, x0 scope, i dataProvider, float f16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(dataProvider, "dataProvider");
        this.f272127a = viewGroup;
        this.f272128b = scope;
        this.f272129c = dataProvider;
        this.f272130d = f16;
    }

    public final c a() {
        fj3.u uVar = this.f272131e;
        if (uVar == null) {
            return null;
        }
        gj3.c centerComponent = uVar.getCenterComponent();
        kotlin.jvm.internal.o.e(centerComponent, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.ui.drawer.component.DefaultDrawerComponent");
        View view = ((gj3.d) centerComponent).f247321b;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.template_panel.MoreTemplateDrawerContentView");
        return (c) view;
    }

    public final void b() {
        f0 f0Var;
        ji5.k kVar;
        int i16;
        int i17;
        c cVarA = a();
        if (cVarA != null && (f0Var = cVarA.f272076g) != null) {
            Iterator it = ((LinkedHashMap) f0Var.f272111h).values().iterator();
            while (it.hasNext()) {
                d0 d0Var = ((e0) it.next()).f272100a;
                if (d0Var.f272096o) {
                    m2.j("MicroMsg.TemplateTabPageView", "notifyIsHidden tab: " + d0Var.f272089e.f261971a, null);
                    d0Var.f272096o = false;
                    if (!kotlin.jvm.internal.o.b(d0Var.f272095n, new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE)) && (i16 = (kVar = d0Var.f272095n).f280342d) <= (i17 = kVar.f280343e)) {
                        while (true) {
                            d0Var.f272093i.x(i16);
                            if (i16 != i17) {
                                i16++;
                            }
                        }
                    }
                }
            }
        }
        fj3.u uVar = this.f272131e;
        if (uVar != null) {
            MMCustomDraggableLayout.a(uVar, false, 1, null);
        }
    }
}
