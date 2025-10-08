package qw2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveResult;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class p0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f340633a;

    public p0(Context context) {
        this.f340633a = context;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        if (((GameLiveAppbrandProcessService$EnterFinderLiveResult) appBrandProxyUIProcessTask$ProcessResult).f133557d != 0) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f340633a);
            r1Var.t(is4.a.r(a3.f181960a, R.string.a0p));
            r1Var.g(is4.a.r(a3.f181960a, R.string.a0o));
            r1Var.m(R.string.a0q);
            r1Var.a(true);
            r1Var.o();
        }
    }
}
