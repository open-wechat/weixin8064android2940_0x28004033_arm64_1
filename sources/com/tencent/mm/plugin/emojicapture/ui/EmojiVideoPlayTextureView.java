package com.tencent.mm.plugin.emojicapture.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cv1.g;
import cv1.p;
import cv1.r;
import cv1.s;
import cv1.t;
import cv1.u;
import cv1.v;
import di5.a;
import h63.c;
import h63.j;
import h63.n;
import hv1.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001e\u0010\u001fB!\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010 \u001a\u00020\u0018\u00a2\u0006\u0004\b\u001e\u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0017\u001a\u00020\fJ\u0006\u0010\u0019\u001a\u00020\u0018\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/EmojiVideoPlayTextureView;", "Lcom/tencent/mm/ui/base/MMTextureView;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "setVideoPath", "getVideoPath", "Lcom/tencent/mm/pluginsdk/ui/tools/r3;", "callback", "setVideoCallback", "Lkotlin/Function0;", "setOnDrawCallback", "", TPReportKeys.Common.COMMON_MEDIA_RATE, "setPlayRate", "", "removeBgEnable", "setRemoveBgEnable", "remove", "setRemoveBackground", "Lou4/j;", "pack", "setSticker", "getPlayRate", "", "getDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiVideoPlayTextureView extends MMTextureView {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f93079z = 0;

    /* renamed from: h, reason: collision with root package name */
    public final String f93080h;

    /* renamed from: i, reason: collision with root package name */
    public final l f93081i;

    /* renamed from: m, reason: collision with root package name */
    public final g f93082m;

    /* renamed from: n, reason: collision with root package name */
    public String f93083n;

    /* renamed from: o, reason: collision with root package name */
    public j f93084o;

    /* renamed from: p, reason: collision with root package name */
    public int f93085p;

    /* renamed from: q, reason: collision with root package name */
    public int f93086q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f93087r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f93088s;

    /* renamed from: t, reason: collision with root package name */
    public Surface f93089t;

    /* renamed from: u, reason: collision with root package name */
    public r3 f93090u;

    /* renamed from: v, reason: collision with root package name */
    public a f93091v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f93092w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f93093x;

    /* renamed from: y, reason: collision with root package name */
    public final c f93094y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiVideoPlayTextureView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f93080h = "MicroMsg.EmojiVideoPlayTextureView";
        l lVar = new l();
        this.f93081i = lVar;
        g gVar = new g(lVar);
        this.f93082m = gVar;
        this.f93083n = "";
        this.f93088s = true;
        setSurfaceTextureListener(gVar);
        setOpaque(false);
        gVar.f206402n = new cv1.o(this);
        gVar.f206403o = new p(this);
        this.f93094y = new r(this);
    }

    public final void E() {
        j jVar;
        Surface surface;
        Object[] objArr = {Integer.valueOf(hashCode()), this.f93083n};
        String str = this.f93080h;
        m2.j(str, "%d open video [%s]", objArr);
        j jVar2 = this.f93084o;
        if (jVar2 != null) {
            jVar2.f259376g = null;
            jVar2.o();
            j jVar3 = this.f93084o;
            if (jVar3 != null) {
                jVar3.h();
            }
            this.f93084o = null;
        }
        if (x8.K0(this.f93083n) || this.f93089t == null) {
            m2.s(str, "%d open video but path is null or mSurface is null", Integer.valueOf(hashCode()));
            return;
        }
        try {
            this.f93087r = false;
            j jVar4 = new j(Looper.getMainLooper(), false, 0);
            this.f93084o = jVar4;
            jVar4.m(this.f93083n);
            j jVar5 = this.f93084o;
            if (jVar5 != null) {
                jVar5.l(false);
            }
            j jVar6 = this.f93084o;
            if (jVar6 != null) {
                jVar6.j(false);
            }
            j jVar7 = this.f93084o;
            if (jVar7 != null) {
                jVar7.f259376g = this.f93094y;
            }
            if (jVar7 != null && (surface = this.f93089t) != null) {
                n nVar = jVar7.f259375f;
                m2.j("MicroMsg.VideoPlayerImpl", "%s set surface[%d] ", nVar.a(), Integer.valueOf(surface.hashCode()));
                nVar.f259396l.f259403w = surface;
            }
            j jVar8 = this.f93084o;
            if (jVar8 != null) {
                jVar8.f259375f.f259396l.getClass();
            }
            j jVar9 = this.f93084o;
            if (jVar9 != null) {
                jVar9.k(true);
            }
            if (this.f93089t == null || (jVar = this.f93084o) == null) {
                return;
            }
            jVar.g();
        } catch (Exception e16) {
            m2.n(str, e16, "prepare async error %s", e16.getMessage());
            r3 r3Var = this.f93090u;
            if (r3Var != null) {
                r3Var.onError(-1, -1);
            }
        }
    }

    public final int getDuration() {
        j jVar = this.f93084o;
        if (jVar == null) {
            return 0;
        }
        o.d(jVar);
        return (int) jVar.f259375f.f259390f;
    }

    public final float getPlayRate() {
        h63.o oVar;
        j jVar = this.f93084o;
        if (jVar == null) {
            return 1.0f;
        }
        o.d(jVar);
        n nVar = jVar.f259375f;
        if (nVar == null || (oVar = nVar.f259396l) == null) {
            return 1.0f;
        }
        return oVar.C;
    }

    /* renamed from: getVideoPath, reason: from getter */
    public final String getF93083n() {
        return this.f93083n;
    }

    public final void setOnDrawCallback(a aVar) {
        this.f93091v = aVar;
    }

    public final void setPlayRate(float f16) {
        n nVar;
        h63.o oVar;
        j jVar = this.f93084o;
        if (jVar == null || (nVar = jVar.f259375f) == null || (oVar = nVar.f259396l) == null || f16 <= 0.0f) {
            return;
        }
        oVar.C = f16;
    }

    public final void setRemoveBackground(boolean z16) {
        this.f93082m.b(new s(this, z16));
    }

    public final void setRemoveBgEnable(boolean z16) {
    }

    public final void setSticker(ou4.j jVar) {
        this.f93082m.b(new t(this, jVar));
    }

    public final void setVideoCallback(r3 callback) {
        o.g(callback, "callback");
        this.f93090u = callback;
    }

    public final void setVideoPath(String path) {
        o.g(path, "path");
        m2.j(this.f93080h, "%d set video path [%s]", Integer.valueOf(hashCode()), path);
        this.f93083n = path;
        E();
        requestLayout();
    }

    public final boolean start() {
        j jVar = this.f93084o;
        String str = this.f93080h;
        if (jVar == null || !this.f93087r) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(hashCode());
            objArr[1] = Boolean.valueOf(this.f93084o == null);
            objArr[2] = Boolean.valueOf(this.f93087r);
            m2.s(str, "%d player is null[%b] or it prepared [%b]", objArr);
            return false;
        }
        Object[] objArr2 = new Object[4];
        objArr2[0] = Integer.valueOf(hashCode());
        objArr2[1] = Boolean.valueOf(this.f93093x);
        objArr2[2] = Boolean.valueOf(this.f93092w);
        objArr2[3] = Boolean.valueOf(this.f93089t != null);
        m2.j(str, "%d player start pauseWhenUpdated[%b] pauseByDestroyed[%b] surface[%b]", objArr2);
        if (this.f93089t == null) {
            this.f93092w = true;
            return true;
        }
        if (this.f93093x) {
            this.f93092w = true;
            this.f93093x = false;
            return true;
        }
        j jVar2 = this.f93084o;
        if (jVar2 != null) {
            jVar2.n();
        }
        this.f93082m.b(new u(this));
        return true;
    }

    public final void stop() {
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j(this.f93080h, "%d player stop [%s]", numValueOf, new c4());
        j jVar = this.f93084o;
        if (jVar != null) {
            jVar.f259376g = null;
        }
        if (jVar != null) {
            jVar.o();
        }
        j jVar2 = this.f93084o;
        if (jVar2 != null) {
            jVar2.h();
        }
        this.f93082m.b(new v(this));
        this.f93084o = null;
        this.f93086q = 0;
        this.f93085p = 0;
        this.f93087r = false;
        this.f93083n = "";
        setSurfaceTextureListener(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiVideoPlayTextureView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f93080h = "MicroMsg.EmojiVideoPlayTextureView";
        l lVar = new l();
        this.f93081i = lVar;
        g gVar = new g(lVar);
        this.f93082m = gVar;
        this.f93083n = "";
        this.f93088s = true;
        setSurfaceTextureListener(gVar);
        setOpaque(false);
        gVar.f206402n = new cv1.o(this);
        gVar.f206403o = new p(this);
        this.f93094y = new r(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiVideoPlayTextureView(Context context) {
        super(context);
        o.g(context, "context");
        this.f93080h = "MicroMsg.EmojiVideoPlayTextureView";
        l lVar = new l();
        this.f93081i = lVar;
        g gVar = new g(lVar);
        this.f93082m = gVar;
        this.f93083n = "";
        this.f93088s = true;
        setSurfaceTextureListener(gVar);
        setOpaque(false);
        gVar.f206402n = new cv1.o(this);
        gVar.f206403o = new p(this);
        this.f93094y = new r(this);
    }
}
