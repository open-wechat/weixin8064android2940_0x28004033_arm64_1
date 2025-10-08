package qr2;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.PowerManager;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.b0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.plugin.voip.model.g2;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qk;
import com.tencent.mm.ui.uf;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.pigeon.flutter_voip.AcceptParams;
import com.tencent.pigeon.flutter_voip.AudioDevice;
import com.tencent.pigeon.flutter_voip.AudioRouteInfo;
import com.tencent.pigeon.flutter_voip.FpsParams;
import com.tencent.pigeon.flutter_voip.MinimizeParams;
import com.tencent.pigeon.flutter_voip.UpdateTextureSizeParams;
import com.tencent.pigeon.flutter_voip.VoIPPluginApi;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jt.r0;
import jt.s0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lc0.w;
import n80.n;
import nd4.m0;
import nd4.z;
import org.json.JSONException;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tl3.u;
import tr2.e;
import vd4.p1;
import vn.v1;
import vt.i0;
import wt.e0;
import wt.h0;
import xh1.k;
import yc4.v;

/* loaded from: classes12.dex */
public final class t implements FlutterPlugin, MethodChannel.MethodCallHandler, VoIPPluginApi, ActivityAware, y {

    /* renamed from: d, reason: collision with root package name */
    public rr2.f f339357d;

    /* renamed from: e, reason: collision with root package name */
    public MethodChannel f339358e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f339359f;

    /* renamed from: g, reason: collision with root package name */
    public final b0 f339360g = new b0(this);

    /* renamed from: h, reason: collision with root package name */
    public boolean f339361h = true;

    /* renamed from: i, reason: collision with root package name */
    public x0 f339362i;

    /* renamed from: m, reason: collision with root package name */
    public rr2.m f339363m;

    /* renamed from: n, reason: collision with root package name */
    public String f339364n;

    /* renamed from: o, reason: collision with root package name */
    public final g2 f339365o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f339366p;

    public t(rr2.f fVar) {
        this.f339357d = fVar;
        x0 x0VarB = y0.b();
        y0.c(x0VarB, null);
        this.f339362i = x0VarB;
        this.f339365o = new g2();
        this.f339366p = nd4.b0.f310386c;
    }

    public final void a(String str) {
        u0 u0Var = t0.f344539d;
        b bVar = new b(this, str);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(bVar, 100L, false);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean accept(AcceptParams arg) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(arg, "arg");
        m2.j("MicroMsg.FlutterVoipPlugin", "accept(" + arg.getNeedSwitchToVoice() + ')', null);
        if (!arg.getNeedSwitchToVoice()) {
            rr2.m mVar = this.f339363m;
            if (mVar != null) {
                return mVar.f166337s ? mVar.l() : mVar.p();
            }
            return false;
        }
        rr2.m mVar2 = this.f339363m;
        if (mVar2 == null || !mVar2.f166322e.b(4101)) {
            return false;
        }
        mVar2.B0();
        v.fa().O(1, true);
        v.fa().a(true, mVar2.f166337s);
        g0 g0Var = g0.INSTANCE;
        g0Var.c(11046, 1, Long.valueOf(v.fa().n()), Integer.valueOf(v.fa().m()), 0, Integer.valueOf(mVar2.f166336r ? 1 : 0));
        g0Var.c(11080, 2, 0, 0);
        mVar2.C0(4111);
        mVar2.C0(4101);
        mVar2.C0(4100);
        return true;
    }

