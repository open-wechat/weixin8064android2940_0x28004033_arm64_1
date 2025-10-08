package vi3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n2 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f382644d;

    /* renamed from: e, reason: collision with root package name */
    public final li3.a f382645e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382646f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382647g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f382648h;

    /* renamed from: i, reason: collision with root package name */
    public kotlinx.coroutines.q2 f382649i;

    /* renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.q2 f382650m;

    public n2(ViewGroup parent, ui3.z status, li3.a kitContext) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        this.f382644d = parent;
        this.f382645e = kitContext;
        this.f382646f = oh5.h.a(new h2(this));
        this.f382647g = oh5.h.a(new g2(this));
        this.f382648h = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
    }

    public final View a() {
        Object value = ((oh5.n) this.f382647g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView b() {
        Object value = ((oh5.n) this.f382646f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final void c(String str) {
        if (a().getVisibility() != 0) {
            kotlinx.coroutines.q2 q2Var = this.f382650m;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            b().setText(str);
            b().setVisibility(0);
            b().animate().alpha(1.0f).start();
            this.f382650m = kotlinx.coroutines.l.d(this.f382648h, null, null, new k2(this, null), 3, null);
        }
    }

    public final void d(View.OnClickListener clickListener) {
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordHintPlugin", "showPermissionAfterHint", null);
        if (b().getVisibility() == 0) {
            kotlinx.coroutines.q2 q2Var = this.f382649i;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.f382649i = kotlinx.coroutines.l.d(this.f382648h, null, null, new m2(this, null), 3, null);
        } else {
            View viewA = a();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordHintPlugin", "showPermissionAfterHint", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordHintPlugin", "showPermissionAfterHint", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a().setOnClickListener(clickListener);
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.q2 q2Var = this.f382650m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.f382649i;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.y0.e(this.f382648h, null, 1, null);
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        a2 a2Var = new a2(this);
        li3.a aVar = this.f382645e;
        aVar.getClass();
        aVar.f298287i.observe(aVar.f298282d, a2Var);
        aVar.E3(new f2(this));
    }
}
