package com.tencent.mm.plugin.finder.shopping.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zk2.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001bB\u001b\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002R\"\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveOneWayHorizontalBounceView;", "Lcom/tencent/mm/ui/widget/pulldown/HorizontalNestedBounceView;", "Lkotlin/Function1;", "", "Loh5/f0;", "callback", "setBounceBackListener", "x", "I", "getSupportedDirection", "()I", "setSupportedDirection", "(I)V", "supportedDirection", "y", "Ldi5/l;", "getOnBounceBackListener", "()Ldi5/l;", "setOnBounceBackListener", "(Ldi5/l;)V", "onBounceBackListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "zk2/s", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class FinderLiveOneWayHorizontalBounceView extends HorizontalNestedBounceView {

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public int supportedDirection;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public l onBounceBackListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveOneWayHorizontalBounceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setMOverscrollListener(new s(this));
    }

    public final l getOnBounceBackListener() {
        return this.onBounceBackListener;
    }

    public final int getSupportedDirection() {
        return this.supportedDirection;
    }

    @Override // com.tencent.mm.ui.widget.pulldown.HorizontalNestedBounceView
    public void i(View child) {
        o.g(child, "child");
        super.i(child);
        l lVar = this.onBounceBackListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(d(child)));
        }
    }

    public final void setBounceBackListener(l lVar) {
        this.onBounceBackListener = lVar;
    }

    public final void setOnBounceBackListener(l lVar) {
        this.onBounceBackListener = lVar;
    }

    public final void setSupportedDirection(int i16) {
        this.supportedDirection = i16;
    }
}
