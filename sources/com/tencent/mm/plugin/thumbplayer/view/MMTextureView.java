package com.tencent.mm.plugin.thumbplayer.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.hook.THookTextureView;
import d74.a;
import d74.m;
import eo.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import tw4.e7;
import vn.v1;

/* loaded from: classes13.dex */
public class MMTextureView extends THookTextureView implements a, e7 {

    /* renamed from: d */
    public Field f164557d;

    /* renamed from: e */
    public boolean f164558e;

    /* renamed from: f */
    public Object f164559f;

    /* renamed from: g */
    public Object f164560g;

    public MMTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f164558e = false;
    }

    @Override // android.view.View
    public void destroyDrawingCache() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.destroyDrawingCache();
        if (this.f164558e) {
            j();
        }
    }

    public void h() {
        try {
            setInterceptDetach(false);
            j();
            Method method = TextureView.class.getMethod("destroyHardwareLayer", new Class[0]);
            method.setAccessible(true);
            method.invoke(this, new Object[0]);
            Method method2 = TextureView.class.getMethod("releaseSurfaceTexture", new Class[0]);
            method2.setAccessible(true);
            method2.invoke(this, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public void i() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.MMTextureView", "hookInnerDetach", null);
            Field declaredField = TextureView.class.getDeclaredField("mLayer");
            declaredField.setAccessible(true);
            this.f164559f = declaredField.get(this);
            declaredField.set(this, null);
            Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
            declaredField2.setAccessible(true);
            this.f164560g = declaredField2.get(this);
            declaredField2.set(this, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "", new Object[0]);
        }
    }

    public void j() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.MMTextureView", "unHookInnerDetach", null);
            if (this.f164559f != null) {
                Field declaredField = TextureView.class.getDeclaredField("mLayer");
                declaredField.setAccessible(true);
                declaredField.set(this, this.f164559f);
                this.f164559f = null;
            }
            if (this.f164560g != null) {
                Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
                declaredField2.setAccessible(true);
                declaredField2.set(this, this.f164560g);
                this.f164560g = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "", new Object[0]);
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f164558e) {
            i();
        }
        super.onAttachedToWindow();
        if (this.f164558e) {
            j();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f164558e) {
            i();
        }
        try {
            super.onDetachedFromWindow();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "unkown error", new Object[0]);
        }
    }

    @Override // d74.a, tw4.e7
    public void setInterceptDetach(boolean z16) {
        this.f164558e = z16;
    }

    @Override // android.view.TextureView, d74.a
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.setSurfaceTexture(surfaceTexture);
        if (h.a(16)) {
            m2.j("MicroMsg.MMTextureView", "current API Level %d, do not do sly", Integer.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        if (h.b(20)) {
            m2.j("MicroMsg.MMTextureView", "current API Level %d, do not do sly", Integer.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        if (v1.f384945m.E == 2) {
            m2.j("MicroMsg.MMTextureView", "do not do sly textureView, config ERROR", null);
            return;
        }
        m2.j("MicroMsg.MMTextureView", "detect texture problem, sly", null);
        try {
            if (this.f164557d == null) {
                Field declaredField = TextureView.class.getDeclaredField("mSurface");
                this.f164557d = declaredField;
                declaredField.setAccessible(true);
            }
            SurfaceTexture surfaceTexture2 = (SurfaceTexture) this.f164557d.get(this);
            if (surfaceTexture2 == null) {
                m2.j("MicroMsg.MMTextureView", "detect texture problem, no wrap", null);
                return;
            }
            if (surfaceTexture2 instanceof m) {
                m2.j("MicroMsg.MMTextureView", "detect texture problem, wrapped", null);
                return;
            }
            m mVar = new m(0);
            mVar.f208618a = surfaceTexture2;
            this.f164557d.set(this, mVar);
            m2.j("MicroMsg.MMTextureView", "detect texture problem, wrap", null);
        } catch (IllegalAccessException e16) {
            m2.n("MicroMsg.MMTextureView", e16, "", new Object[0]);
            m2.e("MicroMsg.MMTextureView", "detect texture problem, IllegalAccessException", null);
        } catch (IllegalArgumentException e17) {
            m2.n("MicroMsg.MMTextureView", e17, "", new Object[0]);
            m2.e("MicroMsg.MMTextureView", "detect texture problem, IllegalArgumentException", null);
        } catch (NoSuchFieldException e18) {
            m2.n("MicroMsg.MMTextureView", e18, "", new Object[0]);
            m2.e("MicroMsg.MMTextureView", "detect texture problem, NoSuchFieldException", null);
        }
    }

    public MMTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f164558e = false;
    }

    public MMTextureView(Context context) {
        super(context);
        this.f164558e = false;
    }
}
