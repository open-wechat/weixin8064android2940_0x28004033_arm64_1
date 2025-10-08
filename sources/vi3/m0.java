package vi3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m0 implements ki3.r2, androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382619d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f382620e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f382621f;

    public m0(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382619d = kitContext;
        this.f382620e = oh5.h.a(new l0(parent));
    }

    public final View a() {
        Object value = ((oh5.n) this.f382620e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitNineGridPlugin", "onChanged >> " + cVar, null);
        if (cVar == null) {
            return;
        }
        View viewA = a();
        int i16 = cVar.f298294b ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitNineGridPlugin", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/MenuInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitNineGridPlugin", "onChanged", "(Lcom/tencent/mm/plugin/recordvideo/plugin/context/MenuInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f382619d.E3(new k0(this));
    }
}
