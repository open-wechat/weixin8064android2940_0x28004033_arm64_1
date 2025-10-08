package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002B\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fB#\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u000e\u0010\u0012R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvWxRecyclerView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Lcom/tencent/mm/plugin/mv/ui/view/a4;", "c2", "Lcom/tencent/mm/plugin/mv/ui/view/a4;", "getChangeListener", "()Lcom/tencent/mm/plugin/mv/ui/view/a4;", "setChangeListener", "(Lcom/tencent/mm/plugin/mv/ui/view/a4;)V", "changeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class MusicMvWxRecyclerView extends WxRecyclerView {

    /* renamed from: c2, reason: collision with root package name and from kotlin metadata */
    public a4 changeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvWxRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final a4 getChangeListener() {
        return this.changeListener;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        a4 a4Var = this.changeListener;
        if (a4Var != null) {
            com.tencent.mm.plugin.mv.ui.uic.s1 s1Var = ((com.tencent.mm.plugin.mv.ui.uic.l1) a4Var).f142451a;
            com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onViewAdded", null);
            com.tencent.mm.plugin.mv.ui.uic.s1.B3(s1Var, view);
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerView, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        a4 a4Var = this.changeListener;
        if (a4Var != null) {
            com.tencent.mm.plugin.mv.ui.uic.s1 s1Var = ((com.tencent.mm.plugin.mv.ui.uic.l1) a4Var).f142451a;
            com.tencent.mm.sdk.platformtools.m2.j(s1Var.f142598d, "onViewRemoved", null);
            com.tencent.mm.plugin.mv.ui.uic.s1.C3(s1Var, view);
        }
    }

    public final void setChangeListener(a4 a4Var) {
        this.changeListener = a4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMvWxRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
