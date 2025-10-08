package dc1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import ne1.h;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f209937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f209938e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f209939f;

    public c(h0 h0Var, h0 h0Var2, String str) {
        this.f209937d = h0Var;
        this.f209938e = h0Var2;
        this.f209939f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = (h) this.f209937d.f292782d;
        if (hVar != null) {
            hVar.b();
        }
        h0 h0Var = this.f209938e;
        l lVar = (l) h0Var.f292782d;
        ViewParent parent = lVar != null ? lVar.getParent() : null;
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "removeWithParams params:" + this.f209939f + " parentView:" + parent, null);
        if (parent == null || !(parent instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) parent).removeView((View) h0Var.f292782d);
    }
}
