package com.tencent.mm.ui.chatting.layoutmanager;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import fy4.a;
import ix4.d;
import ix4.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ui/chatting/layoutmanager/ChattingLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class ChattingLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v */
    public static u f189712v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingLinearLayoutManager(Context context) {
        super(context);
        o.g(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void P(int i16, int i17) {
        super.P(i16, i17);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void addView(View child) {
        u uVar;
        o.g(child, "child");
        long jNanoTime = System.nanoTime();
        super.addView(child);
        long jNanoTime2 = System.nanoTime();
        Object tag = child.getTag(R.id.ego);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        long j16 = jNanoTime2 - jNanoTime;
        if (j16 <= 500000.0d || (uVar = f189712v) == null) {
            return;
        }
        HashMap map = uVar.f275040l;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object arrayList = map.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(numValueOf, arrayList);
        }
        ((List) arrayList).add(new d(iIntValue, j16, "", false, 0, 16, null));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View child, int i16, int i17) {
        u uVar;
        o.g(child, "child");
        long jNanoTime = System.nanoTime();
        super.measureChildWithMargins(child, i16, i17);
        long jNanoTime2 = System.nanoTime();
        Object tag = child.getTag(R.id.ego);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        long j16 = jNanoTime2 - jNanoTime;
        if (j16 <= 500000.0d || (uVar = f189712v) == null) {
            return;
        }
        HashMap map = uVar.f275041m;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object arrayList = map.get(numValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(numValueOf, arrayList);
        }
        ((List) arrayList).add(new d(iIntValue, j16, "", false, 0, 16, null));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        try {
            super.onLayoutChildren(w2Var, e3Var);
        } catch (Throwable th6) {
            m2.n("ChattingLinearLayoutManager", th6, "onLayoutChildren err", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i16, w2 w2Var, e3 e3Var) {
        Objects.toString(w2Var);
        Objects.toString(e3Var);
        return super.scrollHorizontallyBy(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i16) {
        super.scrollToPosition(i16);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        Objects.toString(w2Var);
        Objects.toString(e3Var);
        return super.scrollVerticallyBy(i16, w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        c2 adapter;
        int itemCount = ((recyclerView == null || (adapter = recyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount()) - 1;
        boolean z16 = itemCount == i16;
        o.d(recyclerView);
        a aVar = new a(z16, recyclerView, recyclerView.getContext());
        try {
            aVar.f7684a = i16;
            startSmoothScroll(aVar);
        } catch (Throwable th6) {
            m2.n("ChattingLinearLayoutManager", th6, "startSmoothScroll problem %s %s", Integer.valueOf(itemCount), Integer.valueOf(i16));
        }
    }
}
