package com.tencent.mm.live.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import di5.a;
import di5.l;
import di5.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import wi0.b;
import wi0.d;
import wi0.e;
import wi0.f;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b*\u0010+J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\nJ\u0012\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\"\u0010\u0012\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR'\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\u00a8\u0006,"}, d2 = {"Lcom/tencent/mm/live/core/view/LivePreviewView;", "Landroid/widget/RelativeLayout;", "Lti0/a;", "callback", "Loh5/f0;", "setPluginCallback", "Landroid/view/TextureView;", "getCameraView", "cameraView", "setCameraView", "Landroid/view/ViewGroup;", "getCameraLayout", "setCameraOptionPreviewView", "", "enable", "setCameraOptionEnable", "Lkotlin/Function2;", "", "setPreviewTouchListener", "Ljava/util/ArrayList;", "Lui0/a;", "getTRTCDataList", "Lcom/tencent/mm/live/core/trtc/TRTCVideoRatioLayout;", "e", "Lcom/tencent/mm/live/core/trtc/TRTCVideoRatioLayout;", "getRenderRatioLayout", "()Lcom/tencent/mm/live/core/trtc/TRTCVideoRatioLayout;", "setRenderRatioLayout", "(Lcom/tencent/mm/live/core/trtc/TRTCVideoRatioLayout;)V", "renderRatioLayout", "Ljava/util/LinkedList;", "Ljava/lang/ref/WeakReference;", "Lwi0/b;", "s", "Loh5/g;", "getTouchCallbackWeakList", "()Ljava/util/LinkedList;", "touchCallbackWeakList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class LivePreviewView extends RelativeLayout {

    /* renamed from: d */
    public final String f64607d;

    /* renamed from: e, reason: from kotlin metadata */
    public TRTCVideoRatioLayout renderRatioLayout;

    /* renamed from: f */
    public final LiveCameraOptionView f64609f;

    /* renamed from: g */
    public p f64610g;

    /* renamed from: h */
    public long f64611h;

    /* renamed from: i */
    public l f64612i;

    /* renamed from: m */
    public p f64613m;

    /* renamed from: n */
    public p f64614n;

    /* renamed from: o */
    public a f64615o;

    /* renamed from: p */
    public a f64616p;

    /* renamed from: q */
    public TextureView f64617q;

    /* renamed from: r */
    public volatile boolean f64618r;

    /* renamed from: s, reason: from kotlin metadata */
    public final g touchCallbackWeakList;

    /* renamed from: t */
    public final e f64620t;

    public LivePreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64607d = "MicroMsg.LiveCore";
        this.f64611h = -1L;
        this.touchCallbackWeakList = h.a(f.f392187d);
        this.f64620t = new e(this);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bs3, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.lxk);
        o.f(viewFindViewById, "findViewById(...)");
        this.renderRatioLayout = (TRTCVideoRatioLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.i9t);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f64609f = (LiveCameraOptionView) viewInflate.findViewById(R.id.i7_);
        j1.u().d().r(y2.USERINFO_LIVE_DEBUG_VIEW_INT_SYNC, 0);
    }

    public final LinkedList<WeakReference<b>> getTouchCallbackWeakList() {
        return (LinkedList) ((n) this.touchCallbackWeakList).getValue();
    }

    public final void b(b callback, boolean z16) {
        LiveCameraOptionView liveCameraOptionView;
        o.g(callback, "callback");
        boolean z17 = false;
        if (z16) {
            getTouchCallbackWeakList().add(0, new WeakReference<>(callback));
        } else {
            getTouchCallbackWeakList().add(new WeakReference<>(callback));
        }
        if (this.f64618r) {
            return;
        }
        this.f64618r = true;
        qh0.g gVar = qh0.g.f336979a;
        if (qh0.g.f336980b != null && k4.f304092a.B1()) {
            z17 = true;
        }
        if (!z17 || (liveCameraOptionView = this.f64609f) == null) {
            return;
        }
        liveCameraOptionView.setTouchCallback(new d(this));
    }

    public final TXCloudVideoView c(String str, int i16) {
        TRTCVideoRatioLayout tRTCVideoRatioLayout = this.renderRatioLayout;
        if (str == null) {
            str = "";
        }
        return tRTCVideoRatioLayout.a(str, i16).getVideoView();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.util.ArrayList r8, android.graphics.Rect r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.live.core.view.LivePreviewView.d(java.util.ArrayList, android.graphics.Rect, boolean):void");
    }

    public final void e(b callback) {
        o.g(callback, "callback");
        try {
            Iterator<WeakReference<b>> it = getTouchCallbackWeakList().iterator();
            o.f(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference<b> next = it.next();
                o.f(next, "next(...)");
                if (o.b(next.get(), callback)) {
                    it.remove();
                }
            }
        } catch (Exception e16) {
            m2.e(this.f64607d, "removeTouchCallback " + e16.getMessage(), null);
        }
    }

    public final void f(l lVar, p pVar) {
        this.f64612i = lVar;
        this.f64613m = pVar;
        TextureView textureView = this.f64617q;
        e eVar = this.f64620t;
        if (textureView == null) {
            getCameraView().setSurfaceTextureListener(eVar);
        } else if (textureView != null) {
            textureView.setSurfaceTextureListener(eVar);
        }
        m2.j(this.f64607d, "setupSurface " + eVar + " cameraOptionPreviewView: " + this.f64617q, null);
    }

    public final ViewGroup getCameraLayout() {
        return this.renderRatioLayout.getF64578m();
    }

    public final TextureView getCameraView() {
        return this.renderRatioLayout.getCameraView();
    }

    public final TRTCVideoRatioLayout getRenderRatioLayout() {
        return this.renderRatioLayout;
    }

    public final ArrayList<ui0.a> getTRTCDataList() {
        return this.renderRatioLayout.getTRTCDataList();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p pVar;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f64611h = System.currentTimeMillis();
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            if (this.f64611h > 0 && System.currentTimeMillis() - this.f64611h <= ViewConfiguration.getTapTimeout() && (pVar = this.f64610g) != null) {
                pVar.invoke(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
            }
            this.f64611h = -1L;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCameraOptionEnable(boolean r4) {
        /*
            r3 = this;
            qh0.g r0 = qh0.g.f336979a
            sh0.g r0 = qh0.g.f336980b
            r1 = 0
            if (r0 == 0) goto L11
            md2.k4 r0 = md2.k4.f304092a
            boolean r0 = r0.B1()
            r2 = 1
            if (r0 != r2) goto L11
            goto L12
        L11:
            r2 = r1
        L12:
            if (r2 == 0) goto L21
            com.tencent.mm.live.core.view.LiveCameraOptionView r0 = r3.f64609f
            if (r0 != 0) goto L19
            goto L21
        L19:
            if (r4 == 0) goto L1c
            goto L1e
        L1c:
            r1 = 8
        L1e:
            r0.setVisibility(r1)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.live.core.view.LivePreviewView.setCameraOptionEnable(boolean):void");
    }

    public final void setCameraOptionPreviewView(TextureView textureView) {
        this.f64617q = textureView;
    }

    public final void setCameraView(TextureView cameraView) {
        o.g(cameraView, "cameraView");
        this.renderRatioLayout.setCameraView(cameraView);
    }

    public final void setPluginCallback(ti0.a callback) {
        o.g(callback, "callback");
        this.renderRatioLayout.setPluginCallback(callback);
    }

    public final void setPreviewTouchListener(p pVar) {
        this.f64610g = pVar;
    }

    public final void setRenderRatioLayout(TRTCVideoRatioLayout tRTCVideoRatioLayout) {
        o.g(tRTCVideoRatioLayout, "<set-?>");
        this.renderRatioLayout = tRTCVideoRatioLayout;
    }
}
