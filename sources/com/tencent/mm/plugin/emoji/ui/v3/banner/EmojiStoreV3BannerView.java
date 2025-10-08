package com.tencent.mm.plugin.emoji.ui.v3.banner;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lu1.c;
import lu1.d;
import lu1.e;
import lu1.f;
import mu1.w;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u001bB\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0006J\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bJ\u0006\u0010\n\u001a\u00020\u0002J\b\u0010\f\u001a\u0004\u0018\u00010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerView;", "Landroid/widget/FrameLayout;", "Llu1/e;", "getDefaultBannerConfig", "Lcom/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerLayoutManager;", "getDefaultLayoutManger", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getNoLoopLayoutManager", "Landroidx/recyclerview/widget/c2;", "getCurrentAdapter", "getCurrentBannerConfig", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getCurrentBannerLayoutManager", "Lmu1/w;", "m", "Lmu1/w;", "getSizeResolver", "()Lmu1/w;", "setSizeResolver", "(Lmu1/w;)V", "sizeResolver", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "lu1/f", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiStoreV3BannerView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public e f92973d;

    /* renamed from: e, reason: collision with root package name */
    public final EmojiStoreV3BannerLayoutManager f92974e;

    /* renamed from: f, reason: collision with root package name */
    public final d f92975f;

    /* renamed from: g, reason: collision with root package name */
    public c2 f92976g;

    /* renamed from: h, reason: collision with root package name */
    public f f92977h;

    /* renamed from: i, reason: collision with root package name */
    public final RecyclerView f92978i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public w sizeResolver;

    /* renamed from: n, reason: collision with root package name */
    public final String f92980n;

    /* renamed from: o, reason: collision with root package name */
    public float f92981o;

    /* renamed from: p, reason: collision with root package name */
    public float f92982p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiStoreV3BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f92973d = getDefaultBannerConfig();
        this.f92974e = getDefaultLayoutManger();
        this.f92975f = new d();
        this.f92980n = "MicroMsg.EmojiStoreV3BannerView";
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.a8c, (ViewGroup) this, true).findViewById(R.id.f40070af2);
        o.f(viewFindViewById, "findViewById(...)");
        this.f92978i = (RecyclerView) viewFindViewById;
    }

    public final void a(int i16) {
        e f92973d = getF92973d();
        c2 c2Var = this.f92976g;
        if (c2Var != null) {
            if (i16 >= 2 && i16 < c2Var.getItemCount()) {
                f92973d.f300594c = false;
                f92973d.f300593b = true;
                f92973d.f300592a = false;
            } else if (i16 >= c2Var.getItemCount()) {
                f92973d.f300594c = false;
                f92973d.f300593b = false;
                f92973d.f300592a = false;
            } else {
                f92973d.f300594c = true;
                f92973d.f300593b = true;
                f92973d.f300592a = true;
            }
            d(f92973d);
        }
    }

    public final void b(e bannerConfig, c2 adapter) {
        o.g(bannerConfig, "bannerConfig");
        o.g(adapter, "adapter");
        d(bannerConfig);
        this.f92976g = adapter;
        this.f92978i.setAdapter(adapter);
        m2.j(this.f92980n, "banner setUp, adapter hash: " + adapter.hashCode(), null);
    }

    public final void c() {
        f fVar;
        f fVar2 = this.f92977h;
        if (fVar2 != null) {
            fVar2.removeCallbacksAndMessages(null);
        }
        e eVar = this.f92973d;
        if (!eVar.f300594c || (fVar = this.f92977h) == null) {
            return;
        }
        fVar.sendEmptyMessageDelayed(1, eVar.f300595d);
    }

    public final void d(e bannerConfig) {
        f fVar;
        o.g(bannerConfig, "bannerConfig");
        this.f92973d = bannerConfig;
        f fVar2 = this.f92977h;
        if (fVar2 != null) {
            fVar2.removeCallbacksAndMessages(null);
        }
        if (bannerConfig.f300594c && (fVar = this.f92977h) != null) {
            fVar.sendEmptyMessageDelayed(1, this.f92973d.f300595d);
        }
        boolean z16 = bannerConfig.f300592a;
        d dVar = this.f92975f;
        RecyclerView recyclerView = this.f92978i;
        if (!z16) {
            dVar.b(null);
            recyclerView.setLayoutManager(getNoLoopLayoutManager());
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.N(new c(bannerConfig.f300598g));
                return;
            }
            return;
        }
        dVar.b(recyclerView);
        dVar.f300589g = this.f92973d.f300597f;
        boolean z17 = bannerConfig.f300592a;
        dVar.f300588f = z17;
        EmojiStoreV3BannerLayoutManager emojiStoreV3BannerLayoutManager = this.f92974e;
        emojiStoreV3BannerLayoutManager.f92968g = z17;
        emojiStoreV3BannerLayoutManager.f92967f = bannerConfig.f300596e;
        emojiStoreV3BannerLayoutManager.f92969h = bannerConfig.f300598g;
        emojiStoreV3BannerLayoutManager.f92972n = bannerConfig.f300593b;
        recyclerView.setLayoutManager(emojiStoreV3BannerLayoutManager);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        f fVar;
        if (motionEvent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            requestDisallowInterceptTouchEvent(true);
            if (this.f92973d.f300594c && (fVar = this.f92977h) != null) {
                fVar.removeCallbacksAndMessages(null);
            }
            this.f92981o = motionEvent.getX();
            this.f92982p = motionEvent.getY();
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            if (this.f92973d.f300594c) {
                c();
            }
        } else if (action == 2) {
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            if (Math.abs(this.f92981o - x16) >= Math.abs(this.f92982p - y16)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            Math.abs(this.f92981o - x16);
            Math.abs(this.f92982p - y16);
            if (!this.f92973d.f300593b) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: getCurrentAdapter, reason: from getter */
    public final c2 getF92976g() {
        return this.f92976g;
    }

    /* renamed from: getCurrentBannerConfig, reason: from getter */
    public final e getF92973d() {
        return this.f92973d;
    }

    public final RecyclerView.LayoutManager getCurrentBannerLayoutManager() {
        return this.f92978i.getLayoutManager();
    }

    public final e getDefaultBannerConfig() {
        return new e(false, false, false, 0L, 0, 0, 0, 127, null);
    }

    public final EmojiStoreV3BannerLayoutManager getDefaultLayoutManger() {
        return new EmojiStoreV3BannerLayoutManager();
    }

    public final LinearLayoutManager getNoLoopLayoutManager() {
        return new LinearLayoutManager(getContext(), 0, false);
    }

    public final w getSizeResolver() {
        return this.sizeResolver;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f92977h == null) {
            Looper mainLooper = Looper.getMainLooper();
            o.f(mainLooper, "getMainLooper(...)");
            this.f92977h = new f(this, mainLooper);
            c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.f92977h;
        if (fVar != null) {
            fVar.removeCallbacksAndMessages(null);
        }
        f fVar2 = this.f92977h;
        if (fVar2 != null) {
            fVar2.removeCallbacksAndMessages(null);
            fVar2.f300599a.clear();
        }
        this.f92977h = null;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j(this.f92980n, "onSizeChanged w:" + i16 + ", h:" + i17 + ", oldw::" + i18 + ", oldH:" + i19, null);
        w wVar = this.sizeResolver;
        if (wVar != null) {
            wVar.d(i16);
            a(wVar.f307097b);
        }
    }

    public final void setSizeResolver(w wVar) {
        this.sizeResolver = wVar;
    }
}
