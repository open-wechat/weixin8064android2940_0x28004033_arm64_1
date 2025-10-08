package com.tencent.mm.plugin.story.ui.view.gallery;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.story.ui.layout.GalleryLayoutManager;
import di5.p;
import di5.q;
import g24.x;
import j24.e;
import j24.i;
import j24.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001.B!\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u0006\u0010*\u001a\u00020\r\u00a2\u0006\u0004\b+\u0010,B\u001b\b\u0016\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u00a2\u0006\u0004\b+\u0010-J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR@\u0010\u0015\u001a \u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R6\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "", "enabled", "Loh5/f0;", "setScrollEnable", "Lcom/tencent/mm/plugin/story/ui/layout/GalleryLayoutManager;", "U1", "Lcom/tencent/mm/plugin/story/ui/layout/GalleryLayoutManager;", "getLayoutManager", "()Lcom/tencent/mm/plugin/story/ui/layout/GalleryLayoutManager;", "layoutManager", "Lkotlin/Function3;", "", "Lcom/tencent/mm/plugin/story/ui/view/gallery/GalleryHorizontalControlView;", "X1", "Ldi5/q;", "getOnRowSelected", "()Ldi5/q;", "setOnRowSelected", "(Ldi5/q;)V", "onRowSelected", "Lkotlin/Function2;", "", "Y1", "Ldi5/p;", "getOnScrollCallback", "()Ldi5/p;", "setOnScrollCallback", "(Ldi5/p;)V", "onScrollCallback", "value", "Z1", "Z", "isActive", "()Z", "setActive", "(Z)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "j24/k", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class GalleryRecyclerView extends RecyclerView {

    /* renamed from: U1, reason: from kotlin metadata */
    public final GalleryLayoutManager layoutManager;
    public RecyclerView V1;
    public int W1;

    /* renamed from: X1, reason: from kotlin metadata */
    public q onRowSelected;

    /* renamed from: Y1, reason: from kotlin metadata */
    public p onScrollCallback;

    /* renamed from: Z1, reason: from kotlin metadata */
    public boolean isActive;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        GalleryLayoutManager galleryLayoutManager = new GalleryLayoutManager(context, 1);
        this.layoutManager = galleryLayoutManager;
        setLayoutManager(galleryLayoutManager);
        galleryLayoutManager.f161990y = new i(this);
        galleryLayoutManager.f161991z = new j(this);
        N(new e(1));
        setItemAnimator(null);
        setItemViewCacheSize(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final GalleryLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final q getOnRowSelected() {
        return this.onRowSelected;
    }

    public final p getOnScrollCallback() {
        return this.onScrollCallback;
    }

    public final void setActive(boolean z16) {
        this.isActive = z16;
        RecyclerView recyclerView = this.V1;
        if ((recyclerView != null ? recyclerView.getAdapter() : null) instanceof x) {
            RecyclerView recyclerView2 = this.V1;
            c2 adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
            o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.story.ui.adapter.StoryGalleryAdapter");
            ((x) adapter).f235299g = z16;
        }
    }

    public final void setOnRowSelected(q qVar) {
        this.onRowSelected = qVar;
    }

    public final void setOnScrollCallback(p pVar) {
        this.onScrollCallback = pVar;
    }

    public final void setScrollEnable(boolean z16) {
        this.layoutManager.A = z16;
        RecyclerView recyclerView = this.V1;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        if (layoutManager instanceof GalleryLayoutManager) {
            ((GalleryLayoutManager) layoutManager).A = z16;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GalleryRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
