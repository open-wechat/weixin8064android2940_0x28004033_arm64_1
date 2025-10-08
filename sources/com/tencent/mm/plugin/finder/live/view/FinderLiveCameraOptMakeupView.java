package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002>?B'\b\u0007\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010;\u001a\u00020:\u00a2\u0006\u0004\b<\u0010=R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R6\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\"2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\"8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\u000e\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u0012R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u00a8\u0006@"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptMakeupView;", "Landroid/widget/RelativeLayout;", "Lkotlin/Function0;", "Loh5/f0;", "d", "Ldi5/a;", "getCloseCallback", "()Ldi5/a;", "setCloseCallback", "(Ldi5/a;)V", "closeCallback", "Lkotlin/Function1;", "Lvi0/w0;", "e", "Ldi5/l;", "getGoToSubListener", "()Ldi5/l;", "setGoToSubListener", "(Ldi5/l;)V", "goToSubListener", "Lcom/tencent/mm/plugin/finder/live/plugin/i;", "f", "Lcom/tencent/mm/plugin/finder/live/plugin/i;", "getFinderPlugin", "()Lcom/tencent/mm/plugin/finder/live/plugin/i;", "setFinderPlugin", "(Lcom/tencent/mm/plugin/finder/live/plugin/i;)V", "finderPlugin", "value", "h", "Lvi0/w0;", "setSelectedMakeup", "(Lvi0/w0;)V", "selectedMakeup", "", "i", "Ljava/util/List;", "getEffectItems", "()Ljava/util/List;", "setEffectItems", "(Ljava/util/List;)V", "effectItems", "m", "getOnMakeupSuitChanged", "setOnMakeupSuitChanged", "onMakeupSuitChanged", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "rv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/view/l5", "com/tencent/mm/plugin/finder/live/view/m5", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCameraOptMakeupView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public di5.a closeCallback;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public di5.l goToSubListener;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public com.tencent.mm.plugin.finder.live.plugin.i finderPlugin;

    /* renamed from: g, reason: collision with root package name */
    public final l5 f109477g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public vi0.w0 selectedMakeup;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final List effectItems;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.l onMakeupSuitChanged;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public RecyclerView rv;

    /* renamed from: o, reason: collision with root package name */
    public final int f109482o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptMakeupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedMakeup(vi0.w0 w0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupView", "#selectedMakeup set " + w0Var, null);
        this.selectedMakeup = w0Var;
        this.f109477g.notifyDataSetChanged();
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupView", "#reload", null);
        setSelectedMakeup(this.selectedMakeup);
    }

    public final void c() {
        di5.l lVar;
        List list = this.effectItems;
        int iA0 = ph5.n0.a0(list, this.selectedMakeup);
        if (iA0 > 0) {
            setSelectedMakeup((vi0.w0) ((ArrayList) list).get(iA0 - 1));
        }
        vi0.w0 w0Var = this.selectedMakeup;
        if (w0Var == null || (lVar = this.onMakeupSuitChanged) == null) {
            return;
        }
        lVar.invoke(w0Var);
    }

    public final void d() {
        di5.l lVar;
        List list = this.effectItems;
        int iA0 = ph5.n0.a0(list, this.selectedMakeup);
        if (iA0 < ((ArrayList) list).size() - 1) {
            setSelectedMakeup((vi0.w0) ((ArrayList) list).get(iA0 + 1));
        }
        vi0.w0 w0Var = this.selectedMakeup;
        if (w0Var == null || (lVar = this.onMakeupSuitChanged) == null) {
            return;
        }
        lVar.invoke(w0Var);
    }

    public final void e(vi0.w0 m16) {
        kotlin.jvm.internal.o.g(m16, "m");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptMakeupView", "#updateMakeup m=" + m16, null);
        setSelectedMakeup(m16);
    }

    public final di5.a getCloseCallback() {
        return this.closeCallback;
    }

    public final List<vi0.w0> getEffectItems() {
        return this.effectItems;
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i getFinderPlugin() {
        return this.finderPlugin;
    }

    public final di5.l getGoToSubListener() {
        return this.goToSubListener;
    }

    public final di5.l getOnMakeupSuitChanged() {
        return this.onMakeupSuitChanged;
    }

    public final RecyclerView getRv() {
        return this.rv;
    }

    public final void setCloseCallback(di5.a aVar) {
        this.closeCallback = aVar;
    }

    public final void setEffectItems(List<vi0.w0> value) {
        kotlin.jvm.internal.o.g(value, "value");
        List list = this.effectItems;
        ((ArrayList) list).clear();
        ((ArrayList) list).addAll(value);
        if (this.selectedMakeup == null) {
            setSelectedMakeup((vi0.w0) ph5.n0.X(list));
        }
        this.f109477g.notifyDataSetChanged();
    }

    public final void setFinderPlugin(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.finderPlugin = iVar;
    }

    public final void setGoToSubListener(di5.l lVar) {
        this.goToSubListener = lVar;
    }

    public final void setOnMakeupSuitChanged(di5.l lVar) {
        this.onMakeupSuitChanged = lVar;
    }

    public final void setRv(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "<set-?>");
        this.rv = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCameraOptMakeupView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        l5 l5Var = new l5(this);
        this.f109477g = l5Var;
        this.effectItems = new ArrayList();
        this.f109482o = (is4.a.B(context) / 2) - is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36520d1);
        View.inflate(context, R.layout.au_, this);
        findViewById(R.id.f8z).setOnClickListener(new h5(this));
        View viewFindViewById = findViewById(R.id.epp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.rv = recyclerView;
        recyclerView.setAdapter(l5Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
    }
}
