package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B%\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0016\u0010\u0019R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPostEditText;", "Lcom/tencent/mm/ui/widget/MMEditText;", "", "H", "I", "getLastSelection", "()I", "setLastSelection", "(I)V", "lastSelection", "Lkotlin/Function2;", "Loh5/f0;", "Ldi5/p;", "getOnSelectionChangedListener", "()Ldi5/p;", "setOnSelectionChangedListener", "(Ldi5/p;)V", "onSelectionChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderPostEditText extends MMEditText {
    public final String G;

    /* renamed from: H, reason: from kotlin metadata */
    public int lastSelection;

    /* renamed from: I, reason: from kotlin metadata */
    public di5.p onSelectionChangedListener;

    public FinderPostEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = "Finder.FinderPostEditText";
    }

    public final int getLastSelection() {
        return this.lastSelection;
    }

    public final di5.p getOnSelectionChangedListener() {
        return this.onSelectionChangedListener;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public d55.g getRealEditText() {
        return this;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        super.onSelectionChanged(i16, i17);
        com.tencent.mm.sdk.platformtools.m2.j(this.G, "onSelectionChanged start " + i16 + ", end " + i17, null);
        if (this.lastSelection != i16) {
            di5.p pVar = this.onSelectionChangedListener;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i16), Integer.valueOf(this.lastSelection));
            }
            this.lastSelection = i16;
        }
    }

    public final void setLastSelection(int i16) {
        this.lastSelection = i16;
    }

    public final void setOnSelectionChangedListener(di5.p pVar) {
        this.onSelectionChangedListener = pVar;
    }

    public FinderPostEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = "Finder.FinderPostEditText";
    }
}
