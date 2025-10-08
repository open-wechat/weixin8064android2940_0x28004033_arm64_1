package td1;

import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f363640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f363641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandDesktopContainerView f363642f;

    public f(int i16, int i17, AppBrandDesktopContainerView appBrandDesktopContainerView) {
        this.f363640d = i16;
        this.f363641e = i17;
        this.f363642f = appBrandDesktopContainerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrandDesktopContainerView", "notifyCloseHeader " + this.f363640d + ' ' + this.f363641e, null);
        AppBrandDesktopContainerView appBrandDesktopContainerView = this.f363642f;
        ((AppBrandDesktopView) appBrandDesktopContainerView.f85819f).k1(false);
        m2.j("MicroMsg.AppBrandDesktopContainerView", "hideDesktopViewDirectly", null);
        appBrandDesktopContainerView.contentView.setVisibility(8);
        appBrandDesktopContainerView.f85818e.setVisibility(8);
        ((AppBrandDesktopView) appBrandDesktopContainerView.f85819f).k1(false);
    }
}
