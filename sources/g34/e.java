package g34;

import aa0.q;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import bk0.l;
import bv4.m;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.app.x;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0;
import com.tencent.mm.plugin.appbrand.jsapi.channels.r;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import j23.i;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import p23.r0;
import ph5.c0;
import ph5.p1;
import pk0.f0;
import pk0.j0;
import xr.k;
import yr.n3;

/* loaded from: classes8.dex */
public final class e extends j0 {
    public MagicSclViewContainer A;
    public q B;
    public final Collection C;
    public final HashSet D;

    /* renamed from: x */
    public String f235860x;

    /* renamed from: y */
    public final String f235861y;

    /* renamed from: z */
    public f0 f235862z;

    public e() {
        super(null, 1, null);
        this.f235860x = "MagicGameLoading";
        this.f235861y = "";
        m mVarC = n0.c(h4.class);
        o.f(mVarC, "getService(...)");
        h4 h4Var = (h4) mVarC;
        this.C = ph5.n0.r0(c0.i(new sk0.g(), new f34.b(), new f34.a(), new f34.c()), ((k5) ((w3) n0.c(w3.class))).ma("MagicGameLoading"));
        ((k) ((n3) n0.c(n3.class))).getClass();
        new ua();
        this.D = p1.b(ua.class.getName(), h4Var.Ab(969).getClass().getName(), h4Var.Ab(970).getClass().getName(), h4Var.Ab(984).getClass().getName(), h4Var.Ab(1065).getClass().getName(), h4Var.Ab(r.CTRL_INDEX).getClass().getName(), g0.class.getName(), h4Var.Ab(m0.CTRL_INDEX).getClass().getName());
    }

    @Override // l23.e
    public Activity B() {
        Activity activity;
        WeakReference weakReferenceK = x.k();
        if (weakReferenceK != null && (activity = (Activity) weakReferenceK.get()) != null) {
            return activity;
        }
        WeakReference weakReferenceJ = x.INSTANCE.j();
        if (weakReferenceJ != null) {
            return (Activity) weakReferenceJ.get();
        }
        return null;
    }

    @Override // l23.s
    public i E(String containerTag) {
        o.g(containerTag, "containerTag");
        return new l();
    }

    @Override // pk0.j0, j23.q
    public void F3(String envId, String msg) {
        o.g(envId, "envId");
        o.g(msg, "msg");
        super.F3(envId, msg);
        m2.e("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "onJSException envId:" + envId + ",msg:" + msg, null);
    }

    @Override // pk0.j0
    public String L() {
        return "MagicGameLoading";
    }

    @Override // pk0.j0
    public void P() {
        f0 f0Var;
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        super.P();
        m mVarC = n0.c(j4.class);
        o.f(mVarC, "getService(...)");
        e0 e0Var = this.f327887g;
        o.d(e0Var);
        j4.R8((j4) mVarC, ((r0) e0Var).f323881b, null, 2, null);
        this.f235860x = "MagicGameLoading";
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139131h = vs4.c.a();
        n4.a(mBBuildConfig, this.D);
        mBBuildConfig.a(this.C);
        f0(mBBuildConfig);
        g0();
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "createFrameSetRoot", null);
        Object obj = new Object();
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f235862z = j0.H(this, obj, context, "MagicGameLoading", "frames", "", false, 32, null);
        String str = this.f235860x;
        if (str != null) {
            if (!(str.length() > 0) || (f0Var = this.f235862z) == null) {
                return;
            }
            lf0.g gVar = new lf0.g();
            gVar.h("frameSetName", str);
            f0Var.a(this.f235861y, gVar.toString());
        }
    }

    @Override // pk0.j0, j23.q
    public void S7() {
        super.S7();
        m2.e("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "onConnException", null);
    }

    @Override // pk0.j0
    public void T(f0 root, nk0.x frameSet, String info) throws JSONException {
        o.g(root, "root");
        o.g(frameSet, "frameSet");
        o.g(info, "info");
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "onBind: info is ".concat(info), null);
        MagicSclViewContainer magicSclViewContainer = frameSet.f312505l;
        if (magicSclViewContainer == null) {
            m2.e("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "sclView empty, addCustomView error", null);
        } else if (frameSet.f312509p == 0) {
            int iC = C(magicSclViewContainer);
            frameSet.f312509p = iC;
            m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "viewId is assigned:" + iC, null);
        } else {
            m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "viewId is already assigned:" + frameSet.f312509p, null);
        }
        super.T(root, frameSet, info);
    }

    @Override // pk0.j0, j23.q
    public void b() {
        super.b();
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "onMainScriptInjected", null);
    }

    public final void h0(ViewGroup viewGroup) {
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "createFrameSetView", null);
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            o.f(context, "getContext(...)");
            this.A = new MagicSclViewContainer(context, null, 0, 6, null);
        }
        MagicSclViewContainer magicSclViewContainer = this.A;
        if (magicSclViewContainer != null) {
            magicSclViewContainer.d(this.f235860x);
        }
        int iGenerateViewId = View.generateViewId();
        MagicSclViewContainer magicSclViewContainer2 = this.A;
        if (magicSclViewContainer2 != null) {
            magicSclViewContainer2.setId(iGenerateViewId);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        if (viewGroup != null) {
            viewGroup.addView(this.A);
        }
        MagicSclViewContainer magicSclViewContainer3 = this.A;
        if (magicSclViewContainer3 != null) {
            magicSclViewContainer3.setLayoutParams(layoutParams);
        }
        MagicSclViewContainer magicSclViewContainer4 = this.A;
        f0 f0Var = this.f235862z;
        if (f0Var != null && magicSclViewContainer4 != null) {
            magicSclViewContainer4.a(f0Var);
        }
        MagicSclViewContainer magicSclViewContainer5 = this.A;
        if (magicSclViewContainer5 != null) {
            magicSclViewContainer5.bringToFront();
        }
        MagicSclViewContainer magicSclViewContainer6 = this.A;
        if (magicSclViewContainer6 != null) {
            magicSclViewContainer6.getId();
        }
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        m2.j("MicroMsg.SurfaceApp.MagicGameLoadingBiz", "onDestroy", null);
        this.B = null;
    }
}
