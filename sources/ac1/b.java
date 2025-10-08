package ac1;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.shortlink.AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f2267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f2268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams f2269f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f2270g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(m mVar, Activity activity, AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams absWxaShortLinkLauncher$WxaShortLinkLaunchParams, di5.l lVar) {
        super(1);
        this.f2267d = mVar;
        this.f2268e = activity;
        this.f2269f = absWxaShortLinkLauncher$WxaShortLinkLaunchParams;
        this.f2270g = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f2267d.c(this.f2268e, this.f2269f.f83674h, zBooleanValue);
        di5.l lVar = this.f2270g;
        if (lVar != null) {
            lVar.invoke(zBooleanValue ? f0.f2295d : f0.f2301m);
        }
        return oh5.f0.f319900a;
    }
}
