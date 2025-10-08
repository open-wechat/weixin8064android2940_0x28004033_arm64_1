package com.tencent.mm.plugin.profile.ui.tab.view;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ng3.n;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0002B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/view/BizProfileRecyclerView;", "Lcom/tencent/mm/plugin/appbrand/widget/recyclerview/LoadMoreRecyclerView;", "Lng3/n;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setOnScrollToTopListener", "b2", "Lng3/n;", "getMOnScrollToTopListener", "()Lng3/n;", "setMOnScrollToTopListener", "(Lng3/n;)V", "mOnScrollToTopListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class BizProfileRecyclerView extends LoadMoreRecyclerView {

    /* renamed from: b2, reason: from kotlin metadata */
    public n mOnScrollToTopListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void Z0(int i16) {
        super.Z0(i16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void b1(int i16) {
        n nVar;
        super.b1(i16);
        if (i16 != 0 || (nVar = this.mOnScrollToTopListener) == null) {
            return;
        }
        nVar.a();
    }

    public final n getMOnScrollToTopListener() {
        return this.mOnScrollToTopListener;
    }

    public final void setMOnScrollToTopListener(n nVar) {
        this.mOnScrollToTopListener = nVar;
    }

    public final void setOnScrollToTopListener(n listener) {
        o.g(listener, "listener");
        this.mOnScrollToTopListener = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizProfileRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
