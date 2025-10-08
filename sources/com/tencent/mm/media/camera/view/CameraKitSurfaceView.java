package com.tencent.mm.media.camera.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import em0.a;
import em0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ql0.z;
import sl0.j0;
import sl0.l0;
import sl0.m0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/media/camera/view/CameraKitSurfaceView;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Lem0/i;", "Lql0/z;", "kit", "Loh5/f0;", "setCameraKitEnv", "", "radius", "setCornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraKitSurfaceView extends SurfaceView implements SurfaceHolder.Callback, i {

    /* renamed from: d, reason: collision with root package name */
    public z f64857d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f64858e;

    /* renamed from: f, reason: collision with root package name */
    public int f64859f;

    /* renamed from: g, reason: collision with root package name */
    public int f64860g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        getHolder().addCallback(this);
        try {
            try {
                try {
                    getHolder().setType(2);
                } catch (Exception unused) {
                    getHolder().setType(0);
                }
            } catch (Exception unused2) {
                getHolder().setType(1);
            }
        } catch (Exception unused3) {
        }
        m2.j("MicroMsg.Camera.CameraKitSurfaceView", "CameraKitSurfaceView create", null);
    }

    @Override // em0.i
    public void setCameraKitEnv(z zVar) {
        this.f64857d = zVar;
        Surface surface = this.f64858e;
        if (surface == null || zVar == null) {
            return;
        }
        ((m0) zVar).p(surface, Integer.valueOf(this.f64859f), Integer.valueOf(this.f64860g));
    }

    @Override // em0.i
    public void setCornerRadius(float f16) {
        if (f16 == 0.0f) {
            return;
        }
        setClipToOutline(true);
        setOutlineProvider(new a(f16));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        o.g(holder, "holder");
        m2.j("MicroMsg.Camera.CameraKitSurfaceView", "[" + hashCode() + "]surfaceChanged width:" + i17 + " height:" + i18, null);
        z zVar = this.f64857d;
        if (zVar != null) {
            m0 m0Var = (m0) zVar;
            m0Var.l("updateScreenSize", new l0(m0Var, i17, i18, null));
        }
        this.f64859f = i17;
        this.f64860g = i18;
        setBackgroundColor(0);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        o.g(holder, "holder");
        m2.j("MicroMsg.Camera.CameraKitSurfaceView", "[" + hashCode() + "]surfaceCreated", null);
        z zVar = this.f64857d;
        if (zVar != null) {
            Surface surface = holder.getSurface();
            o.f(surface, "getSurface(...)");
            ((m0) zVar).p(surface, null, null);
        }
        this.f64858e = holder.getSurface();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        o.g(holder, "holder");
        m2.j("MicroMsg.Camera.CameraKitSurfaceView", "[" + hashCode() + "]surfaceDestroyed", null);
        z zVar = this.f64857d;
        if (zVar != null) {
            m0 m0Var = (m0) zVar;
            m0Var.m("unbindSurface", new j0(m0Var, null));
        }
        this.f64858e = null;
        this.f64859f = 0;
        this.f64860g = 0;
        setBackgroundColor(-16777216);
    }
}
