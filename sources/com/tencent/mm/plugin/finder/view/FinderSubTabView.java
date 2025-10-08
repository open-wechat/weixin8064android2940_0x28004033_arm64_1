package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003\u001b\f\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\b\u0017\u0010\u0018B#\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0017\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderSubTabView;", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "Lc75/u;", "Lcom/tencent/mm/plugin/finder/view/dj;", "", "c2", "I", "getSelectedId", "()I", "setSelectedId", "(I)V", "selectedId", "Lcom/tencent/mm/plugin/finder/view/cj;", "onTabSelectedListener", "Lcom/tencent/mm/plugin/finder/view/cj;", "getOnTabSelectedListener", "()Lcom/tencent/mm/plugin/finder/view/cj;", "setOnTabSelectedListener", "(Lcom/tencent/mm/plugin/finder/view/cj;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/bj", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderSubTabView extends WxRecyclerView implements c75.u {

    /* renamed from: c2, reason: from kotlin metadata */
    public int selectedId;

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006"}, d2 = {"com/tencent/mm/plugin/finder/view/FinderSubTabView$1", "Lc75/s;", "", "type", "Lc75/r;", "getItemConvert", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* renamed from: com.tencent.mm.plugin.finder.view.FinderSubTabView$1 */
    public final class AnonymousClass1 implements c75.s {
        public AnonymousClass1() {
        }

        @Override // c75.s
        public c75.r getItemConvert(int type) {
            return new bj(FinderSubTabView.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSubTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        setBackgroundColor(getContext().getResources().getColor(R.color.u));
        int dimension = (int) getResources().getDimension(R.dimen.dv);
        setPadding(dimension, dimension, dimension, dimension);
        setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.FinderSubTabView.1
            public AnonymousClass1() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new bj(FinderSubTabView.this);
            }
        }, arrayList, false));
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context2, 0, false);
        finderLinearLayoutManager.C = false;
        setLayoutManager(finderLinearLayoutManager);
        setItemAnimator(null);
    }

    public final cj getOnTabSelectedListener() {
        return null;
    }

    public final int getSelectedId() {
        return this.selectedId;
    }

    public final void setOnTabSelectedListener(cj cjVar) {
    }

    public final void setSelectedId(int i16) {
        this.selectedId = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSubTabView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        setBackgroundColor(getContext().getResources().getColor(R.color.u));
        int dimension = (int) getResources().getDimension(R.dimen.dv);
        setPadding(dimension, dimension, dimension, dimension);
        setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.view.FinderSubTabView.1
            public AnonymousClass1() {
            }

            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new bj(FinderSubTabView.this);
            }
        }, arrayList, false));
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context2, 0, false);
        finderLinearLayoutManager.C = false;
        setLayoutManager(finderLinearLayoutManager);
        setItemAnimator(null);
    }
}
