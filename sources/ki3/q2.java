package ki3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q2 implements View.OnClickListener, r2 {

    /* renamed from: d */
    public final ui3.z f290204d;

    /* renamed from: e */
    public final j2 f290205e;

    /* renamed from: f */
    public final oh5.g f290206f;

    /* renamed from: g */
    public final oh5.g f290207g;

    /* renamed from: h */
    public final oh5.g f290208h;

    /* renamed from: i */
    public final oh5.g f290209i;

    public q2(ViewGroup container, ui3.z status, j2 actionProxy) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(actionProxy, "actionProxy");
        this.f290204d = status;
        this.f290205e = actionProxy;
        oh5.g gVarA = oh5.h.a(new p2(container));
        this.f290206f = oh5.h.a(new k2(container));
        oh5.g gVarA2 = oh5.h.a(new l2(container));
        this.f290207g = gVarA2;
        oh5.g gVarA3 = oh5.h.a(new o2(container));
        this.f290208h = gVarA3;
        oh5.g gVarA4 = oh5.h.a(new m2(container));
        this.f290209i = gVarA4;
        oh5.g gVarA5 = oh5.h.a(new n2(container));
        a().setVisibility(0);
        Object value = ((oh5.n) gVarA2).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        Object value2 = ((oh5.n) gVarA2).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((ImageView) value).setImageDrawable(gk.e(((ImageView) value2).getContext(), R.raw.icons_filled_clip, -1));
        Object value3 = ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((TextView) value3).setTextColor(-1);
        a().setOnClickListener(this);
        Object value4 = ((oh5.n) gVarA3).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((View) value4).setOnClickListener(new g2(this));
        Object value5 = ((oh5.n) gVarA4).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((View) value5).setOnClickListener(new h2(this));
        Object value6 = ((oh5.n) gVarA5).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((View) value6).setOnClickListener(new i2(this));
    }

    public final ViewGroup a() {
        Object value = this.f290206f.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewGroup) value;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f290204d, ui3.y.A1, null, 2, null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.b(10);
        yi3.h.c(hVar, "KEY_CLICK_CROP_COUNT_INT", 0, 2, null);
        ViewGroup viewGroupA = a();
        Object value = ((oh5.n) this.f290207g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        viewGroupA.announceForAccessibility(is4.a.r(((ImageView) value).getContext(), R.string.gv));
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditWebViewScreenshotPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        a().setVisibility(i16);
    }
}
