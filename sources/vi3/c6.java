package vi3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c6 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382491d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382492e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382493f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382494g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382495h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382496i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f382497m;

    public c6(li3.a kitContext, ViewGroup parent) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f382491d = kitContext;
        this.f382492e = parent;
        this.f382493f = oh5.h.a(new s5(this));
        this.f382494g = oh5.h.a(new t5(this));
        this.f382495h = oh5.h.a(new a6(this));
        this.f382496i = oh5.h.a(new b6(this));
    }

    public final WeImageView a() {
        Object value = ((oh5.n) this.f382493f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final View b() {
        Object value = ((oh5.n) this.f382494g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View c() {
        Object value = ((oh5.n) this.f382496i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // ki3.r2
    public void onAttach() {
        this.f382497m = false;
    }

    @Override // ki3.r2
    public void onDetach() {
        this.f382497m = true;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        w5 w5Var = new w5(this);
        li3.a aVar = this.f382491d;
        aVar.E3(w5Var);
        aVar.D3(10, new x5(this));
        a().setOnClickListener(new y5(this));
        b().setOnClickListener(new z5(this));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View viewC = c();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
