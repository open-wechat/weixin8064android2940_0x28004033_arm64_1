package com.tencent.mm.plugin.luckymoney.story;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.MediaBannerIndicator;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.shadow.core.common.HostConstants;
import java.util.Objects;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010.\u001a\u00020-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010,\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010#\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeStoryViewPager;", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerAdapter;", "Lc75/c;", "storyAdapter", "Loh5/f0;", "setEnvelopeStoryAdapter", "Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager;", HostConstants.MANAGER_APPID, "setEnvelopeStoryVideoManager", "", "b2", "I", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "currentPosition", "Lcom/tencent/mm/view/MediaBannerIndicator;", "c2", "Lcom/tencent/mm/view/MediaBannerIndicator;", "getIndicator", "()Lcom/tencent/mm/view/MediaBannerIndicator;", "setIndicator", "(Lcom/tencent/mm/view/MediaBannerIndicator;)V", "indicator", "d2", "Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager;", "getStoryVideoManager", "()Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager;", "setStoryVideoManager", "(Lcom/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager;)V", "storyVideoManager", "", "f2", "Z", "getFirstLoopPlay", "()Z", "setFirstLoopPlay", "(Z)V", "firstLoopPlay", "g2", "getNeedLoopPlay", "setNeedLoopPlay", "needLoopPlay", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EnvelopeStoryViewPager extends RecyclerHorizontalViewPager {

    /* renamed from: b2, reason: collision with root package name and from kotlin metadata */
    public int currentPosition;

    /* renamed from: c2, reason: collision with root package name and from kotlin metadata */
    public MediaBannerIndicator indicator;

    /* renamed from: d2, reason: collision with root package name and from kotlin metadata */
    public EnvelopeStoryVideoManager storyVideoManager;

    /* renamed from: e2, reason: collision with root package name */
    public WxRecyclerAdapter f137124e2;

    /* renamed from: f2, reason: collision with root package name and from kotlin metadata */
    public boolean firstLoopPlay;

    /* renamed from: g2, reason: collision with root package name and from kotlin metadata */
    public boolean needLoopPlay;

    /* renamed from: h2, reason: collision with root package name */
    public final q3 f137127h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvelopeStoryViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.firstLoopPlay = true;
        this.f137127h2 = new q3(Looper.getMainLooper(), new d1(this));
    }

    public final boolean g1(int i16) {
        h3 h3VarO0 = o0(i16);
        c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
        Objects.toString(s0Var);
        if (s0Var == null) {
            return false;
        }
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        return ((h0) obj).f137186d.f408645d == 2;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final boolean getFirstLoopPlay() {
        return this.firstLoopPlay;
    }

    public final MediaBannerIndicator getIndicator() {
        return this.indicator;
    }

    public final boolean getNeedLoopPlay() {
        return this.needLoopPlay;
    }

    public final EnvelopeStoryVideoManager getStoryVideoManager() {
        return this.storyVideoManager;
    }

    public final void h1(int i16) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f137124e2;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("storyDataAdapter");
            throw null;
        }
        wxRecyclerAdapter.getItemCount();
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f137124e2;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("storyDataAdapter");
            throw null;
        }
        if (wxRecyclerAdapter2.getItemCount() <= 1) {
            m2.j("MicroMsg.LuckyMoneyEnvelopeStoryViewPager", "[startLoopPlay] storyDataAdapter.itemCount <= 1)", null);
            return;
        }
        this.needLoopPlay = true;
        q3 q3Var = this.f137127h2;
        q3Var.removeMessages(1);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.storyVideoManager;
        if (envelopeStoryVideoManager != null) {
            envelopeStoryVideoManager.f137120n = null;
        }
        if (i16 == 1) {
            if (this.currentPosition == 0 && this.firstLoopPlay) {
                q3Var.sendEmptyMessageDelayed(1, 1300L);
                return;
            } else {
                q3Var.sendEmptyMessageDelayed(1, 2000L);
                return;
            }
        }
        if (i16 != 2) {
            m2.j("MicroMsg.LuckyMoneyEnvelopeStoryViewPager", "[startLoopPlay] unknown type)", null);
        } else if (envelopeStoryVideoManager != null) {
            envelopeStoryVideoManager.f137120n = new e1(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.needLoopPlay = false;
        this.f137127h2.removeMessages(1);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.storyVideoManager;
        if (envelopeStoryVideoManager != null) {
            envelopeStoryVideoManager.f137120n = null;
        }
    }

    public final void setCurrentPosition(int i16) {
        this.currentPosition = i16;
    }

    public final void setEnvelopeStoryAdapter(WxRecyclerAdapter<c75.c> storyAdapter) {
        kotlin.jvm.internal.o.g(storyAdapter, "storyAdapter");
        this.f137124e2 = storyAdapter;
        super.setAdapter(storyAdapter);
    }

    public final void setEnvelopeStoryVideoManager(EnvelopeStoryVideoManager manager) {
        kotlin.jvm.internal.o.g(manager, "manager");
        this.storyVideoManager = manager;
    }

    public final void setFirstLoopPlay(boolean z16) {
        this.firstLoopPlay = z16;
    }

    public final void setIndicator(MediaBannerIndicator mediaBannerIndicator) {
        this.indicator = mediaBannerIndicator;
    }

    public final void setNeedLoopPlay(boolean z16) {
        this.needLoopPlay = z16;
    }

    public final void setStoryVideoManager(EnvelopeStoryVideoManager envelopeStoryVideoManager) {
        this.storyVideoManager = envelopeStoryVideoManager;
    }
}
