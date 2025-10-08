package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f277583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f277584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f277585f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f277586g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u0 f277587h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277588i;

    public t0(t8 t8Var, u2 u2Var, boolean z16, int i16, u0 u0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f277583d = t8Var;
        this.f277584e = u2Var;
        this.f277585f = z16;
        this.f277586g = i16;
        this.f277587h = u0Var;
        this.f277588i = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        t8 t8Var = this.f277583d;
        eb1.l lVar = null;
        if (t8Var.getRuntime().d0() == null) {
            m2.s("JsApiSetNavigateBackConfirmDialog", "pageContainer is null, return", null);
            return;
        }
        u2 u2Var = this.f277584e;
        String currentUrl = u2Var != null ? u2Var.getCurrentUrl() : null;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        if (TextUtils.equals(currentUrl, currentPage != null ? currentPage.getCurrentUrl() : null)) {
            boolean z16 = this.f277585f;
            if (z16) {
                arrayList = new ArrayList();
                Iterator it = ph5.c0.i("scene_actionbar_back", "scene_back_key_pressed", "scene_jsapi_navigate_back").iterator();
                while (it.hasNext()) {
                    arrayList.add(new eb1.m(z16, (String) it.next()));
                }
            } else {
                arrayList = null;
            }
            u2 currentPage2 = t8Var.getRuntime().d0().getCurrentPage();
            if (currentPage2 != null) {
                eb1.n nVar = eb1.n.f220067e;
                if (arrayList != null) {
                    Object element = this.f277588i.f292782d;
                    kotlin.jvm.internal.o.f(element, "element");
                    lVar = new eb1.l((String) element, arrayList);
                }
                currentPage2.J(nVar, lVar);
            }
            t8Var.a(this.f277586g, this.f277587h.o("ok"));
        }
    }
}
