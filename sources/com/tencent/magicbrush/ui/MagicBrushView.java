package com.tencent.magicbrush.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.b0;
import com.tencent.magicbrush.handler.JsTouchEventHandler;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import java.util.Arrays;
import java.util.Iterator;
import ji5.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng.b;
import ng.h0;
import ng.p;
import ng.r;
import ng.y;
import og.d;
import og.i;
import org.chromium.base.BaseSwitches;
import ph5.x0;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\bC\u0002\u001fDE\u0015\u001b7B\u001b\b\u0016\u0012\u0006\u0010>\u001a\u00020=\u0012\b\u0010@\u001a\u0004\u0018\u00010?\u00a2\u0006\u0004\bA\u0010BJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\u000bH\u0016R*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b8\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00148\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00148\u0006\u00a2\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019R*\u0010*\u001a\u00020#2\u0006\u0010\t\u001a\u00020#8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\"\u00102\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\"\u00106\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R$\u0010<\u001a\u0002072\u0006\u0010\u0004\u001a\u0002078G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;\u00a8\u0006F"}, d2 = {"Lcom/tencent/magicbrush/ui/MagicBrushView;", "Landroid/widget/FrameLayout;", "Lng/r;", "getRendererView", BaseSwitches.V, "Loh5/f0;", "setRendererView", "Lcom/tencent/magicbrush/MagicBrush;", "getMagicBrush", "value", "setMagicBrush", "", "getDefaultBackground", "d", "I", "getVirtualElementId", "()I", "setVirtualElementId$lib_magicbrush_nano_release", "(I)V", "virtualElementId", "Log/d;", "Lng/w;", "f", "Log/d;", "getPreparedListeners", "()Log/d;", "preparedListeners", "Lng/x;", "g", "getRenderingContextListeners", "renderingContextListeners", "Lng/t;", "h", "getSurfaceListener", "surfaceListener", "", "i", "Z", "getOpaque", "()Z", "setOpaque", "(Z)V", TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE, "m", "getCanvasId", "setCanvasId", "canvasId", "o", "getEnableTouchEvent", "setEnableTouchEvent", "enableTouchEvent", "p", "getUseRawAxisTouchEvent", "setUseRawAxisTouchEvent", "useRawAxisTouchEvent", "Lng/y;", "getViewType", "()Lng/y;", "setViewType", "(Lng/y;)V", "viewType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ng/p", "ng/u", "ng/v", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public class MagicBrushView extends FrameLayout {

    /* renamed from: r */
    public static final p f30087r = new p(null);

    /* renamed from: s */
    public static final JsTouchEventHandler f30088s = new JsTouchEventHandler();

    /* renamed from: d, reason: from kotlin metadata */
    public int virtualElementId;

    /* renamed from: e */
    public r f30090e;

    /* renamed from: f, reason: from kotlin metadata */
    public final d preparedListeners;

    /* renamed from: g, reason: from kotlin metadata */
    public final d renderingContextListeners;

    /* renamed from: h, reason: from kotlin metadata */
    public final d surfaceListener;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String;

    /* renamed from: m, reason: from kotlin metadata */
    public int canvasId;

    /* renamed from: n */
    public MagicBrush f30096n;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean enableTouchEvent;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean useRawAxisTouchEvent;

    /* renamed from: q */
    public final h0 f30099q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicBrushView(Context context, AttributeSet attributeSet) {
        this(context, null, attributeSet, -1);
        o.g(context, "context");
    }

    public final void a() {
        if (!i.a()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        hg.i.b("MagicBrushView", "dlview: destroy this MagicBrushView %s", this);
        try {
            this.f30090e.onDestroy();
        } catch (Exception e16) {
            hg.i.c("MagicBrushView", e16, "dlview: destroy this MagicBrushView, invoke fail", new Object[0]);
        }
        Object surface = this.f30090e.getSurface();
        if (surface != null) {
            this.f30099q.a(surface, false);
        }
        this.f30090e.setSurfaceListener(null);
        MagicBrush magicBrush = this.f30096n;
        if (magicBrush != null) {
            magicBrush.f30029m.remove$lib_magicbrush_nano_release(this);
        } else {
            o.o("magicbrush");
            throw null;
        }
    }

    public final void b(boolean z16, int i16, l callback) {
        o.g(callback, "callback");
        r rVar = this.f30090e;
        MagicBrush magicBrush = this.f30096n;
        if (magicBrush != null) {
            rVar.d(z16, i16, callback, magicBrush);
        } else {
            o.o("magicbrush");
            throw null;
        }
    }

    public final int getCanvasId() {
        return this.canvasId;
    }

    public int getDefaultBackground() {
        return -16777216;
    }

    public final boolean getEnableTouchEvent() {
        return this.enableTouchEvent;
    }

    public final MagicBrush getMagicBrush() {
        MagicBrush magicBrush = this.f30096n;
        if (magicBrush != null) {
            return magicBrush;
        }
        o.o("magicbrush");
        throw null;
    }

    /* renamed from: getOpaque, reason: from getter */
    public final boolean getCom.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String() {
        return this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String;
    }

    public final d getPreparedListeners() {
        return this.preparedListeners;
    }

    /* renamed from: getRendererView, reason: from getter */
    public final r getF30090e() {
        return this.f30090e;
    }

    public final d getRenderingContextListeners() {
        return this.renderingContextListeners;
    }

    public final d getSurfaceListener() {
        return this.surfaceListener;
    }

    public final boolean getUseRawAxisTouchEvent() {
        return this.useRawAxisTouchEvent;
    }

    public final y getViewType() {
        return this.f30090e.getViewType();
    }

    public final int getVirtualElementId() {
        return this.virtualElementId;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        o.g(event, "event");
        if (!this.enableTouchEvent) {
            return super.onTouchEvent(event);
        }
        JsTouchEventHandler jsTouchEventHandler = f30088s;
        MagicBrush magicBrush = this.f30096n;
        if (magicBrush == null) {
            o.o("magicbrush");
            throw null;
        }
        long jD = jsTouchEventHandler.d(event, magicBrush.f30026j.d(), this.useRawAxisTouchEvent);
        MagicBrush magicBrush2 = this.f30096n;
        if (magicBrush2 != null) {
            magicBrush2.g(this.virtualElementId, this.canvasId, jD, jsTouchEventHandler.f30072c);
            return true;
        }
        o.o("magicbrush");
        throw null;
    }

    public final void setCanvasId(int i16) {
        this.canvasId = i16;
    }

    public final void setEnableTouchEvent(boolean z16) {
        this.enableTouchEvent = z16;
    }

    public final void setMagicBrush(MagicBrush value) {
        o.g(value, "value");
        this.f30096n = value;
        y viewType = getViewType();
        if (viewType == y.TextureView) {
            b0 b0Var = value.f30026j;
            if (!(b0Var.a() != b.EglSurfaceSwapLocker)) {
                throw new IllegalStateException(("ViewType [" + viewType + "] can not work with RAF mode[" + b0Var.a() + ']').toString());
            }
        }
        value.f30029m.add$lib_magicbrush_nano_release(this, -1);
    }

    public final void setOpaque(boolean z16) {
        if (getViewType() == y.SurfaceView) {
            hg.i.b("MagicBrushView", "SurfaceView[" + this.virtualElementId + "] can not be set to opaque", new Object[0]);
            this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String = false;
            return;
        }
        hg.i.b("MagicBrushView", "TextureView[" + this.virtualElementId + "] opaque set to [" + z16 + ']', new Object[0]);
        if (z16) {
            setBackgroundColor(getDefaultBackground());
        } else {
            setBackground(null);
        }
        Object obj = this.f30090e;
        if (obj instanceof TextureView) {
            o.e(obj, "null cannot be cast to non-null type android.view.TextureView");
            ((TextureView) obj).setOpaque(z16);
        }
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRendererView(r v16) {
        o.g(v16, "v");
        if (!i.a()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (o.b(v16, this.f30090e)) {
            return;
        }
        if (v16 instanceof TextureView) {
            TextureView textureView = (TextureView) v16;
            textureView.setOpaque(this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String);
            if (this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String) {
                setBackgroundColor(getDefaultBackground());
            } else {
                setBackground(null);
                textureView.setBackground(null);
            }
        }
        hg.i.b("MagicBrushView", "dlview: change rendererView to %s", v16);
        Object surface = this.f30090e.getSurface();
        h0 h0Var = this.f30099q;
        if (surface != null) {
            h0Var.a(surface, false);
        }
        this.f30090e.setSurfaceListener(null);
        View thisView = this.f30090e.getThisView();
        if (thisView != null) {
            removeView(thisView);
        }
        v16.setSurfaceListener(h0Var);
        View thisView2 = v16.getThisView();
        if (thisView2 != null) {
            addView(thisView2, -1, -1);
        }
        this.f30090e = v16;
    }

    public final void setUseRawAxisTouchEvent(boolean z16) {
        this.useRawAxisTouchEvent = z16;
    }

    public final void setViewType(y v16) {
        o.g(v16, "v");
        if (!i.a()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (v16 == this.f30090e.getViewType()) {
            hg.i.b("MagicBrushView", "dlview: viewType, cache hit", new Object[0]);
            return;
        }
        p pVar = f30087r;
        Context context = getContext();
        o.f(context, "context");
        setRendererView(pVar.a(context, v16));
    }

    public final void setVirtualElementId$lib_magicbrush_nano_release(int i16) {
        this.virtualElementId = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicBrushView(Context context, y viewType) {
        this(context, f30087r.a(context, viewType), null, -1);
        o.g(context, "context");
        o.g(viewType, "viewType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MagicBrushView(Context context, r renderer) {
        this(context, renderer, null, -1);
        o.g(context, "context");
        o.g(renderer, "renderer");
    }

    public MagicBrushView(Context context, r rVar, AttributeSet attributeSet, int i16) {
        r rVarA;
        super(context, attributeSet, i16);
        this.virtualElementId = -1;
        this.preparedListeners = new d();
        this.renderingContextListeners = new d();
        this.surfaceListener = new d();
        this.com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys.PlayerStep.PLAYER_CALLBACK_OPAQUE java.lang.String = true;
        this.enableTouchEvent = true;
        this.f30099q = new h0(this);
        p pVar = f30087r;
        if (rVar != null) {
            rVarA = rVar;
        } else {
            y yVar = y.TextureView;
            y yVar2 = null;
            if (attributeSet != null) {
                Iterator it = ji5.p.l(0, attributeSet.getAttributeCount()).iterator();
                while (((j) it).hasNext()) {
                    int iB = ((x0) it).b();
                    if (o.b("viewType", attributeSet.getAttributeName(iB))) {
                        String viewTypeName = attributeSet.getAttributeValue(iB);
                        o.f(viewTypeName, "viewTypeName");
                        if (o.b(viewTypeName, "SurfaceView") || o.b(viewTypeName, "TextureView")) {
                            yVar2 = o.b(viewTypeName, "SurfaceView") ? y.SurfaceView : yVar;
                        } else {
                            String str = String.format("ViewType must be [SurfaceView|TextureView], but is [%s]", Arrays.copyOf(new Object[]{viewTypeName}, 1));
                            o.f(str, "format(...)");
                            throw new IllegalStateException(str.toString());
                        }
                    }
                }
            }
            rVarA = pVar.a(context, yVar2 != null ? yVar2 : yVar);
        }
        this.f30090e = rVarA;
        rVarA.setSurfaceListener(this.f30099q);
        if (rVar instanceof TextureView) {
            setBackgroundColor(getDefaultBackground());
        }
        View thisView = this.f30090e.getThisView();
        if (thisView != null) {
            addView(thisView, -1, -1);
        }
    }
}
