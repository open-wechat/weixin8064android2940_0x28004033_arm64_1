package p62;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;
import java.util.ArrayList;
import wq4.py2;
import wq4.qy2;
import wq4.ty2;

/* loaded from: classes13.dex */
public final class o3 implements k3 {

    /* renamed from: d */
    public final View f325009d;

    /* renamed from: e */
    public final Context f325010e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f325011f;

    /* renamed from: g */
    public l3 f325012g;

    /* renamed from: h */
    public py2 f325013h;

    /* renamed from: i */
    public boolean f325014i;

    /* renamed from: m */
    public boolean f325015m;

    public o3(View viewRoot, Context context, tb2.e liveData, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i plugin) {
        kotlin.jvm.internal.o.g(viewRoot, "viewRoot");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f325009d = viewRoot;
        this.f325010e = context;
        this.f325011f = plugin;
    }

    public final boolean c() {
        qy2 qy2Var;
        ty2 ty2Var;
        py2 py2Var = this.f325013h;
        if (py2Var != null && (qy2Var = (qy2) py2Var.getCustom(3)) != null) {
            int integer = qy2Var.getInteger(0);
            int i16 = xb5.j.f422279a;
            if (!(integer == 1)) {
                qy2Var = null;
            }
            if (qy2Var != null && (ty2Var = (ty2) qy2Var.getCustom(1)) != null) {
                String string = ty2Var.getString(0);
                if (!(string == null || string.length() == 0)) {
                    String string2 = ty2Var.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String string3 = ty2Var.getString(1);
                    if (string3 == null) {
                        string3 = "";
                    }
                    int integer2 = ty2Var.getInteger(2);
                    com.tencent.mm.protobuf.g byteString = ty2Var.getByteString(3);
                    Context context = this.f325010e;
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.sdk.platformtools.m2.j("GameWelfareTaskMiniAppHelper", "#preRenderMiniApp appId=" + string2 + " path=" + string3 + " version=" + integer2 + " extraData=" + byteString, null);
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275952b = string2;
                    w0Var.f275960f = string3;
                    w0Var.f275954c = integer2;
                    w0Var.f275965i = new kb(byteString);
                    w0Var.H = h21.f3.TRANSPARENT;
                    h21.e3 e3Var = h21.e3.DISABLED;
                    w0Var.R = e3Var;
                    w0Var.S = e3Var;
                    w0Var.T = true;
                    w0Var.f275962g = true;
                    w0Var.f275967k = 1205;
                    w0Var.I = "";
                    w0Var.f275949J = true;
                    w0Var.f275972p = new lb(null);
                    ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Pa(w0Var, new mb());
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePresenter", "#preloadMiniApp appid is null, preload return", null);
            }
        }
        return false;
    }

    public final void e() {
        l3 l3Var = this.f325012g;
        if (l3Var != null) {
            FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView = ((q3) l3Var).f325078g;
            if (finderLiveGameWelfareTaskProgressView != null) {
                finderLiveGameWelfareTaskProgressView.setVisibility(8);
            }
            if (finderLiveGameWelfareTaskProgressView != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskProgressView", "#reset", null);
                finderLiveGameWelfareTaskProgressView.a();
                kotlinx.coroutines.q2 q2Var = finderLiveGameWelfareTaskProgressView.f109560e;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                ((ArrayList) finderLiveGameWelfareTaskProgressView.f109567o).clear();
                finderLiveGameWelfareTaskProgressView.f109568p = null;
                finderLiveGameWelfareTaskProgressView.f109562g.removeAllViews();
                finderLiveGameWelfareTaskProgressView.f109569q = null;
                kotlinx.coroutines.q2 q2Var2 = finderLiveGameWelfareTaskProgressView.f109561f;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(wq4.py2 r18, boolean r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.o3.f(wq4.py2, boolean):void");
    }

    @Override // gj2.a
    public void onDetach() {
        e();
        this.f325014i = false;
    }
}
