package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007J\u0014\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/FinderNpsSurveyView;", "Landroid/widget/FrameLayout;", "", "Lcom/tencent/mm/plugin/finder/feed/model/m5;", "list", "Loh5/f0;", "setAnswerList", "Lc75/x;", "Lc75/s0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setItemClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderNpsSurveyView extends FrameLayout {

    /* renamed from: d */
    public final WxRecyclerView f100297d;

    /* renamed from: e */
    public final ArrayList f100298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNpsSurveyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f100298e = arrayList;
        LayoutInflater.from(getContext()).inflate(R.layout.b9t, (ViewGroup) this, true);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.nsn);
        this.f100297d = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new FlowLayoutManager());
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderNpsSurveyView$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.finder.convert.tp();
            }
        }, arrayList, false);
        if (wxRecyclerView == null) {
            return;
        }
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
    }

    public final void setAnswerList(Collection<com.tencent.mm.plugin.finder.feed.model.m5> list) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList = this.f100298e;
        arrayList.clear();
        arrayList.addAll(list);
        WxRecyclerView wxRecyclerView = this.f100297d;
        if (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void setItemClickListener(c75.x listener) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(listener, "listener");
        WxRecyclerView wxRecyclerView = this.f100297d;
        if (wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null || !(adapter instanceof WxRecyclerAdapter)) {
            return;
        }
        ((WxRecyclerAdapter) adapter).f20416o = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNpsSurveyView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        ArrayList arrayList = new ArrayList();
        this.f100298e = arrayList;
        LayoutInflater.from(getContext()).inflate(R.layout.b9t, (ViewGroup) this, true);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.nsn);
        this.f100297d = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new FlowLayoutManager());
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderNpsSurveyView$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.finder.convert.tp();
            }
        }, arrayList, false);
        if (wxRecyclerView == null) {
            return;
        }
        wxRecyclerView.setAdapter(wxRecyclerAdapter);
    }
}
