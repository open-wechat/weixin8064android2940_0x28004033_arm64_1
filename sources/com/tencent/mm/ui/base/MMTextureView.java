package com.tencent.mm.ui.base;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;
import eo.h;
import java.lang.reflect.Field;
import tw4.e7;
import tw4.h6;
import vn.v1;

/* loaded from: classes13.dex */
public class MMTextureView extends TextureView implements e7 {

    /* renamed from: d, reason: collision with root package name */
    public Field f186000d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f186001e;

    /* renamed from: f, reason: collision with root package name */
    public Object f186002f;

    /* renamed from: g, reason: collision with root package name */
    public Object f186003g;

    public MMTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186001e = false;
    }

    public void B() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.MMTextureView", "hookInnerDetach", null);
            Field declaredField = TextureView.class.getDeclaredField("mLayer");
            declaredField.setAccessible(true);
            this.f186002f = declaredField.get(this);
            declaredField.set(this, null);
            Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
            declaredField2.setAccessible(true);
            this.f186003g = declaredField2.get(this);
            declaredField2.set(this, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "", new Object[0]);
        }
    }

    public void C() {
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
            if (this.f186000d == null) {
                Field declaredField = TextureView.class.getDeclaredField("mSurface");
                this.f186000d = declaredField;
                declaredField.setAccessible(true);
            }
            SurfaceTexture surfaceTexture = (SurfaceTexture) this.f186000d.get(this);
            if (surfaceTexture == null) {
                m2.j("MicroMsg.MMTextureView", "detect texture problem, no wrap", null);
                return;
            }
            if (surfaceTexture instanceof h6) {
                m2.j("MicroMsg.MMTextureView", "detect texture problem, wrapped", null);
                return;
            }
            h6 h6Var = new h6(0);
            h6Var.f367671a = surfaceTexture;
            this.f186000d.set(this, h6Var);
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

    public void D() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            m2.j("MicroMsg.MMTextureView", "unHookInnerDetach", null);
            if (this.f186002f != null) {
                Field declaredField = TextureView.class.getDeclaredField("mLayer");
                declaredField.setAccessible(true);
                declaredField.set(this, this.f186002f);
                this.f186002f = null;
            }
            if (this.f186003g != null) {
                Field declaredField2 = TextureView.class.getDeclaredField("mSurface");
                declaredField2.setAccessible(true);
                declaredField2.set(this, this.f186003g);
                this.f186003g = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "", new Object[0]);
        }
    }

    @Override // android.view.View
    public void destroyDrawingCache() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.destroyDrawingCache();
        if (this.f186001e) {
            D();
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f186001e) {
            B();
        }
        super.onAttachedToWindow();
        if (this.f186001e) {
            D();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f186001e) {
            B();
            return;
        }
        try {
            super.onDetachedFromWindow();
        } catch (Exception e16) {
            m2.n("MicroMsg.MMTextureView", e16, "unkown error", new Object[0]);
        }
    }

    @Override // tw4.e7
    public void setInterceptDetach(boolean z16) {
        this.f186001e = z16;
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        super.setSurfaceTexture(surfaceTexture);
        C();
    }

    public MMTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186001e = false;
    }

    public MMTextureView(Context context) {
        super(context);
        this.f186001e = false;
    }
}
