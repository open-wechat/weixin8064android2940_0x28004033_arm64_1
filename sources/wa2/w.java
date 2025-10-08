package wa2;

import android.view.View;
import android.view.ViewTreeObserver;
import ba2.s1;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w implements s1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f390187a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f390188b;

    /* renamed from: c, reason: collision with root package name */
    public final n f390189c;

    /* renamed from: d, reason: collision with root package name */
    public final n f390190d;

    /* renamed from: e, reason: collision with root package name */
    public final m f390191e;

    /* renamed from: f, reason: collision with root package name */
    public final m f390192f;

    /* renamed from: g, reason: collision with root package name */
    public final aj0.c f390193g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f390194h;

    public w(View root, m0 pluginAbility) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f390187a = root;
        this.f390188b = pluginAbility;
        View viewFindViewById = root.findViewById(R.id.eob);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390189c = new n(viewFindViewById);
        View viewFindViewById2 = root.findViewById(R.id.eod);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390190d = new n(viewFindViewById2);
        View viewFindViewById3 = root.findViewById(R.id.f41119eo2);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        m mVar = new m(viewFindViewById3);
        this.f390191e = mVar;
        View viewFindViewById4 = root.findViewById(R.id.f41120eo3);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        m mVar2 = new m(viewFindViewById4);
        this.f390192f = mVar2;
        this.f390193g = pluginAbility.n();
        this.f390194h = true;
        o oVar = new o(this);
        mVar.f390160g.setOnClickListener(new k(oVar, this));
        mVar2.f390160g.setOnClickListener(new l(oVar, this));
    }

    public final m b() {
        return this.f390194h ? this.f390191e : this.f390192f;
    }

    public final n c() {
        return this.f390194h ? this.f390189c : this.f390190d;
    }

    public void d(di5.a aVar) {
        if (b().f390154a.getVisibility() == 8) {
            return;
        }
        ah0.v.V(new q(this, aVar));
    }

    public void e(di5.a aVar) {
        if (c().f390164a.getVisibility() == 8) {
            return;
        }
        ah0.v.V(new s(this, aVar));
    }

    public final void f(boolean z16) {
        this.f390194h = z16;
        this.f390191e.f390154a.setTranslationX(0.0f);
        this.f390189c.f390164a.setTranslationX(0.0f);
        this.f390192f.f390154a.setTranslationX(0.0f);
        this.f390190d.f390164a.setTranslationX(0.0f);
        ViewTreeObserver viewTreeObserver = this.f390187a.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(new t(this));
        }
    }

    public void g(int i16) {
        View view = this.f390187a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
