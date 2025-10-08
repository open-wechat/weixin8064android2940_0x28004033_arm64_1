package pi3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class o extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327629f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f327630g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f327631h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327629f = parent;
        this.f327630g = oh5.h.a(new h(this));
        this.f327631h = oh5.h.a(new n(this));
    }

    @Override // ki3.r2
    public void onAttach() {
        View viewZ = z();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewZ, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBackPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewZ.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewZ, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBackPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.g gVar = this.f327631h;
        ((qe0.u0) ((oh5.n) gVar).getValue()).N3(2, new j(this));
        ((qe0.u0) ((oh5.n) gVar).getValue()).N3(3, new k(this));
        ((qe0.u0) ((oh5.n) gVar).getValue()).N3(4, new l(this));
        ((qe0.u0) ((oh5.n) gVar).getValue()).O3(1, new m(this));
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        z().setOnClickListener(new i(this));
    }

    public final View z() {
        Object value = ((oh5.n) this.f327630g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