    public final void b(boolean z16, boolean z17, boolean z18, di5.l lVar) {
        m2.j("MicroMsg.FlutterVoipPlugin", "minimize: activity=" + this.f339359f + ", needPop=" + z16 + ", showAlertIfNoPermission:" + z17, null);
        rr2.m mVar = this.f339363m;
        boolean z19 = false;
        if (mVar != null && mVar.s0()) {
            z19 = true;
        }
        if (z19) {
            m2.s("MicroMsg.FlutterVoipPlugin", "voip is already minimized, ignore!", null);
            lVar.invoke(Boolean.TRUE);
            return;
        }
        if (((g70.f) ((h70.j) n0.c(h70.j.class))).ya(a3.f181960a)) {
            rr2.m mVar2 = this.f339363m;
            if (mVar2 != null) {
                mVar2.F0(z18, new f(z16, this, lVar));
                return;
            }
            return;
        }
        if (!z17) {
            lVar.invoke(Boolean.FALSE);
            return;
        }
        m2.e("MicroMsg.FlutterVoipPlugin", "minimize, permission denied", null);
        Context context = a3.f181960a;
        ((g70.f) ((h70.i) n0.c(h70.i.class))).Fa(context, 9, context.getString(R.string.kbt), new e(this, z18, z16, lVar), po4.a.a());
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean cancel() {
        m2.j("MicroMsg.FlutterVoipPlugin", "cancel()", null);
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return mVar.f166337s ? mVar.h0(true) : mVar.h0(false);
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean checkWeVisonSupport() {
        return um0.i.f374260a.d("GL_OES_EGL_image_external_essl3");
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void clearVirtualBackground(boolean z16) throws JSONException {
        rr2.m mVar;
        if (!z16 && (mVar = this.f339363m) != null) {
            mVar.m0(8);
        }
        sd4.c.a(sd4.c.f354941a, 2, null, 2, null);
        sd4.c.f354942b = null;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long getAudioOutputDevice() {
        rr2.m mVar = this.f339363m;
        int iA = 2;
        if (mVar != null) {
            z zVar = mVar.f166321d;
            if (zVar != null && ((m0) zVar).b()) {
                iA = 1;
            } else if (zVar != null) {
                iA = ((m0) zVar).a();
            }
        }
        return iA;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long getConnectedTime() {
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return mVar.G;
        }
        boolean z16 = x8.f182599a;
        return System.currentTimeMillis();
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f339360g;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long getRingStreamType() {
        int iFa = ((u) ((tl3.j) n0.c(tl3.j.class))).fa();
        m2.j("MicroMsg.FlutterVoipPlugin", "getRingStreamType: " + iFa, null);
        return iFa;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public double getSmallStreamAspectRatio(boolean z16) {
        rr2.m mVar = this.f339363m;
        if (mVar == null) {
            return 0.0d;
        }
        m2.j("MicroMsg.FlutterVoipMgr", "getSmallStreamSizeRatio, roomId:" + mVar.f348750t1 + ", isLocal:" + z16, null);
        return v.fa().p(z16);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long getStatus() {
        int iOrdinal;
        rr2.m mVar = this.f339363m;
        if ((mVar != null ? Integer.valueOf(mVar.i()) : null) == null) {
            pr2.c cVar = pr2.d.f330199d;
            iOrdinal = 0;
        } else {
            pr2.c cVar2 = pr2.d.f330199d;
            rr2.m mVar2 = this.f339363m;
            Integer numValueOf = mVar2 != null ? Integer.valueOf(mVar2.i()) : null;
            kotlin.jvm.internal.o.d(numValueOf);
            iOrdinal = cVar2.a(numValueOf.intValue()).ordinal();
        }
        return iOrdinal;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long getTextureId(long j16) {
        rr2.f fVar = this.f339357d;
        if (fVar != null) {
            int i16 = (int) j16;
            t0.f fVar2 = fVar.f348731c;
            rr2.a aVar = fVar2.e() > 1 ? (rr2.a) fVar2.f(i16) : null;
            if (aVar != null) {
                StringBuilder sb6 = new StringBuilder("getCameraTextureId, textureId:");
                long j17 = aVar.f348719a;
                sb6.append(j17);
                sb6.append(", renderType:");
                sb6.append(j16);
                m2.j("MicroMsg.FlutterVoipPlugin", sb6.toString(), null);
                return j17;
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078 A[PHI: r5
  0x0078: PHI (r5v12 java.lang.String) = (r5v5 java.lang.String), (r5v4 java.lang.String) binds: [B:11:0x006c, B:9:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.pigeon.flutter_voip.UserInfoParams getUserInfo(java.lang.String r12) throws java.security.NoSuchAlgorithmException {
        /*
            r11 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r2 = rg0.j1.s(r0)
            r53.i3 r2 = (r53.i3) r2
            com.tencent.mm.plugin.messenger.foundation.u1 r2 = (com.tencent.mm.plugin.messenger.foundation.u1) r2
            com.tencent.mm.storage.o3 r2 = r2.fa()
            r3 = 1
            com.tencent.mm.storage.d3 r2 = r2.n(r12, r3)
            wg0.a r0 = rg0.j1.s(r0)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            com.tencent.mm.storage.o3 r0 = r0.fa()
            com.tencent.mm.storage.d3 r0 = r0.n(r12, r3)
            sr2.b0 r4 = sr2.b0.f358301d
            java.lang.Class<rt.a0> r4 = rt.a0.class
            bv4.m r5 = bv4.n0.c(r4)
            rt.a0 r5 = (rt.a0) r5
            com.tencent.mm.feature.avatar.w r5 = (com.tencent.mm.feature.avatar.w) r5
            r5.getClass()
            com.tencent.mm.modelavatar.y r5 = com.tencent.mm.modelavatar.b1.da()
            java.lang.String r5 = r5.g(r12, r3)
            int r6 = r5.length()
            r7 = 0
            if (r6 != 0) goto L49
            r6 = r3
            goto L4a
        L49:
            r6 = r7
        L4a:
            java.lang.String r8 = "MicroMsg.FlutterVoipService"
            r9 = 0
            if (r6 != 0) goto L55
            boolean r6 = com.tencent.mm.vfs.w6.k(r5)
            if (r6 != 0) goto L78
        L55:
            bv4.m r4 = bv4.n0.c(r4)
            rt.a0 r4 = (rt.a0) r4
            com.tencent.mm.feature.avatar.w r4 = (com.tencent.mm.feature.avatar.w) r4
            r4.getClass()
            com.tencent.mm.modelavatar.y r4 = com.tencent.mm.modelavatar.b1.da()
            java.lang.String r5 = r4.g(r12, r7)
            boolean r4 = com.tencent.mm.vfs.w6.k(r5)
            if (r4 != 0) goto L78
            java.lang.String r4 = "getAvatarPath returns null. path: "
            java.lang.String r4 = r4.concat(r5)
            com.tencent.mm.sdk.platformtools.m2.j(r8, r4, r9)
            goto L96
        L78:
            java.lang.String r4 = com.tencent.mm.vfs.w6.i(r5, r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getAvatarPath -> path: "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = ", realPath: "
            r6.append(r5)
            r6.append(r4)
            java.lang.String r5 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r5, r9)
            r9 = r4
        L96:
            java.lang.String r4 = ""
            if (r9 != 0) goto L9b
            r9 = r4
        L9b:
            java.lang.Class<p53.u0> r5 = p53.u0.class
            bv4.m r5 = bv4.n0.c(r5)
            p53.u0 r5 = (p53.u0) r5
            o53.a r5 = (o53.a) r5
            r5.getClass()
            java.lang.String r5 = nt0.x1.c(r12)
            int r2 = r2.I
            if (r2 == r3) goto Lba
            r3 = 2
            if (r2 == r3) goto Lb7
            java.lang.String r2 = "unknown"
            goto Lbc
        Lb7:
            java.lang.String r2 = "female"
            goto Lbc
        Lba:
            java.lang.String r2 = "male"
        Lbc:
            r6 = r2
            java.lang.String r0 = vx0.g.a(r0)
            if (r0 != 0) goto Lc5
            r7 = r4
            goto Lc6
        Lc5:
            r7 = r0
        Lc6:
            boolean r8 = com.tencent.mm.storage.d3.d4(r12)
            com.tencent.pigeon.flutter_voip.UserInfoParams r10 = new com.tencent.pigeon.flutter_voip.UserInfoParams
            kotlin.jvm.internal.o.d(r5)
            r0 = r10
            r1 = r12
            r2 = r9
            r3 = r5
            r4 = r6
            r5 = r8
            r6 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: qr2.t.getUserInfo(java.lang.String):com.tencent.pigeon.flutter_voip.UserInfoParams");
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void hangUp() {
        m2.j("MicroMsg.FlutterVoipPlugin", "hangUp()", null);
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            mVar.q0();
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void hideRingtoneHalfDialog() {
        g2 g2Var = this.f339365o;
        o3 o3Var = g2Var.f166485e;
        if (o3Var != null) {
            o3Var.z();
        }
        g2Var.f166485e = null;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isAccessibleModeOn() {
        return AccUtil.INSTANCE.isTouchExplorationEnable();
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isCaller() {
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return mVar.f166336r;
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isCameraFloatable() {
        return v1.f384934b.f384772e == 1;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isCameraOn() {
        return !v.aa().f269430j;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isFrontCamera() {
        p1 p1Var;
        pd4.a aVar;
        rr2.m mVar = this.f339363m;
        if (mVar == null || (p1Var = mVar.f166323f) == null || (aVar = p1Var.f381089c) == null) {
            return false;
        }
        return ((rd4.a) aVar).f344459a;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isMuted() {
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return ((m0) mVar.f166321d).f310477y;
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isScreenInteractive() {
        Context context = a3.f181960a;
        Object systemService = context.getSystemService("keyguard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        Object systemService2 = context.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService2;
        boolean zIsKeyguardLocked = ((KeyguardManager) systemService).isKeyguardLocked();
        Activity activity = this.f339359f;
        if (activity != null) {
            activity.hasWindowFocus();
        }
        if (zIsKeyguardLocked) {
            m2.j("MicroMsg.FlutterVoipPlugin", "isKeyguardLocked in ilink " + this.f339359f, null);
            return false;
        }
        if (powerManager.isInteractive()) {
            return true;
        }
        m2.j("MicroMsg.FlutterVoipPlugin", "isInteractive in ilink " + this.f339359f, null);
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isScreenSplited() {
        Activity activity = this.f339359f;
        if (activity == null) {
            return false;
        }
        qk.b(activity);
        if (oj.y() || uf.d(activity.getTaskId())) {
            return oj.z(activity.getTaskId()) || ui.b(activity);
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isSplitScreenSupported() {
        Activity activity = this.f339359f;
        if (activity == null) {
            return false;
        }
        qk.b(activity);
        return oj.y() || uf.d(activity.getTaskId());
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean isVideoMode() {
        m2.j("MicroMsg.FlutterVoipPlugin", "isVideoMode()", null);
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return mVar.f166337s;
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void minimize(MinimizeParams params, di5.l callback) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(callback, "callback");
        b(params.getNeedPop(), params.getShowAlertIfNoPermission(), params.getNeedAnimation(), new g(callback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        androidx.lifecycle.o lifecycle;
        rr2.f fVar;
        Intent intent;
        kotlin.jvm.internal.o.g(binding, "binding");
        Activity activity = binding.getActivity();
        this.f339359f = activity;
        this.f339364n = (activity == null || (intent = activity.getIntent()) == null) ? null : sr2.b0.f358301d.Yb(intent);
        m2.j("MicroMsg.FlutterVoipPlugin", "onAttachedToActivity: " + this.f339359f + ", isFreshLaunch=" + this.f339361h, null);
        binding.getActivity().getWindow().addFlags(6815872);
        binding.getActivity().setRequestedOrientation(7);
        Window window = binding.getActivity().getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
        yc4.a aVar = v.fa().f166575b;
        rr2.m mVar = aVar instanceof rr2.m ? (rr2.m) aVar : null;
        if (this.f339361h) {
            m2.j("MicroMsg.FlutterVoipPlugin", "init flutter voip mgr", null);
            if (mVar == null) {
                sr2.b0 b0Var = sr2.b0.f358301d;
                Intent intent2 = binding.getActivity().getIntent();
                kotlin.jvm.internal.o.f(intent2, "getIntent(...)");
                String strYb = b0Var.Yb(intent2);
                kotlin.jvm.internal.o.d(strYb);
                b0Var.U8(strYb);
                yc4.a aVar2 = v.fa().f166575b;
                mVar = aVar2 instanceof rr2.m ? (rr2.m) aVar2 : null;
            }
            this.f339363m = mVar;
        }
        rr2.m mVar2 = this.f339363m;
        if (mVar2 != null) {
            Activity activity2 = binding.getActivity();
            kotlin.jvm.internal.o.f(activity2, "getActivity(...)");
            m2.j("MicroMsg.FlutterVoipMgr", "onActivityAttached, " + mVar2, null);
            mVar2.B1 = activity2;
        }
        if (mVar == null) {
            m2.e("MicroMsg.FlutterVoipPlugin", "manager is null, skip onAttachedToActivity", null);
            return;
        }
        Activity activity3 = this.f339359f;
        kotlin.jvm.internal.o.d(activity3);
        if (!mVar.H0(activity3)) {
            mVar.n0();
            binding.getActivity().finish();
            this.f339363m = null;
            return;
        }
        if (this.f339361h && !this.f339366p && mVar.f166337s && (fVar = this.f339357d) != null) {
            fVar.b(mVar);
        }
        this.f339361h = false;
        if (j1.a()) {
            i2 i2VarFa = v.fa();
            i2VarFa.f166589p = false;
            i2VarFa.f166590q = false;
        }
        Activity activity4 = binding.getActivity();
        VideoActivity videoActivity = activity4 instanceof VideoActivity ? (VideoActivity) activity4 : null;
        zc4.a aVarK6 = videoActivity != null ? videoActivity.K6() : null;
        mr2.c cVar = aVarK6 instanceof mr2.c ? (mr2.c) aVarK6 : null;
        if (cVar != null) {
            cVar.f306324e = new k(this);
        }
        rr2.m mVar3 = this.f339363m;
        if (mVar3 == null) {
            return;
        }
        Activity activity5 = binding.getActivity();
        kotlin.jvm.internal.o.f(activity5, "getActivity(...)");
        y yVar = activity5 instanceof y ? (y) activity5 : null;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            lifecycle.a(new x() { // from class: com.tencent.mm.plugin.flutter.voip.flutterplugin.FlutterVoipPlugin$observePermission$1
                @l0(m.ON_CREATE)
                public final void onCreate() {
                    ((kb0.m) ((n) n0.c(n.class))).sa(String.valueOf(v.fa().n()), 1, 1);
                }

                @l0(m.ON_RESUME)
                public final void onResume() {
                    Window window2;
                    m2.j("MicroMsg.FlutterVoipPlugin", "onResume", null);
                    rr2.m mVar4 = this.f129129d.f339363m;
                    if (mVar4 != null) {
                        if (mVar4.f166324g != null && mVar4.E != 1) {
                            mVar4.v0(new e(mVar4), 1);
                        }
                        Activity activity6 = mVar4.B1;
                        if ((activity6 != null ? activity6.getIntent() : null) != null) {
                            Context context = a3.f181960a;
                            o.f(context, "getContext(...)");
                            Activity activity7 = mVar4.B1;
                            Intent intent3 = activity7 != null ? activity7.getIntent() : null;
                            o.d(intent3);
                            xh1.m.b(context, intent3, true);
                            Activity activity8 = mVar4.B1;
                            View decorView2 = (activity8 == null || (window2 = activity8.getWindow()) == null) ? null : window2.getDecorView();
                            xh1.m.a(mVar4.B1, false);
                            p1 p1Var = mVar4.f166323f;
                            if (p1Var != null) {
                                p1Var.i(true);
                            }
                            h0 h0Var = mVar4.D1;
                            if (h0Var != null) {
                                Activity activity9 = mVar4.B1;
                                Intent intent4 = activity9 != null ? activity9.getIntent() : null;
                                o.d(intent4);
                                ((k) h0Var).c(intent4, decorView2, null, new rr2.k(mVar4));
                            }
                        }
                    }
                    rr2.m mVar5 = this.f129129d.f339363m;
                    if (!(mVar5 != null && mVar5.s0())) {
                        m2.j("MicroMsg.FlutterVoipPlugin", "not in minimized state, call onVoipDeviceCalled()", null);
                        rr2.m mVar6 = this.f129129d.f339363m;
                        if (mVar6 != null) {
                            mVar6.c();
                        }
                    }
                    v.da().a(true);
                    if (j1.a()) {
                        i2 i2VarFa2 = v.fa();
                        i2VarFa2.f166589p = false;
                        i2VarFa2.f166590q = false;
                    }
                }
            });
        }
        ((g70.f) ((h70.j) n0.c(h70.j.class))).ga(activity5, nd4.n0.g(mVar3.i()) ? new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"} : new String[]{"android.permission.RECORD_AUDIO"}, 19, "", "");
        binding.addRequestPermissionsResultListener(new j(activity5, this));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        kotlin.jvm.internal.o.g(flutterPluginBinding, "flutterPluginBinding");
        m2.j("MicroMsg.FlutterVoipPlugin", "onAttachToEngine", null);
        this.f339361h = true;
        VoIPPluginApi.Companion companion = VoIPPluginApi.INSTANCE;
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        VoIPPluginApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_voip");
        methodChannel.setMethodCallHandler(this);
        this.f339358e = methodChannel;
        this.f339360g.f(androidx.lifecycle.m.ON_START);
        rr2.f fVar = this.f339357d;
        if (fVar == null) {
            TextureRegistry textureRegistry = flutterPluginBinding.getTextureRegistry();
            kotlin.jvm.internal.o.f(textureRegistry, "getTextureRegistry(...)");
            fVar = new rr2.f(textureRegistry);
        }
        this.f339357d = fVar;
        this.f339362i = y0.b();
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void onBooted() {
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void onClickRingtoneButton() {
        yc4.a aVar = v.fa().f166575b;
        this.f339365o.a(this.f339359f, aVar != null ? ((d0) aVar).f166331p : null, new m(this));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        m2.s("MicroMsg.FlutterVoipPlugin", "onDetachedFromActivity: activity=" + this.f339359f + ", voipMgr=" + this.f339363m, null);
        Activity activity = this.f339359f;
        if (activity != null) {
            if (!activity.isFinishing()) {
                m2.s("MicroMsg.FlutterVoipPlugin", "activity detached but not in finishing state", null);
                activity.finish();
            }
            this.f339359f = null;
        }
        rr2.m mVar = this.f339363m;
        if (mVar == null) {
            String str = this.f339364n;
            if (str != null) {
                a(str);
                return;
            }
            return;
        }
        int i16 = mVar.i();
        StringBuilder sb6 = new StringBuilder("state=");
        sb6.append(i16);
        sb6.append(", engineId=");
        String str2 = mVar.f348749s1;
        sb6.append(str2);
        m2.s("MicroMsg.FlutterVoipPlugin", sb6.toString(), null);
        Map map = nd4.n0.f310482a;
        if ((i16 == 262 || i16 == 8) || i16 == -1) {
            m2.s("MicroMsg.FlutterVoipPlugin", "VoIP has been finished, clear the engine", null);
            a(str2);
        }
        m2.j("MicroMsg.FlutterVoipMgr", "onActivityDetached, " + mVar, null);
        mVar.B1 = null;
        zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        if (xVarDa != null) {
            xVarDa.B0(true);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f339359f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        or2.h hVar;
        or2.i iVar;
        or2.h hVar2;
        or2.i iVar2;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry2;
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.FlutterVoipPlugin", "onDetachedFromEngine", null);
        hideRingtoneHalfDialog();
        MethodChannel methodChannel = this.f339358e;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f339358e = null;
        this.f339360g.f(androidx.lifecycle.m.ON_STOP);
        y0.e(this.f339362i, null, 1, null);
        this.f339363m = null;
        rr2.f fVar = this.f339357d;
        if (fVar != null) {
            m2.j(fVar.f348730b, fVar.hashCode() + " release all textures", null);
            boolean z16 = nd4.b0.f310386c;
            List list = fVar.f348732d;
            if (z16) {
                or2.f fVar2 = fVar.f348733e;
                if (fVar2 != null && (surfaceTextureEntry2 = fVar2.f321496b) != null) {
                    ((ArrayList) list).add(surfaceTextureEntry2);
                }
                or2.f fVar3 = fVar.f348734f;
                if (fVar3 != null && (surfaceTextureEntry = fVar3.f321496b) != null) {
                    ((ArrayList) list).add(surfaceTextureEntry);
                }
                or2.f fVar4 = fVar.f348733e;
                or2.h hVar3 = fVar4 != null ? fVar4.f321497c : null;
                if (hVar3 != null) {
                    hVar3.f321503f = null;
                }
                if (fVar4 != null && (hVar2 = fVar4.f321497c) != null && (iVar2 = hVar2.f321502e) != null) {
                    iVar2.b();
                }
                or2.f fVar5 = fVar.f348734f;
                or2.h hVar4 = fVar5 != null ? fVar5.f321497c : null;
                if (hVar4 != null) {
                    hVar4.f321503f = null;
                }
                if (fVar5 != null && (hVar = fVar5.f321497c) != null && (iVar = hVar.f321502e) != null) {
                    iVar.b();
                }
            } else {
                t0.f fVar6 = fVar.f348731c;
                int iE = fVar6.e();
                for (int i16 = 0; i16 < iE; i16++) {
                    rr2.a aVar = (rr2.a) fVar6.f(i16);
                    tr2.c cVar = aVar.f348721c;
                    cVar.f366731f = null;
                    cVar.a();
                    ((ArrayList) list).add(aVar.f348720b);
                }
                fVar6.clear();
            }
        }
        rr2.f fVar7 = this.f339357d;
        if (fVar7 != null) {
            m2.j(fVar7.f348730b, fVar7.hashCode() + " clearTextureTrash", null);
            ArrayList arrayList = (ArrayList) fVar7.f348732d;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((TextureRegistry.SurfaceTextureEntry) it.next()).release();
            }
            arrayList.clear();
        }
        String str = this.f339364n;
        if (str != null) {
            a(str);
        }
        this.f339357d = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(result, "result");
        if (!kotlin.jvm.internal.o.b(call.method, "getPlatformVersion")) {
            result.notImplemented();
            return;
        }
        result.success("Android " + Build.VERSION.RELEASE);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f339359f = binding.getActivity();
        m2.j("MicroMsg.FlutterVoipPlugin", "onReattachedToActivityForConfigChanges:" + this.f339359f, null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void onRendered() {
        m2.j("MicroMsg.FlutterVoipPlugin", "onRendered()", null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void pauseRing() {
        m2.j("MicroMsg.FlutterVoipPlugin", "pauseRing", null);
        ((u) ((tl3.j) n0.c(tl3.j.class))).ga();
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void prepareTextures() {
        rr2.m mVar;
        rr2.f fVar;
        m2.j("MicroMsg.FlutterVoipPlugin", "prepareTextures", null);
        if (this.f339366p || (mVar = this.f339363m) == null || (fVar = this.f339357d) == null) {
            return;
        }
        fVar.b(mVar);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public List queryAudioRouteInfos() {
        z zVar;
        ArrayList arrayList = new ArrayList();
        rr2.m mVar = this.f339363m;
        if (mVar != null && (zVar = mVar.f166321d) != null) {
            for (r0 r0Var : ((m0) zVar).f310473u.a()) {
                String str = r0Var.f284105b;
                if (str == null) {
                    str = "";
                }
                int i16 = r0Var.f284104a;
                arrayList.add(new AudioRouteInfo(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? AudioDevice.SPEAKER : AudioDevice.BLUETOOTH : AudioDevice.HEADSET : AudioDevice.EARPIECE : AudioDevice.SPEAKER, str));
            }
        }
        return arrayList;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public AudioRouteInfo queryCurrentAudioRouteInfo() {
        r0 r0VarFa;
        String str;
        z zVar;
        rr2.m mVar = this.f339363m;
        if (mVar == null || (zVar = mVar.f166321d) == null) {
            r0VarFa = null;
        } else {
            ((m0) zVar).f310473u.getClass();
            r0VarFa = ((jk.g) ((s0) n0.c(s0.class))).fa();
        }
        if (r0VarFa == null || (str = r0VarFa.f284105b) == null) {
            str = "";
        }
        int i16 = r0VarFa != null ? r0VarFa.f284104a : -1;
        return new AudioRouteInfo(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? AudioDevice.SPEAKER : AudioDevice.BLUETOOTH : AudioDevice.HEADSET : AudioDevice.EARPIECE : AudioDevice.SPEAKER, str);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public long queryGPURating() {
        return um0.n.f374270d.f();
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean reject() {
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            return mVar.f166337s ? mVar.t() : mVar.V();
        }
        return false;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void releaseTexture(long j16) {
        Long lValueOf;
        m2.j("MicroMsg.FlutterVoipPlugin", "releaseTexture, textureId:" + j16, null);
        rr2.f fVar = this.f339357d;
        if (fVar == null || (lValueOf = Long.valueOf(j16)) == null || nd4.b0.f310386c) {
            return;
        }
        long jLongValue = lValueOf.longValue();
        t0.f fVar2 = fVar.f348731c;
        rr2.a aVar = (rr2.a) fVar2.c(jLongValue, null);
        if (aVar != null) {
            tr2.c cVar = aVar.f348721c;
            cVar.f366731f = null;
            ((ArrayList) fVar.f348732d).add(aVar.f348720b);
            cVar.a();
        }
        int iB = t0.e.b(fVar2.f360050e, fVar2.f360052g, lValueOf.longValue());
        if (iB >= 0) {
            Object[] objArr = fVar2.f360051f;
            Object obj = objArr[iB];
            Object obj2 = t0.f.f360048h;
            if (obj != obj2) {
                objArr[iB] = obj2;
                fVar2.f360049d = true;
            }
        }
        m2.j(fVar.f348730b, "release flutter texture " + lValueOf, null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void reportFps(FpsParams params) {
        kotlin.jvm.internal.o.g(params, "params");
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void requestRefreshTextureSize() {
        rr2.f fVar = this.f339357d;
        if (fVar != null) {
            or2.f fVar2 = fVar.f348733e;
            if (fVar2 != null) {
                sr2.b0 b0Var = sr2.b0.f358301d;
                ((t0) t0.f344539d).B(new sr2.x(fVar2));
            }
            or2.f fVar3 = fVar.f348734f;
            if (fVar3 != null) {
                sr2.b0 b0Var2 = sr2.b0.f358301d;
                ((t0) t0.f344539d).B(new sr2.x(fVar3));
            }
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void requestRingtoneInfo(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("MicroMsg.FlutterVoipPlugin", "requestRingtoneInfo: ".concat(username), null);
        kotlinx.coroutines.l.d(this.f339362i, null, null, new n(this, username, null), 3, null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void requestRingtoneMute(boolean z16) {
        m2.j("MicroMsg.FlutterVoipPlugin", "requestRingtoneMute: " + z16 + ".value", null);
        if (js4.d.b() && js4.d.g()) {
            ((u) ((tl3.j) n0.c(tl3.j.class))).sa(z16);
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void restartRing() {
        m2.j("MicroMsg.FlutterVoipPlugin", "restartRing", null);
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            mVar.c();
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void resumeRing() {
        m2.j("MicroMsg.FlutterVoipPlugin", "resumeRing", null);
        fm3.v vVarDa = ((u) ((tl3.j) n0.c(tl3.j.class))).da();
        if (vVarDa != null) {
            vVarDa.d(cm3.b.f25259g);
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean routeToDevice(AudioRouteInfo device) {
        z zVar;
        kotlin.jvm.internal.o.g(device, "device");
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            AudioDevice type = device.getDeviceType();
            kotlin.jvm.internal.o.g(type, "type");
            int i16 = pr2.a.f330190a[type.ordinal()];
            r0 r0Var = new r0(i16 != 1 ? i16 != 2 ? i16 != 3 ? 1 : 2 : 3 : 4, null, 0, 6, null);
            mVar.z0(r0Var);
            mVar.x0(r0Var.c(), 19);
        }
        rr2.m mVar2 = this.f339363m;
        if (mVar2 == null || (zVar = mVar2.f166321d) == null) {
            return false;
        }
        AudioDevice type2 = device.getDeviceType();
        kotlin.jvm.internal.o.g(type2, "type");
        int i17 = pr2.a.f330190a[type2.ordinal()];
        ((m0) zVar).m(new r0(i17 != 1 ? i17 != 2 ? i17 != 3 ? 1 : 2 : 3 : 4, device.getDeviceName(), 0, 4, null));
        return true;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void setMuted(boolean z16) {
        m2.j("MicroMsg.FlutterVoipPlugin", "setMuted(" + z16, null);
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            mVar.I0(z16);
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void setRingtoneSelf(String username, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.FlutterVoipPlugin", "setRingtoneSelf: ".concat(username), null);
        kotlinx.coroutines.l.d(this.f339362i, null, null, new o(callback, username, null), 3, null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void setSegmentVirtualBackground(long j16) throws JSONException {
        rr2.m mVar = this.f339363m;
        if (mVar != null) {
            mVar.m0(7);
        }
        sd4.c.f354941a.b(w.values()[(int) j16]);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void setSpeakerEnabled(boolean z16) {
        m2.j("MicroMsg.FlutterVoipPlugin", "setSpeakerEnabled: " + z16, null);
        kotlinx.coroutines.l.d(this.f339362i, kotlinx.coroutines.p1.f293216c, null, new p(this, z16, null), 2, null);
        m2.j("MicroMsg.FlutterVoipPlugin", "setSpeakerEnabled ended", null);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void showNotFriend(boolean z16) {
        int i16 = z16 ? R.string.lfi : R.string.lhu;
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(a3.f181960a.getString(i16));
        r1Var.n(a3.f181960a.getString(R.string.lo7));
        r1Var.o();
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void showTalkingUnSafe(String str) {
        if (str == null) {
            m2.j("MicroMsg.FlutterVoipPlugin", "unsafe talking, showing tip dialog", null);
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g(a3.f181960a.getString(R.string.lo8));
            r1Var.n(a3.f181960a.getString(R.string.lo7));
            r1Var.o();
            return;
        }
        m2.j("MicroMsg.FlutterVoipPlugin", "unsafe talking, need verification ".concat(str), null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        tw4.f.g(a3.f181960a);
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void switchCamera(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("switchCamera, this.roomId:");
        rr2.m mVar = this.f339363m;
        sb6.append(mVar != null ? Integer.valueOf(mVar.f348750t1) : null);
        m2.j("MicroMsg.FlutterVoipPlugin", sb6.toString(), null);
        rr2.m mVar2 = this.f339363m;
        if (mVar2 != null) {
            mVar2.u0(new r(callback));
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void switchCameraOpenStatus(di5.l callback) {
        p1 p1Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        StringBuilder sb6 = new StringBuilder("switchCameraOpenStatus, this.roomId:");
        rr2.m mVar = this.f339363m;
        sb6.append(mVar != null ? Integer.valueOf(mVar.f348750t1) : null);
        m2.j("MicroMsg.FlutterVoipPlugin", sb6.toString(), null);
        final rr2.m mVar2 = this.f339363m;
        if (mVar2 != null && (p1Var = mVar2.f166323f) != null) {
            di5.l lVar = new di5.l() { // from class: com.tencent.mm.plugin.voip.model.d0$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    Boolean bool = (Boolean) obj;
                    d0 d0Var = mVar2;
                    d0Var.getClass();
                    if (bool.booleanValue()) {
                        jd4.q qVar = jd4.q.f279496a;
                        boolean z16 = x8.f182599a;
                        jd4.q.f279521z = System.currentTimeMillis();
                    } else {
                        long j16 = jd4.q.f279520y;
                        long j17 = jd4.q.f279521z;
                        boolean z17 = x8.f182599a;
                        jd4.q.f279520y = j16 + (System.currentTimeMillis() - j17);
                        jd4.q.f279521z = 0L;
                    }
                    if (yc4.v.aa().f269438r != 0) {
                        if (bool.booleanValue()) {
                            yc4.v.fa().f166574a.o(true);
                        } else {
                            yc4.v.fa().f166574a.o(false);
                        }
                    }
                    d0Var.m0(bool.booleanValue() ? 6 : 5);
                    return null;
                }
            };
            m2.j("MicroMsg.VoIPRenderMgr", "onSwitchCameraOpenStatus", null);
            pd4.a aVar = p1Var.f381089c;
            if (aVar != null) {
                if (((rd4.a) aVar).f344468j) {
                    v.aa().f269430j = true;
                    aVar.f();
                    lVar.invoke(Boolean.TRUE);
                } else {
                    v.aa().f269430j = false;
                    aVar.d();
                    lVar.invoke(Boolean.FALSE);
                }
            }
        }
        ((t0) t0.f344539d).B(new s(callback));
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public boolean switchToVoiceMode() {
        m2.j("MicroMsg.FlutterVoipPlugin", "switchToVoiceMode()", null);
        rr2.m mVar = this.f339363m;
        if (mVar == null) {
            return false;
        }
        if (v.fa().m() != 0) {
            return mVar.A0();
        }
        mVar.f166344y = true;
        return true;
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void toggleSplitScreen() {
        Activity activity = this.f339359f;
        if (activity == null) {
            return;
        }
        if (isScreenSplited()) {
            m2.j("MicroMsg.FlutterVoipPlugin", "merge screen", null);
            vd.g(activity.getTaskId(), 0);
            ui.a(activity, true, true);
        } else {
            m2.j("MicroMsg.FlutterVoipPlugin", "split screen", null);
            vd.g(activity.getTaskId(), 2);
            ui.i(activity, true, true);
        }
    }

    @Override // com.tencent.pigeon.flutter_voip.VoIPPluginApi
    public void updateTextureSize(UpdateTextureSizeParams sizeParam) {
        kotlin.jvm.internal.o.g(sizeParam, "sizeParam");
    }
}
