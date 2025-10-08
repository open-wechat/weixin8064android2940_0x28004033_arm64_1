package gx0;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.adplayable.jsapi.MagicPlayableContainer;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnError;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnPlayableCustomEventNew;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import j23.c0;
import j23.e0;
import j23.q;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import lf0.g;
import p23.r0;

/* loaded from: classes8.dex */
public final class f extends hx0.a implements c0, q {

    /* renamed from: d */
    public e0 f256764d;

    /* renamed from: e */
    public FrameLayout f256765e;

    /* renamed from: f */
    public FrameLayout f256766f;

    /* renamed from: g */
    public fx0.a f256767g;

    /* renamed from: h */
    public boolean f256768h;

    /* renamed from: i */
    public boolean f256769i;

    /* renamed from: n */
    public b43.q f256771n;

    /* renamed from: o */
    public di5.a f256772o;

    /* renamed from: m */
    public final CopyOnWriteArrayList f256770m = new CopyOnWriteArrayList();

    /* renamed from: p */
    public final List f256773p = ph5.c0.i(new hx0.b(), new cj.b(), new r33.d("MagicNewAdPlayable"), new r33.a("MagicNewAdPlayable"), new hx0.c());

    @Override // hx0.a
    public FrameLayout C() {
        return this.f256765e;
    }

    @Override // hx0.a
    public fx0.a D() {
        return this.f256767g;
    }

    public final void E() {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "release", null);
        this.f256767g = null;
        v.V(new c(this));
        this.f256766f = null;
        this.f256765e = null;
        this.f256768h = false;
        this.f256769i = false;
        this.f256770m.clear();
        b43.q qVar = this.f256771n;
        if (qVar != null) {
            qVar.b();
        }
        e0 e0Var = this.f256764d;
        if (e0Var != null) {
            ((r0) e0Var).n();
        }
        this.f256764d = null;
    }

    public final void F(String key, String value) {
        o.g(key, "key");
        o.g(value, "value");
        v.V(new d(this, key, value));
    }

    @Override // j23.q
    public void F3(String envId, String msg) {
        o.g(envId, "envId");
        o.g(msg, "msg");
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onJSException msg:".concat(msg), null);
        MbJsEventOnError mbJsEventOnError = new MbJsEventOnError();
        g gVar = new g();
        gVar.h(StateEvent.Name.MESSAGE, msg);
        gVar.h("stack", msg);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        F(mbJsEventOnError.f139165d, string);
    }

    public final void G(FrameLayout containerView) {
        o.g(containerView, "containerView");
        StringBuilder sb6 = new StringBuilder("setContainerView playableContainerView null:");
        sb6.append(this.f256765e == null);
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", sb6.toString(), null);
        this.f256765e = containerView;
        b43.q qVar = this.f256771n;
        if (qVar != null) {
            qVar.a(containerView);
        }
        Context context = containerView.getContext();
        o.f(context, "getContext(...)");
        MagicPlayableContainer magicPlayableContainer = new MagicPlayableContainer(context, null, 0, 6, null);
        this.f256766f = magicPlayableContainer;
        FrameLayout frameLayout = this.f256765e;
        o.d(frameLayout);
        magicPlayableContainer.setLayoutParams(frameLayout.getLayoutParams());
        FrameLayout frameLayout2 = this.f256765e;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.f256766f);
        }
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "add playableCanvasView", null);
    }

    @Override // j23.c0
    public void J2(int i16, View view, int i17, int i18, int i19, int i26) {
        o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onCanvasViewLayout canvasId:" + i16 + " left:" + i17 + " top:" + i18 + " width:" + i19 + " height:" + i26, null);
    }

    @Override // j23.q
    public void S7() {
        FrameLayout frameLayout;
        Context context;
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onConnException", null);
        fx0.a aVar = this.f256767g;
        if (aVar != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            fx0.a.a(aVar, 2, "android connException", null, 4, null);
        }
        MbJsEventOnError mbJsEventOnError = new MbJsEventOnError();
        g gVar = new g();
        gVar.h(StateEvent.Name.MESSAGE, "onConnException");
        gVar.h("stack", "");
        String string = gVar.toString();
        o.f(string, "toString(...)");
        F(mbJsEventOnError.f139165d, string);
        di5.a aVar2 = this.f256772o;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        if (!vs4.c.a() || (frameLayout = this.f256765e) == null || (context = frameLayout.getContext()) == null) {
            return;
        }
        v.V(new b(context));
    }

    @Override // j23.q
    public void b() {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onMainScriptInjected", null);
        e0 e0Var = this.f256764d;
        if (e0Var != null) {
            synchronized (e0Var) {
                for (a aVar : this.f256770m) {
                    ((r0) e0Var).o(aVar.f256756a, aVar.f256757b);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("sendEvent pending:");
                    sb6.append(aVar.f256756a);
                    sb6.append(" value:");
                    String str = aVar.f256757b;
                    int length = str.length();
                    if (length > 200) {
                        length = 200;
                    }
                    String strSubstring = str.substring(0, length);
                    o.f(strSubstring, "substring(...)");
                    sb6.append(strSubstring);
                    m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", sb6.toString(), null);
                }
                this.f256770m.clear();
                this.f256769i = true;
            }
        }
    }

    @Override // j23.c0
    public void j7(int i16, View view) {
        o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onCanvasViewDestroy canvasId:" + i16, null);
        FrameLayout frameLayout = this.f256765e;
        if (frameLayout != null) {
            frameLayout.removeView(view);
        }
    }

    @Override // j23.q
    public void onCreated() {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onCreated", null);
    }

    @Override // j23.q
    public void onDestroy(int i16) {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onDestroy reason:" + i16, null);
    }

    @Override // j23.q
    public void onPause() {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onPause", null);
    }

    @Override // j23.q
    public void onResume() {
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onResume", null);
    }

    @Override // j23.c0
    public void p(int i16, boolean z16) {
        e0 e0Var;
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onCanvasViewFirstFrameRendered canvasId:" + i16, null);
        fx0.a aVar = this.f256767g;
        if (aVar != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            fx0.a.a(aVar, 1, "", null, 4, null);
        }
        MbJsEventOnPlayableCustomEventNew mbJsEventOnPlayableCustomEventNew = new MbJsEventOnPlayableCustomEventNew();
        g gVar = new g();
        gVar.h("eventName", "playableFirstFrame");
        gVar.h("data", "");
        String string = gVar.toString();
        o.f(string, "toString(...)");
        F(mbJsEventOnPlayableCustomEventNew.f139165d, string);
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "pauseJsThread manualPause:" + this.f256768h, null);
        if (!this.f256768h || (e0Var = this.f256764d) == null) {
            return;
        }
        ((r0) e0Var).r();
    }

    @Override // j23.c0
    public void z6(int i16, View view) {
        o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "onCanvasViewCreated canvasId:" + i16, null);
        FrameLayout frameLayout = this.f256766f;
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }
}
