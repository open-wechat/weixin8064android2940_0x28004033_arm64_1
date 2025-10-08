package dc1;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.skyline.nativeview.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ne1.h;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f209929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f209930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f209931f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f209932g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f209933h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f209934i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f209935m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ga1.f f209936n;

    public b(h0 h0Var, SurfaceTexture surfaceTexture, int i16, int i17, h0 h0Var2, View view, String str, ga1.f fVar) {
        this.f209929d = h0Var;
        this.f209930e = surfaceTexture;
        this.f209931f = i16;
        this.f209932g = i17;
        this.f209933h = h0Var2;
        this.f209934i = view;
        this.f209935m = str;
        this.f209936n = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        SurfaceTexture surfaceTexture = this.f209930e;
        o.d(surfaceTexture);
        l lVar = new l(context, surfaceTexture);
        h0 h0Var = this.f209929d;
        h0Var.f292782d = lVar;
        Object obj = h0Var.f292782d;
        o.d(obj);
        l lVar2 = (l) obj;
        int i16 = this.f209931f;
        lVar2.f83716h = i16;
        int i17 = this.f209932g;
        lVar2.f83717i = i17;
        SurfaceTexture surfaceTexture2 = lVar2.f83718m;
        if (surfaceTexture2 != null) {
            surfaceTexture2.setDefaultBufferSize(i16, i17);
        }
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        h hVar = new h(context2, new a(this.f209936n));
        h0 h0Var2 = this.f209933h;
        h0Var2.f292782d = hVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17);
        Object obj2 = h0Var.f292782d;
        o.d(obj2);
        ((l) obj2).setLayoutParams(layoutParams);
        Object obj3 = h0Var.f292782d;
        o.d(obj3);
        Object obj4 = h0Var2.f292782d;
        o.d(obj4);
        MMWebView mMWebView = ((h) obj4).f310725d;
        mMWebView.setImportantForAccessibility(4);
        mMWebView.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
        ((l) obj3).addView(mMWebView);
        View view = this.f209934i;
        o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view).addView((View) h0Var.f292782d);
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "create params:" + this.f209935m + " done", null);
    }
}
