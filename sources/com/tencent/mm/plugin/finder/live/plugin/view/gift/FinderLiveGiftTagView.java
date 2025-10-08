package com.tencent.mm.plugin.finder.live.plugin.view.gift;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.a;
import di5.l;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import md2.k4;
import oh5.f0;
import oh5.g;
import oh5.h;
import ph5.c0;
import ph5.n0;
import qb2.w6;
import qc2.i0;
import qc2.j0;
import qc2.k0;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0015\u0018\u00002\u00020\u0001:\u0001#B\u001b\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u001f\u0010 B#\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010!\u001a\u00020\u000e\u00a2\u0006\u0004\b\u001f\u0010\"J\u0014\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006$"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftTagView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function0;", "Loh5/f0;", "touchBlock", "setTouchBlock", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "f", "Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "getRv", "()Lcom/tencent/mm/view/recyclerview/WxRecyclerView;", "setRv", "(Lcom/tencent/mm/view/recyclerview/WxRecyclerView;)V", "rv", "", "value", "m", "I", "setSelectedTabIndex", "(I)V", "selectedTabIndex", "qc2/i0", "p", "Loh5/g;", "getAdapter", "()Lqc2/i0;", "adapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "qc2/g0", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveGiftTagView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f108726d;

    /* renamed from: e, reason: collision with root package name */
    public View f108727e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public WxRecyclerView rv;

    /* renamed from: g, reason: collision with root package name */
    public List f108729g;

    /* renamed from: h, reason: collision with root package name */
    public List f108730h;

    /* renamed from: i, reason: collision with root package name */
    public int f108731i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int selectedTabIndex;

    /* renamed from: n, reason: collision with root package name */
    public l f108733n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f108734o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final g adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f108731i = -1;
        this.adapter = h.a(new j0(this));
        d(context);
    }

    private final i0 getAdapter() {
        return (i0) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelectedTabIndex(int i16) {
        if (this.selectedTabIndex == getRv().getChildCount() - 1) {
            o.f(w6.f335073k, "<get-pkgGiftCache>(...)");
            if (!r0.isEmpty()) {
                k4.f304092a.S2(6);
            }
        }
        this.selectedTabIndex = i16;
    }

    public final void b(int i16) {
        setSelectedTabIndex(c(i16));
        getAdapter().notifyDataSetChanged();
    }

    public final int c(int i16) {
        int i17;
        List list = this.f108730h;
        f0 f0Var = null;
        if (list != null) {
            Iterator it = list.iterator();
            i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = 0;
                    break;
                }
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                if (i16 < ((Number) next).intValue()) {
                    break;
                }
                i17 = i18;
            }
            f0Var = f0.f319900a;
        } else {
            i17 = 0;
        }
        if (f0Var == null) {
            return 0;
        }
        return i17;
    }

    public final void d(Context context) {
        this.f108726d = context;
        View viewInflate = View.inflate(context, R.layout.asa, this);
        o.f(viewInflate, "inflate(...)");
        this.f108727e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.f3c);
        o.f(viewFindViewById, "findViewById(...)");
        setRv((WxRecyclerView) viewFindViewById);
        getRv().setAdapter(getAdapter());
        getRv().setLayoutManager(new LinearLayoutManager(context, 0, false));
    }

    public final void e(LinkedHashMap giftTabMap, LinkedList eachTabEndIndexList, boolean z16, l lVar) {
        o.g(giftTabMap, "giftTabMap");
        o.g(eachTabEndIndexList, "eachTabEndIndexList");
        Set setKeySet = giftTabMap.keySet();
        o.f(setKeySet, "<get-keys>(...)");
        this.f108729g = n0.Q0(setKeySet);
        this.f108730h = eachTabEndIndexList;
        this.f108733n = lVar;
        this.f108734o = z16;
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

    public final void setRv(WxRecyclerView wxRecyclerView) {
        o.g(wxRecyclerView, "<set-?>");
        this.rv = wxRecyclerView;
    }

    public final void setTouchBlock(a touchBlock) {
        o.g(touchBlock, "touchBlock");
        getRv().setOnTouchListener(new k0(touchBlock));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveGiftTagView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f108731i = -1;
        this.adapter = h.a(new j0(this));
        d(context);
    }
}
