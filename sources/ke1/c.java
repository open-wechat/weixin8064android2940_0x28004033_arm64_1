package ke1;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public abstract class c {

    /* renamed from: d */
    public b f288792d;

    public final b b(boolean z16) {
        ViewGroup viewGroup;
        g1 g1VarD;
        com.tencent.mm.plugin.appbrand.jsapi.t tVar;
        b bVar = this.f288792d;
        if (bVar != null) {
            return bVar;
        }
        com.tencent.mm.plugin.appbrand.jsapi.picker.k kVar = (com.tencent.mm.plugin.appbrand.jsapi.picker.k) this;
        try {
            viewGroup = ((ba) ((com.tencent.mm.plugin.appbrand.jsapi.t) kVar.f77858f.get()).getCustomViewContainer()).f81391a;
        } catch (NullPointerException unused) {
            m2.s("MicroMsg.AppBrand.JsApiPickerHandler", "getInvokerView: return a null invoker view", null);
            viewGroup = null;
        }
        if (viewGroup == null || (g1VarD = g1.d(viewGroup)) == null) {
            return null;
        }
        int i16 = b.f288791w;
        b bVar2 = (b) g1VarD.getRootView().findViewById(R.id.z2);
        if (bVar2 == null && z16) {
            bVar2 = new b(viewGroup.getContext());
            WeakReference weakReference = kVar.f77858f;
            if (weakReference != null && (tVar = (com.tencent.mm.plugin.appbrand.jsapi.t) weakReference.get()) != null) {
                bVar2.setOrientationGetter(com.tencent.mm.plugin.appbrand.jsapi.picker.k.f77856i.a(tVar));
            }
        }
        g1VarD.a(bVar2, true);
        return bVar2;
    }

    public final com.tencent.mm.plugin.appbrand.jsapi.picker.f c(Class cls) {
        cls.getSimpleName();
        b bVarB = b(true);
        this.f288792d = bVarB;
        if (bVarB == null) {
            return null;
        }
        try {
            bVarB.setPickerImpl((com.tencent.mm.plugin.appbrand.jsapi.picker.f) cls.getDeclaredConstructor(Context.class).newInstance(bVarB.getContext()));
            return bVarB.getPicker();
        } catch (Exception unused) {
            return null;
        }
    }
}
