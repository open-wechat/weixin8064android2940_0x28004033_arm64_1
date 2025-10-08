package com.tencent.mm.plugin.finder.live.plugin.view.gift;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.a;
import di5.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.g;
import oh5.h;
import qb2.w6;
import qc2.c;
import qc2.d;
import qc2.e;

@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u001b\u0018\u00002\u00020\u0001:\u0001)B\u001b\b\u0016\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\b%\u0010&B#\b\u0016\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u0006\u0010'\u001a\u00020\u0014\u00a2\u0006\u0004\b%\u0010(J\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006*"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveCustomGiftTagView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "touchBlock", "setTouchBlock", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "g", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "getRv", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "setRv", "(Lcom/tencent/mm/view/recyclerview/WxRecyclerView;)V", "rv", "", "value", "i", "I", "setSelectedTabIndex", "(I)V", "selectedTabIndex", "qc2/c", "n", "Loh5/g;", "getAdapter", "()Lqc2/c;", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "qc2/a", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCustomGiftTagView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name */
    public Context f108719e;

    /* renamed from: f, reason: collision with root package name */
    public View f108720f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerView rv;

    /* renamed from: h, reason: collision with root package name */
    public List f108722h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int selectedTabIndex;

    /* renamed from: m, reason: collision with root package name */
    public l f108724m;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCustomGiftTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.TAG = "FinderLiveCustomGiftTagView";
        this.adapter = h.a(new d(this));
        c(context);
    }

    private final c getAdapter() {
        return (c) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedTabIndex(int i16) {
        if (this.selectedTabIndex == getRv().getChildCount() - 1) {
            w6 w6Var = w6.f335063a;
            o.f(w6.f335073k, "<get-pkgGiftCache>(...)");
            if (!r0.isEmpty()) {
                k4.f304092a.S2(6);
            }
        }
        this.selectedTabIndex = i16;
    }

    public final void b(int i16) {
        setSelectedTabIndex(i16);
        getAdapter().notifyDataSetChanged();
    }

    public final void c(Context context) {
        this.f108719e = context;
        View viewInflate = View.inflate(context, R.layout.asa, this);
        o.f(viewInflate, "inflate(...)");
        this.f108720f = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f3c);
        o.f(viewFindViewById, "findViewById(...)");
        setRv((WxRecyclerView) viewFindViewById);
        getRv().setAdapter(getAdapter());
        getRv().setLayoutManager(new LinearLayoutManager(context, 0, false));
    }

    public final void d(List giftTabList, l lVar) {
        o.g(giftTabList, "giftTabList");
        m2.j(this.TAG, this + ", giftTabList:" + giftTabList, null);
        this.f108722h = giftTabList;
        this.f108724m = lVar;
        getAdapter().notifyDataSetChanged();
    }

    public final WxRecyclerView getRv() {
        WxRecyclerView wxRecyclerView = this.rv;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        o.o("rv");
        throw null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setRv(WxRecyclerView wxRecyclerView) {
        o.g(wxRecyclerView, "<set-?>");
        this.rv = wxRecyclerView;
    }

    public final void setTouchBlock(a touchBlock) {
        o.g(touchBlock, "touchBlock");
        getRv().setOnTouchListener(new e(touchBlock));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCustomGiftTagView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "FinderLiveCustomGiftTagView";
        this.adapter = h.a(new d(this));
        c(context);
    }
}
