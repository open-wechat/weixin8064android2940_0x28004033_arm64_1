package xq0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class l extends a {

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f426494g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f426495h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f426496i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f426497m;

    /* renamed from: n, reason: collision with root package name */
    public final ij0.i f426498n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f426499o;

    /* renamed from: p, reason: collision with root package name */
    public String f426500p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.c4 f426501q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(View favoriteView, jr0.z7 templateCorePlugin) {
        super(favoriteView);
        kotlin.jvm.internal.o.g(favoriteView, "favoriteView");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        oh5.i iVar = oh5.i.f319905f;
        oh5.g gVarB = oh5.h.b(iVar, new g(this));
        oh5.g gVarB2 = oh5.h.b(iVar, new f(this));
        this.f426494g = gVarB2;
        this.f426495h = oh5.h.b(iVar, new e(this));
        oh5.g gVarB3 = oh5.h.b(iVar, new h(this));
        oh5.g gVarB4 = oh5.h.b(iVar, new j(this));
        this.f426496i = gVarB4;
        oh5.g gVarB5 = oh5.h.b(iVar, new i(this));
        this.f426497m = gVarB5;
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f426498n = fVar.a();
        this.f426500p = "";
        Object value = gVarB4.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((WeImageView) value).setEnableColorFilter(false);
        Object value2 = gVarB3.getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new d(this, templateCorePlugin));
        setVisibility(8);
        Object value3 = gVarB.getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        sj.a((TextView) value3);
        Object value4 = gVarB2.getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        sj.a((TextView) value4);
        Object value5 = gVarB5.getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        sj.a((TextView) value5);
    }

    public final void b() {
        if (this.f426202f) {
            View view = this.f426200d;
            view.setTag(Integer.valueOf(view.getVisibility()));
            View view2 = this.f426200d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "clearVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "clearVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void c() {
        if (this.f426202f) {
            View view = this.f426200d;
            Object tag = view.getTag();
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "resumeVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "resumeVisibility", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f426200d.setTag(null);
            }
        }
    }

    public final void d(float f16) {
        View view = this.f426200d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "setAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "setAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void e(boolean z16) {
        View view = this.f426200d;
        view.setEnabled(z16);
        MapExpandKt.visitChild(view, new k(z16));
        View view2 = this.f426200d;
        float f16 = z16 ? 1.0f : 0.7f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "setEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin", "setEnabled", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void f() {
        boolean z16 = this.f426499o;
        oh5.g gVar = this.f426497m;
        oh5.g gVar2 = this.f426496i;
        if (z16) {
            Object value = gVar2.getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((WeImageView) value).setImageResource(R.drawable.cwl);
            Object value2 = gVar.getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            ((TextView) value2).setText(R.string.n27);
            return;
        }
        Object value3 = gVar2.getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((WeImageView) value3).setImageResource(R.drawable.cwm);
        Object value4 = gVar.getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((TextView) value4).setText(R.string.n28);
    }
}
