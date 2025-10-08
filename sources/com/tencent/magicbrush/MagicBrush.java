package com.tencent.magicbrush;

import android.os.Handler;
import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.magicbrush.internal.EventDispatcher;
import com.tencent.magicbrush.ui.MBViewManager;
import com.tencent.magicbrush.ui.MagicBrushView;
import fg.d0;
import fg.e0;
import fg.x$$a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/magicbrush/MagicBrush;", "Lcom/tencent/magicbrush/MBRuntime;", "", "windowId", "Loh5/f0;", "onFirstFrameRendered", "canvasId", "virtualElementId", "type", "onScreenCanvasRenderingContextCreated", "fg/y", "fg/z", "fg/a0", "fg/b0", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class MagicBrush extends MBRuntime {

    /* renamed from: p */
    public static final /* synthetic */ int f30025p = 0;

    /* renamed from: j */
    public final b0 f30026j;

    /* renamed from: k */
    public final og.d f30027k = new og.d();

    /* renamed from: l */
    public final og.d f30028l = new og.d();

    /* renamed from: m */
    public final MBViewManager f30029m = new MBViewManager();

    /* renamed from: n */
    public final fg.b f30030n = new fg.b(this);

    /* renamed from: o */
    public final fg.b0 f30031o;

    public MagicBrush(a aVar, kotlin.jvm.internal.i iVar) {
        this.f30026j = aVar;
        MBRuntime.MBParams mBParams = aVar.F;
        this.f30018b = mBParams;
        kg.a aVar2 = aVar.f30040g;
        if (aVar2 != null) {
            mBParams.file_system_ = new jg.f(aVar2, this);
        }
        BaseImageDecodeService baseImageDecodeService = aVar.f30041h.f228809e;
        if (baseImageDecodeService != null) {
            baseImageDecodeService.addDecodeEventListener(new fg.z(this));
        }
        this.f30020d = baseImageDecodeService;
        this.f30017a = nativeCreate(this.f30018b, baseImageDecodeService, new EventDispatcher(this));
        jg.a aVar3 = aVar.f30035b;
        kotlin.jvm.internal.o.d(aVar3);
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.set_jsthread_handler ", new Object[0]);
        if (this.f30022f != null) {
            hg.i.a("MicroMsg.MagicBrush.MBRuntime", "Why you set_jsthread_handler twice, unexpected behaviour.", new Object[0]);
        } else {
            this.f30022f = new jg.g(this.f30017a, aVar3);
        }
        this.f30021e = new MBExternalTexturePlugin(this);
        this.f30031o = aVar.f30042i;
        this.f30023g = ng.c.f310993h.a(this, this.f30022f, this.f30018b.animationFrameHandlerStrategy);
        if (this.f30022f == null) {
            throw new IllegalStateException("[MBRuntime] JsThreadHandler not registered.");
        }
        if (this.f30021e == null) {
            throw new IllegalStateException("[MBRuntime] ExternalTextureMgr not registered.");
        }
        if (this.f30017a == 0) {
            hg.i.b("MicroMsg.MagicBrush.MBRuntime", "init. mNativeInst == 0", new Object[0]);
        } else {
            n(new Runnable() { // from class: fg.i$$c
                @Override // java.lang.Runnable
                public final void run() {
                    MBRuntime mBRuntime = this;
                    mBRuntime.nativeInit(mBRuntime.f30017a, mBRuntime.f30021e);
                }
            });
        }
        di5.a aVar4 = aVar.f30036c;
        kotlin.jvm.internal.o.d(aVar4);
        n(new x$$a(aVar4, this));
    }

    @Override // com.tencent.magicbrush.MBRuntime
    /* renamed from: b, reason: from getter */
    public fg.b getF30030n() {
        return this.f30030n;
    }

    public final void onFirstFrameRendered(int i16) {
        try {
            this.f30028l.c(new d0(i16));
        } catch (Exception e16) {
            hg.i.c("MagicBrush", e16, "dispatch event failed", new Object[0]);
        }
    }

    public final void onScreenCanvasRenderingContextCreated(int i16, int i17, int i18) {
        try {
            MagicBrushView magicBrushViewFind = this.f30029m.find(i17);
            magicBrushViewFind.setCanvasId(i16);
            magicBrushViewFind.getRenderingContextListeners().d(new e0(i18));
        } catch (Exception e16) {
            hg.i.a("MagicBrush", "onScreenCanvasRenderingContextCreated error: " + e16, new Object[0]);
        }
    }

    @Override // com.tencent.magicbrush.MBRuntime
    /* renamed from: p, reason: from getter */
    public fg.b0 getF30031o() {
        return this.f30031o;
    }

    @Override // com.tencent.magicbrush.MBRuntime
    /* renamed from: q, reason: from getter */
    public MBViewManager getF30029m() {
        return this.f30029m;
    }

    public void r() {
        hg.i.b("MagicBrush", "MagicBrush is destroying...", new Object[0]);
        hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.destroy", new Object[0]);
        fg.h hVar = this.f30024h;
        Handler handler = hVar.f228817d;
        if (handler != null) {
            handler.removeCallbacks(hVar.f228818e);
            hVar.f228817d = null;
        }
        if (this.f30017a == 0) {
            hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.destroy skip outside", new Object[0]);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                if (this.f30017a == 0) {
                    hg.i.b("MicroMsg.MagicBrush.MBRuntime", "MBRuntime.destroy skip inside, lock [%d]ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                } else {
                    this.f30023g.a();
                    long j16 = this.f30017a;
                    this.f30022f = null;
                    this.f30020d = null;
                    this.f30017a = 0L;
                    nativeDestroy(j16);
                }
            }
        }
        this.f30029m.clear$lib_magicbrush_nano_release();
        this.f30027k.b();
        this.f30028l.b();
        hg.i.b("MagicBrush", "MagicBrush is destroying...[done]", new Object[0]);
    }

    public final fg.b s() {
        return this.f30030n;
    }

    public final void t(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        hg.i.b("MagicBrush", "hy: trigger load ".concat(name), new Object[0]);
        hg.d.b(name);
        String strA = hg.d.f261298b.a(name);
        if (strA != null) {
            if (!(strA.length() == 0)) {
                if (kotlin.jvm.internal.o.b(name, "mmbox2d")) {
                    nativeLazyLoadBox2D(this.f30017a, strA);
                    return;
                } else if (kotlin.jvm.internal.o.b(name, "mmphysx")) {
                    nativeLazyLoadPhysx(this.f30017a, strA);
                    return;
                } else {
                    hg.i.a("MagicBrush", "hy: not support", new Object[0]);
                    return;
                }
            }
        }
        hg.i.a("MagicBrush", "hy: can not find " + name + " path", new Object[0]);
    }

    public final void u(ng.b strategy) {
        kotlin.jvm.internal.o.g(strategy, "strategy");
        if (this.f30023g.b() == strategy) {
            return;
        }
        hg.i.b("MagicBrush", "MagicBrush is changing AnimationFrameHandler strategy from " + this.f30023g.b() + " to " + strategy, new Object[0]);
        ng.a aVar = ng.c.f310993h;
        jg.g jsThreadHandler = this.f30022f;
        kotlin.jvm.internal.o.f(jsThreadHandler, "jsThreadHandler");
        final ng.c cVarA = aVar.a(this, jsThreadHandler, strategy);
        n(new Runnable() { // from class: fg.x$$b
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = MagicBrush.f30025p;
                MagicBrush this$0 = this.f228893d;
                kotlin.jvm.internal.o.g(this$0, "this$0");
                ng.c toChange = cVarA;
                kotlin.jvm.internal.o.g(toChange, "$toChange");
                ng.c cVar = this$0.f30023g;
                cVar.h();
                this$0.f30023g = toChange;
                toChange.i();
                cVar.a();
            }
        });
    }
}
