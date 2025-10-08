package dc1;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ne1.h;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f209940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f209941e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f209942f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f209943g;

    public d(f0 f0Var, f0 f0Var2, h0 h0Var, h0 h0Var2) {
        this.f209940d = f0Var;
        this.f209941e = f0Var2;
        this.f209942f = h0Var;
        this.f209943g = h0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("updateSkylineNativeViewSize width:");
        f0 f0Var = this.f209940d;
        sb6.append(f0Var.f292775d);
        sb6.append(" height:");
        f0 f0Var2 = this.f209941e;
        sb6.append(f0Var2.f292775d);
        sb6.append(" viewWrapper:");
        h0 h0Var = this.f209942f;
        sb6.append(h0Var.f292782d);
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", sb6.toString(), null);
        Object obj = h0Var.f292782d;
        if (obj == null) {
            m2.s("MicroMsg.SkylineNativeViewFactoryRichText", "updateSkylineNativeViewSize width:" + f0Var.f292775d + " height:" + f0Var2.f292775d + " fail, viewWrapper is null", null);
            return;
        }
        o.d(obj);
        ViewGroup.LayoutParams layoutParams = ((l) obj).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = f0Var.f292775d;
            layoutParams.height = f0Var2.f292775d;
            Object obj2 = h0Var.f292782d;
            o.d(obj2);
            ((l) obj2).setLayoutParams(layoutParams);
        }
        h hVar = (h) this.f209943g.f292782d;
        MMWebView mMWebView = hVar != null ? hVar.f310725d : null;
        ViewGroup.LayoutParams layoutParams2 = mMWebView != null ? mMWebView.getLayoutParams() : null;
        if (mMWebView == null || layoutParams2 == null) {
            return;
        }
        layoutParams2.width = f0Var.f292775d;
        layoutParams2.height = f0Var2.f292775d;
        mMWebView.setLayoutParams(layoutParams2);
    }
}
