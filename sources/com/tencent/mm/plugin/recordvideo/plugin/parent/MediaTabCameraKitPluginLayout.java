package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import g70.f;
import h70.j;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp4.u;
import tw4.e1;
import uh3.y;
import ui3.a1;
import ui3.x0;
import ui3.y0;
import ui3.z0;
import yt4.h0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/MediaTabCameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/ImproveCameraKitPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class MediaTabCameraKitPluginLayout extends ImproveCameraKitPluginLayout {
    public boolean Q;
    public boolean R;
    public final b0 S;
    public g0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaTabCameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        b0 b0Var = new b0(this);
        this.S = b0Var;
        setIgnoreLifeCycle(true);
        getCameraUsage().m0(new x0(this));
        b0Var.i(n.INITIALIZED);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout
    public int I() {
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        return a.h(getContext(), R.dimen.dj) + ((MMRecordUI) context).getIntent().getIntExtra("intent_bottom_navigationbar_height", 0);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.S.f(m.ON_CREATE);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onPause", null);
        this.S.f(m.ON_STOP);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (i16 != 18) {
            super.onRequestPermissionsResult(i16, permissions, grantResults);
            return;
        }
        m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onRequestPermissionsResult requestCode:" + i16 + " permissions:" + permissions + " grantResults:" + grantResults, null);
        if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
            r();
            return;
        }
        g0 g0Var = this.T;
        if (g0Var != null && g0Var.isShowing()) {
            return;
        }
        this.T = e1.B(getContext(), a.r(getContext(), R.string.hh8), a.r(getContext(), R.string.hht), a.r(getContext(), R.string.g6z), a.r(getContext(), R.string.hhl), false, new z0(this), new a1(this));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        super.onResume();
        j jVar = (j) n0.c(j.class);
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((f) jVar).getClass();
        if ((u.h((Activity) context, "android.permission.CAMERA") && this.Q) || this.R) {
            r();
        }
        m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onResume isPageSelected:" + this.Q, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void r() {
        m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onPageSelected: ", null);
        this.Q = true;
        this.R = false;
        j jVar = (j) n0.c(j.class);
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((f) jVar).getClass();
        if (u.a((Activity) context, "android.permission.CAMERA", 18, "", "")) {
            RecordConfigProvider configProvider = getConfigProvider();
            if (configProvider != null ? o.b(configProvider.f146468t, Boolean.TRUE) : false) {
                z();
            }
            b0 b0Var = this.S;
            if (b0Var.f7280c == n.RESUMED) {
                return;
            }
            yt4.n0 n0Var = (yt4.n0) n0.c(yt4.n0.class);
            h0 h0Var = h0.CAMERA;
            if (((yt4.e1) ((yt4.n0) n0.c(yt4.n0.class))).ma(h0Var, new y0(((yt4.e1) n0Var).Na(h0Var), this))) {
                return;
            }
            b0Var.f(m.ON_RESUME);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        super.release();
        try {
            this.S.f(m.ON_DESTROY);
        } catch (Exception e16) {
            m2.n("MicroMsg.MediaTabCameraKitPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        super.reset();
        Context context = getContext();
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        ((MMRecordUI) context).P6(true);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void t() {
        m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onPageUnselected: ", null);
        this.Q = false;
    }
}
