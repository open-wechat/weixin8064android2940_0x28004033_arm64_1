package com.tencent.mm.plugin.video;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.r;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import qd4.b;
import xa4.a;
import yc4.v;

/* loaded from: classes13.dex */
public class ObservableSurfaceView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: d, reason: collision with root package name */
    public SurfaceHolder f165452d;

    /* renamed from: e, reason: collision with root package name */
    public a f165453e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f165454f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f165455g;

    public ObservableSurfaceView(Context context) {
        super(context);
        this.f165453e = null;
        this.f165454f = false;
        this.f165455g = false;
        SurfaceHolder holder = getHolder();
        this.f165452d = holder;
        holder.addCallback(this);
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.f165452d;
    }

    public void setNeedSetType(boolean z16) {
        this.f165455g = z16;
        if (z16) {
            this.f165452d.setType(3);
        }
    }

    public void setSurfaceChangeCallback(a aVar) {
        this.f165453e = aVar;
        if (this.f165455g) {
            this.f165452d.setType(3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) throws IOException {
        try {
            this.f165452d.removeCallback(this);
        } catch (Exception unused) {
        }
        this.f165452d = surfaceHolder;
        surfaceHolder.addCallback(this);
        a aVar = this.f165453e;
        if (aVar != null) {
            SurfaceHolder surfaceHolder2 = this.f165452d;
            b bVar = (b) aVar;
            if (!bVar.f335680n || surfaceHolder2.getSurface() == null) {
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(bVar.f335680n);
                objArr[1] = Boolean.valueOf(surfaceHolder2.getSurface() == null);
                objArr[2] = Integer.valueOf(Build.VERSION.SDK_INT);
                m2.e("MicroMsg.Voip.CaptureRender", "surfaceChange failed, CameraOpen: %b, surface: %b, apiLevel: %s", objArr);
                return;
            }
            try {
                if (!bVar.f335676g.f384766c) {
                    bVar.f335676g.g(null);
                }
                bVar.f335676g.l();
                Camera camera = bVar.f335676g.f384764a;
                if (camera != null) {
                    camera.setPreviewDisplay(surfaceHolder2);
                }
                bVar.g();
                bVar.f335676g.k();
            } catch (Exception e16) {
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(159L, 0L, 1L, false);
                g0Var.idkeyStat(159L, 2L, 1L, false);
                m2.e("MicroMsg.Voip.CaptureRender", "surfaceChange failed" + e16.getMessage(), null);
                bVar.f335675f = 1;
            }
            if (bVar.f335689w) {
                bVar.h();
                bVar.f335689w = false;
            }
            if (bVar instanceof r) {
                return;
            }
            v.fa().J(bVar.f335675f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f165454f = true;
        a aVar = this.f165453e;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f165454f = false;
    }

    public ObservableSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f165453e = null;
        this.f165454f = false;
        this.f165455g = false;
        SurfaceHolder holder = getHolder();
        this.f165452d = holder;
        holder.addCallback(this);
    }

    public ObservableSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f165453e = null;
        this.f165454f = false;
        this.f165455g = false;
        SurfaceHolder holder = getHolder();
        this.f165452d = holder;
        holder.addCallback(this);
    }
}
