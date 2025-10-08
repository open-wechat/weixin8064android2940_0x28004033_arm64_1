package pi3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.r3;

/* loaded from: classes3.dex */
public final class e3 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327564f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f327565g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f327566h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f327567i;

    /* renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f327568m;

    /* renamed from: n, reason: collision with root package name */
    public kotlinx.coroutines.q2 f327569n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f327570o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327564f = parent;
        this.f327565g = oh5.h.a(new r2(this));
        this.f327566h = oh5.h.a(new d3(this));
        this.f327567i = oh5.h.a(new s2(this));
        this.f327568m = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
        this.f327570o = oh5.h.a(new c3(this));
    }

    public final View A() {
        Object value = this.f327565g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView B() {
        Object value = this.f327567i.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final qe0.u0 C() {
        return (qe0.u0) ((oh5.n) this.f327570o).getValue();
    }

    public final WeImageView D() {
        Object value = ((oh5.n) this.f327566h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    @Override // ki3.r2
    public void onAttach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoUndoPlugin", "onAttach", null);
        View viewA = A();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        C().N3(2, new v2(this));
        C().N3(3, new w2(this));
        C().N3(4, new x2(this));
        C().O3(1, new y2(this));
        this.f327569n = kotlinx.coroutines.l.d(this.f327568m, null, null, new b3(this, null), 3, null);
    }

    @Override // ki3.r2
    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoUndoPlugin", "onDetach", null);
        kotlinx.coroutines.q2 q2Var = this.f327569n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        if (D().isEnabled()) {
            z(D(), false);
        }
        if (B().isEnabled()) {
            z(B(), false);
        }
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        D().setOnClickListener(new t2(this));
        B().setOnClickListener(new u2(this));
    }

    public final void z(WeImageView view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoUndoPlugin", "changeUndoState >> " + z16, null);
        view.setEnabled(z16);
        view.setIconColor(is4.a.d(this.f327564f.getContext(), z16 ? R.color.f36102ac5 : R.color.ac6));
    }
}
