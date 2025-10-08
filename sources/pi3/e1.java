package pi3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.r3;

/* loaded from: classes3.dex */
public final class e1 extends ki3.a implements View.OnClickListener {

    /* renamed from: f */
    public final ViewGroup f327553f;

    /* renamed from: g */
    public final oh5.g f327554g;

    /* renamed from: h */
    public final oh5.g f327555h;

    /* renamed from: i */
    public final oh5.g f327556i;

    /* renamed from: m */
    public final oh5.g f327557m;

    /* renamed from: n */
    public final oh5.g f327558n;

    /* renamed from: o */
    public final oh5.g f327559o;

    /* renamed from: p */
    public final kotlinx.coroutines.x0 f327560p;

    /* renamed from: q */
    public kotlinx.coroutines.q2 f327561q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327553f = parent;
        this.f327554g = oh5.h.a(new r0(this));
        this.f327555h = oh5.h.a(new o0(this));
        this.f327556i = oh5.h.a(new p0(this));
        this.f327557m = oh5.h.a(new s0(this));
        this.f327558n = oh5.h.a(new q0(this));
        this.f327559o = oh5.h.a(new d1(this));
        this.f327560p = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null)));
    }

    public final qe0.u0 A() {
        return (qe0.u0) this.f327559o.getValue();
    }

    @Override // ki3.r2
    public void onAttach() {
        View viewZ = z();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewZ, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoFuncPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewZ.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewZ, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoFuncPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        A().N3(3, new t0(this));
        A().N3(5, new u0(this));
        A().N3(2, new v0(this));
        A().N3(4, new w0(this));
        A().N3(1, new x0(this));
        A().O3(1, new y0(this));
        this.f327561q = kotlinx.coroutines.l.d(this.f327560p, null, null, new c1(this, null), 3, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoFuncPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        int id6 = v16.getId();
        if (id6 == R.id.pzk) {
            qe0.u0.S3(A(), 1, null, 2, null);
        } else if (id6 == R.id.pv0) {
            qe0.u0.S3(A(), 4, null, 2, null);
            yi3.h hVar = yi3.h.f437076a;
            hVar.b(10);
            yi3.h.c(hVar, "KEY_CLICK_CROP_COUNT_INT", 0, 2, null);
        } else if (id6 == R.id.pz0) {
            qe0.u0.S3(A(), 5, null, 2, null);
        } else if (id6 == R.id.d8n) {
            gi3.c cVar = gi3.e.f247261c.f247262a;
            if (cVar != null && (cVar instanceof ci3.g)) {
                qe0.u0 u0VarA = A();
                kotlinx.coroutines.l.d(u0VarA.f335961p, null, null, new qe0.o0(u0VarA, null), 3, null);
                u0VarA.f335957i = new qe0.z();
            }
            A().R3(6, Boolean.TRUE);
            yi3.h.f437076a.b(12);
            yi3.h.f437079d.f57953i = System.currentTimeMillis();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoFuncPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        kotlinx.coroutines.q2 q2Var = this.f327561q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.e(this.f327560p, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        Object value = ((oh5.n) this.f327555h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageView) value).setOnClickListener(this);
        Object value2 = ((oh5.n) this.f327556i).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((WeImageView) value2).setOnClickListener(this);
        Object value3 = ((oh5.n) this.f327557m).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((WeImageView) value3).setOnClickListener(this);
        Object value4 = ((oh5.n) this.f327558n).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((View) value4).setOnClickListener(this);
        ViewGroup.LayoutParams layoutParams = z().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int iC = nk.c(z().getContext());
        layoutParams2.bottomMargin += nk.c(z().getContext());
        z().setLayoutParams(layoutParams2);
        A().f335957i.f336000m += iC;
    }

    public final View z() {
        Object value = this.f327554g.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
