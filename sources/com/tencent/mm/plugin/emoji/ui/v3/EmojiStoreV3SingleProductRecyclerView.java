package com.tencent.mm.plugin.emoji.ui.v3;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mu1.w;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0019\u0010\u001aB\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\b\u0019\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3SingleProductRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lmu1/w;", "V1", "Lmu1/w;", "getSizeResolver", "()Lmu1/w;", "setSizeResolver", "(Lmu1/w;)V", "sizeResolver", "Lkotlin/Function1;", "", "Loh5/f0;", "W1", "Ldi5/l;", "getOnSizeChangedCallback", "()Ldi5/l;", "setOnSizeChangedCallback", "(Ldi5/l;)V", "onSizeChangedCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiStoreV3SingleProductRecyclerView extends RecyclerView {
    public final String U1;

    /* renamed from: V1, reason: from kotlin metadata */
    public w sizeResolver;

    /* renamed from: W1, reason: from kotlin metadata */
    public l onSizeChangedCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiStoreV3SingleProductRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.U1 = "MicroMsg.EmojiStoreV3SingleProductRecyclerView";
    }

    public final l getOnSizeChangedCallback() {
        return this.onSizeChangedCallback;
    }

    public final w getSizeResolver() {
        return this.sizeResolver;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.sizeResolver != null) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                w wVar = this.sizeResolver;
                gridLayoutManager.c0(wVar != null ? wVar.f307097b : 0);
            }
        }
        super.onMeasure(i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        m2.j(this.U1, "onSizeChanged w:" + i16 + ", h:" + i17 + ", oldw::" + i18 + ", oldH:" + i19, null);
        w wVar = this.sizeResolver;
        if (wVar != null) {
            wVar.d(i16);
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.c0(wVar.f307097b);
            }
            l lVar = this.onSizeChangedCallback;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(wVar.f307097b));
            }
        }
        if (getItemDecorationCount() > 0) {
            C0();
        }
    }

    public final void setOnSizeChangedCallback(l lVar) {
        this.onSizeChangedCallback = lVar;
    }

    public final void setSizeResolver(w wVar) {
        this.sizeResolver = wVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiStoreV3SingleProductRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
